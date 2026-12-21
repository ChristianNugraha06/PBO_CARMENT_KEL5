package id.carment.app.service;

import id.carment.app.model.Barang;
import id.carment.app.model.Pengguna;
import id.carment.app.model.TransaksiException;
import id.carment.app.model.ValidasiException;
import id.carment.app.repository.BarangRepository;
import java.util.List;

public class LayananBarangService extends LayananOperasionalStaff {

    private final BarangRepository barangRepository;

    public LayananBarangService(BarangRepository barangRepository) {
        this.barangRepository = barangRepository;
    }

    public List<String> ambilKategori() throws TransaksiException {
        return barangRepository.findAllCategories();
    }

    public List<Barang> ambilDaftarBarang(String kategoriFilter) throws TransaksiException {
        return barangRepository.findAll(kategoriFilter);
    }

    public void simpanBarang(Pengguna actor, Barang barang, boolean isEdit)
            throws ValidasiException, TransaksiException {
        pastikanAksesStaff(actor);
        validasiBarang(barang);
        if (isEdit) {
            barangRepository.update(barang);
        } else {
            barangRepository.insert(barang);
        }
    }

    private void validasiBarang(Barang barang) throws ValidasiException {
        if (barang == null) {
            throw new ValidasiException("Data barang tidak boleh kosong.");
        }
        if (barang.getNama() == null || barang.getNama().isBlank()) {
            throw new ValidasiException("Nama barang wajib diisi.");
        }
        if (barang.getKategori() == null || barang.getKategori().isBlank()) {
            throw new ValidasiException("Kategori barang wajib dipilih.");
        }
        if (barang.getHarga() <= 0) {
            throw new ValidasiException("Harga sewa per hari harus lebih dari 0.");
        }
        if (barang.getDeposit() < 0) {
            throw new ValidasiException("Deposit tidak boleh bernilai negatif.");
        }
        String st = barang.getStatus();
        if (!"Available".equals(st) && !"Maintenance".equals(st) && !"Rented".equals(st)) {
            throw new ValidasiException("Status barang tidak valid: " + st);
        }
    }
}
