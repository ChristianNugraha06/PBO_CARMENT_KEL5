package id.carment.app.model;

import java.time.LocalDate;

public class Inspeksi {

    private int id;
    private int reservasiId;
    private String kondisi;
    private String catatan;
    private LocalDate tanggal;

    public Inspeksi() {
        this.kondisi = "Baik";
        this.tanggal = LocalDate.now();
    }

    public Inspeksi(int reservasiId, String kondisi, String catatan, LocalDate tanggal) {
        this.reservasiId = reservasiId;
        setKondisi(kondisi);
        setCatatan(catatan);
        this.tanggal = tanggal == null ? LocalDate.now() : tanggal;
    }

    public boolean perluMaintenance() {
        return "Rusak".equalsIgnoreCase(kondisi);
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getReservasiId() {
        return reservasiId;
    }

    public void setReservasiId(int reservasiId) {
        this.reservasiId = reservasiId;
    }

    public String getKondisi() {
        return kondisi;
    }

    public final void setKondisi(String kondisi) {
        this.kondisi = kondisi == null ? "Baik" : kondisi.trim();
    }

    public String getCatatan() {
        return catatan;
    }

    public final void setCatatan(String catatan) {
        this.catatan = catatan == null ? "" : catatan.trim();
    }

    public LocalDate getTanggal() {
        return tanggal;
    }

    public void setTanggal(LocalDate tanggal) {
        this.tanggal = tanggal;
    }
}
