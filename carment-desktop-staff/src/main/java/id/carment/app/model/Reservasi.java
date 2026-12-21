package id.carment.app.model;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class Reservasi {

    private int id;
    private int userId;
    private String namaPelanggan;
    private String hpPelanggan;
    private int barangId;
    private String namaBarang;
    private LocalDate tglMulai;
    private LocalDate tglSelesai;
    private int sewa;
    private int deposit;
    private int denda;
    private String status;

    public Reservasi() {
    }

    public long getDurasiHari() {
        if (tglMulai == null || tglSelesai == null) {
            return 1;
        }
        return Math.max(1, ChronoUnit.DAYS.between(tglMulai, tglSelesai) + 1);
    }

    public boolean bisaDikembalikan() {
        return "Dipinjam".equalsIgnoreCase(status) || "Dikonfirmasi".equalsIgnoreCase(status);
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getUserId() {
        return userId;
    }

    public void setUserId(int userId) {
        this.userId = userId;
    }

    public String getNamaPelanggan() {
        return namaPelanggan;
    }

    public void setNamaPelanggan(String namaPelanggan) {
        this.namaPelanggan = namaPelanggan;
    }

    public String getHpPelanggan() {
        return hpPelanggan;
    }

    public void setHpPelanggan(String hpPelanggan) {
        this.hpPelanggan = hpPelanggan;
    }

    public int getBarangId() {
        return barangId;
    }

    public void setBarangId(int barangId) {
        this.barangId = barangId;
    }

    public String getNamaBarang() {
        return namaBarang;
    }

    public void setNamaBarang(String namaBarang) {
        this.namaBarang = namaBarang;
    }

    public LocalDate getTglMulai() {
        return tglMulai;
    }

    public void setTglMulai(LocalDate tglMulai) {
        this.tglMulai = tglMulai;
    }

    public LocalDate getTglSelesai() {
        return tglSelesai;
    }

    public void setTglSelesai(LocalDate tglSelesai) {
        this.tglSelesai = tglSelesai;
    }

    public int getSewa() {
        return sewa;
    }

    public void setSewa(int sewa) {
        this.sewa = sewa;
    }

    public int getDeposit() {
        return deposit;
    }

    public void setDeposit(int deposit) {
        this.deposit = deposit;
    }

    public int getDenda() {
        return denda;
    }

    public void setDenda(int denda) {
        this.denda = denda;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}
