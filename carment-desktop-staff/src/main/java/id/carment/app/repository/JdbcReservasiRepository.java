package id.carment.app.repository;

import id.carment.app.config.DatabaseConfig;
import id.carment.app.model.Reservasi;
import id.carment.app.model.TransaksiException;
import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class JdbcReservasiRepository implements ReservasiRepository {

    private final DatabaseConfig dbConfig;

    public JdbcReservasiRepository(DatabaseConfig dbConfig) {
        this.dbConfig = dbConfig;
    }

    @Override
    public List<Reservasi> findActiveReservations() throws TransaksiException {
        List<Reservasi> list = new ArrayList<>();
        String sql = "SELECT r.id, r.user_id, u.nama AS pelanggan, u.hp, r.barang_id, b.nama AS barang, "
                + "r.tgl_mulai, r.tgl_selesai, r.sewa, r.deposit, r.denda, r.status "
                + "FROM reservasi r JOIN barang b ON b.id = r.barang_id JOIN users u ON u.id = r.user_id "
                + "WHERE r.status IN ('Menunggu Pembayaran', 'Menunggu', 'Perlu Perbaikan', 'Menunggu Refund', 'Dikonfirmasi', 'Dipinjam') "
                + "ORDER BY r.id DESC";

        try (Connection conn = dbConfig.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                list.add(mapRow(rs));
            }
            return list;
        } catch (SQLException ex) {
            throw new TransaksiException("Gagal memuat daftar reservasi aktif: " + ex.getMessage(), ex);
        }
    }

    @Override
    public List<Reservasi> findHistoryReservations() throws TransaksiException {
        List<Reservasi> list = new ArrayList<>();
        String sql = "SELECT r.id, r.user_id, u.nama AS pelanggan, u.hp, r.barang_id, b.nama AS barang, "
                + "r.tgl_mulai, r.tgl_selesai, r.sewa, r.deposit, r.denda, r.status "
                + "FROM reservasi r JOIN barang b ON b.id = r.barang_id JOIN users u ON u.id = r.user_id "
                + "WHERE r.status IN ('Selesai', 'Dikembalikan', 'Ditolak', 'Dibatalkan') "
                + "ORDER BY r.tgl_selesai DESC NULLS LAST, r.id DESC";

        try (Connection conn = dbConfig.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                list.add(mapRow(rs));
            }
            return list;
        } catch (SQLException ex) {
            throw new TransaksiException("Gagal memuat riwayat reservasi: " + ex.getMessage(), ex);
        }
    }

    private Reservasi mapRow(ResultSet rs) throws SQLException {
        Reservasi r = new Reservasi();
        r.setId(rs.getInt("id"));
        r.setUserId(rs.getInt("user_id"));
        r.setNamaPelanggan(rs.getString("pelanggan"));
        r.setHpPelanggan(rs.getString("hp"));
        r.setBarangId(rs.getInt("barang_id"));
        r.setNamaBarang(rs.getString("barang"));
        Date mulai = rs.getDate("tgl_mulai");
        Date selesai = rs.getDate("tgl_selesai");
        if (mulai != null) {
            r.setTglMulai(mulai.toLocalDate());
        }
        if (selesai != null) {
            r.setTglSelesai(selesai.toLocalDate());
        }
        r.setSewa(rs.getInt("sewa"));
        r.setDeposit(rs.getInt("deposit"));
        r.setDenda(rs.getInt("denda"));
        r.setStatus(rs.getString("status"));
        return r;
    }

    @Override
    public boolean hasDateConflict(Connection conn, int barangId, java.time.LocalDate tglMulai, java.time.LocalDate tglSelesai) throws SQLException {
        String sql = "SELECT 1 FROM reservasi WHERE barang_id = ? "
                + "AND status IN ('Menunggu Pembayaran', 'Menunggu', 'Perlu Perbaikan', 'Dikonfirmasi', 'Dipinjam') "
                + "AND daterange(tgl_mulai, tgl_selesai, '[]') && daterange(?, ?, '[]') LIMIT 1";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, barangId);
            ps.setDate(2, Date.valueOf(tglMulai));
            ps.setDate(3, Date.valueOf(tglSelesai));
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next();
            }
        }
    }

    @Override
    public int insertWalkIn(Connection conn, Reservasi reservasi) throws SQLException {
        String sql = "INSERT INTO reservasi (user_id, barang_id, tgl_mulai, tgl_selesai, sewa, deposit, denda, status, catatan_customer) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?) RETURNING id";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, reservasi.getUserId());
            ps.setInt(2, reservasi.getBarangId());
            ps.setDate(3, Date.valueOf(reservasi.getTglMulai()));
            ps.setDate(4, Date.valueOf(reservasi.getTglSelesai()));
            ps.setInt(5, reservasi.getSewa());
            ps.setInt(6, reservasi.getDeposit());
            ps.setInt(7, reservasi.getDenda());
            ps.setString(8, reservasi.getStatus());
            ps.setString(9, "Walk-in staff");
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt("id");
                }
            }
        }
        throw new SQLException("Gagal menyimpan reservasi walk-in");
    }

    @Override
    public void markReturned(Connection conn, int reservasiId, String nextStatus) throws SQLException {
        String sql = "UPDATE reservasi SET status = ? WHERE id = ?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, nextStatus);
            ps.setInt(2, reservasiId);
            int updated = ps.executeUpdate();
            if (updated == 0) {
                throw new SQLException("Data reservasi #" + reservasiId + " tidak ditemukan");
            }
        }
    }
}
