package id.carment.app.service;

import id.carment.app.config.DatabaseConfig;
import id.carment.app.model.Barang;
import id.carment.app.model.Inspeksi;
import id.carment.app.model.Pengguna;
import id.carment.app.model.Reservasi;
import id.carment.app.model.TransaksiException;
import id.carment.app.model.ValidasiException;
import id.carment.app.repository.BarangRepository;
import id.carment.app.repository.InspeksiRepository;
import id.carment.app.repository.ReservasiRepository;
import id.carment.app.repository.UserRepository;
import java.sql.Connection;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.List;

public class LayananReservasiService extends LayananOperasionalStaff {

    private final DatabaseConfig dbConfig;
    private final ReservasiRepository reservasiRepository;
    private final BarangRepository barangRepository;
    private final InspeksiRepository inspeksiRepository;

    public LayananReservasiService(DatabaseConfig dbConfig,
                                   ReservasiRepository reservasiRepository,
                                   BarangRepository barangRepository,
                                   InspeksiRepository inspeksiRepository) {
        this.dbConfig = dbConfig;
        this.reservasiRepository = reservasiRepository;
        this.barangRepository = barangRepository;
        this.inspeksiRepository = inspeksiRepository;
    }

    public List<Reservasi> ambilReservasiAktif() throws TransaksiException {
        return reservasiRepository.findActiveReservations();
    }

    public List<Reservasi> ambilRiwayatReservasi() throws TransaksiException {
        return reservasiRepository.findHistoryReservations();
    }

    public int buatReservasiWalkIn(Pengguna actor,
                                  UserRepository userRepository,
                                  String namaPelanggan,
                                  String hpPelanggan,
                                  int barangId,
                                  int jumlahHari,
                                  boolean sudahBayar) throws ValidasiException, TransaksiException {
        pastikanAksesStaff(actor);
        if (namaPelanggan == null || namaPelanggan.trim().length() < 2) {
            throw new ValidasiException("Nama pelanggan minimal 2 karakter.");
        }
        if (hpPelanggan == null || !hpPelanggan.trim().matches("^[0-9+\\-\\s]{6,20}$")) {
            throw new ValidasiException("Nomor HP pelanggan tidak valid (6-20 digit).");
        }
        if (jumlahHari <= 0) {
            throw new ValidasiException("Jumlah hari sewa minimal 1 hari.");
        }

        LocalDate mulai = LocalDate.now();
        LocalDate selesai = mulai.plusDays(jumlahHari - 1L);

        try (Connection conn = dbConfig.getConnection()) {
            conn.setAutoCommit(false);
            try {
                Barang barang = barangRepository.findById(conn, barangId);
                if (barang == null) {
                    throw new ValidasiException("Unit barang tidak ditemukan.");
                }
                if (!barang.bisaDisewakan()) {
                    throw new ValidasiException("Unit \"" + barang.getNama() + "\" sedang tidak tersedia (" + barang.getStatus() + ").");
                }
                if (reservasiRepository.hasDateConflict(conn, barangId, mulai, selesai)) {
                    throw new ValidasiException("Jadwal tanggal " + mulai + " s/d " + selesai + " bentrok dengan reservasi aktif lain.");
                }

                int customerId = userRepository.findOrCreateWalkInCustomer(conn, namaPelanggan, hpPelanggan);
                int totalSewa = barang.getHarga() * jumlahHari;
                String statusAwal = sudahBayar ? "Dipinjam" : "Menunggu Pembayaran";

                Reservasi r = new Reservasi();
                r.setUserId(customerId);
                r.setBarangId(barangId);
                r.setTglMulai(mulai);
                r.setTglSelesai(selesai);
                r.setSewa(totalSewa);
                r.setDeposit(barang.getDeposit());
                r.setDenda(0);
                r.setStatus(statusAwal);

                int newId = reservasiRepository.insertWalkIn(conn, r);
                if (sudahBayar) {
                    barangRepository.updateStatus(conn, barangId, "Rented");
                }
                conn.commit();
                return newId;
            } catch (Exception ex) {
                try {
                    conn.rollback();
                } catch (SQLException ignored) {
                }
                if (ex instanceof ValidasiException ve) {
                    throw ve;
                }
                throw new TransaksiException("Gagal menyimpan reservasi walk-in: " + ex.getMessage(), ex);
            } finally {
                try {
                    conn.setAutoCommit(true);
                } catch (SQLException ignored) {
                }
            }
        } catch (SQLException ex) {
            throw new TransaksiException("Koneksi transaksi database gagal: " + ex.getMessage(), ex);
        }
    }

    public void prosesPengembalian(Pengguna actor,
                                   Reservasi reservasi,
                                   String kondisi,
                                   String catatan) throws ValidasiException, TransaksiException {
        pastikanAksesStaff(actor);
        if (reservasi == null) {
            throw new ValidasiException("Pilih reservasi terlebih dahulu.");
        }
        if (kondisi == null || (!kondisi.equals("Baik") && !kondisi.equals("Kurang Baik") && !kondisi.equals("Rusak"))) {
            throw new ValidasiException("Kondisi pengembalian harus dipilih (Baik / Kurang Baik / Rusak).");
        }

        String cleanCatatan = catatan == null ? "" : catatan.trim();
        if ("Rusak".equals(kondisi) && cleanCatatan.isBlank()) {
            throw new ValidasiException("Catatan kerusakan wajib diisi untuk kondisi Rusak.");
        }

        Inspeksi inspeksi = new Inspeksi(reservasi.getId(), kondisi, cleanCatatan, LocalDate.now());
        String statusBarangBerikutnya = inspeksi.perluMaintenance() ? "Maintenance" : "Available";

        try (Connection conn = dbConfig.getConnection()) {
            conn.setAutoCommit(false);
            try {
                inspeksiRepository.insert(conn, inspeksi);
                reservasiRepository.markReturned(conn, reservasi.getId(), "Selesai");
                barangRepository.updateStatus(conn, reservasi.getBarangId(), statusBarangBerikutnya);

                if (inspeksi.perluMaintenance()) {
                    String masalah = cleanCatatan.isBlank()
                            ? "Kerusakan terdeteksi saat pengembalian reservasi #" + reservasi.getId()
                            : cleanCatatan;
                    inspeksiRepository.insertMaintenanceTicket(conn, reservasi.getBarangId(), masalah, inspeksi);
                }
                conn.commit();
            } catch (Exception ex) {
                try {
                    conn.rollback();
                } catch (SQLException ignored) {
                }
                if (ex instanceof ValidasiException ve) {
                    throw ve;
                }
                throw new TransaksiException("Gagal memproses pengembalian unit: " + ex.getMessage(), ex);
            } finally {
                try {
                    conn.setAutoCommit(true);
                } catch (SQLException ignored) {
                }
            }
        } catch (SQLException ex) {
            throw new TransaksiException("Koneksi transaksi database gagal: " + ex.getMessage(), ex);
        }
    }
}
