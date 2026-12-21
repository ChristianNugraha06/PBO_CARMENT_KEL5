package id.carment.app.model;

public class Barang {

    private int id;
    private String nama;
    private String kategori;
    private int harga;
    private int deposit;
    private String spesifikasi;
    private String kondisi;
    private String status;

    public Barang() {
        this.status = "Available";
    }

    public Barang(int id, String nama, String kategori, int harga, int deposit,
                  String spesifikasi, String kondisi, String status) {
        this.id = id;
        setNama(nama);
        setKategori(kategori);
        setHarga(harga);
        setDeposit(deposit);
        setSpesifikasi(spesifikasi);
        setKondisi(kondisi);
        setStatus(status);
    }

    public boolean bisaDisewakan() {
        return "Available".equalsIgnoreCase(status);
    }

    public int hitungTotalBiaya(int jumlahHari) {
        int hari = Math.max(1, jumlahHari);
        return (harga * hari) + deposit;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNama() {
        return nama;
    }

    public final void setNama(String nama) {
        this.nama = nama == null ? "" : nama.trim();
    }

    public String getKategori() {
        return kategori;
    }

    public final void setKategori(String kategori) {
        this.kategori = kategori == null ? "" : kategori.trim();
    }

    public int getHarga() {
        return harga;
    }

    public final void setHarga(int harga) {
        this.harga = Math.max(0, harga);
    }

    public int getDeposit() {
        return deposit;
    }

    public final void setDeposit(int deposit) {
        this.deposit = Math.max(0, deposit);
    }

    public String getSpesifikasi() {
        return spesifikasi;
    }

    public final void setSpesifikasi(String spesifikasi) {
        this.spesifikasi = spesifikasi == null ? "" : spesifikasi.trim();
    }

    public String getKondisi() {
        return kondisi;
    }

    public final void setKondisi(String kondisi) {
        this.kondisi = kondisi == null ? "" : kondisi.trim();
    }

    public String getStatus() {
        return status;
    }

    public final void setStatus(String status) {
        this.status = (status == null || status.isBlank()) ? "Available" : status.trim();
    }

    @Override
    public String toString() {
        return nama + " (" + kategori + " - Rp " + String.format("%,d", harga).replace(',', '.') + "/hari)";
    }
}
