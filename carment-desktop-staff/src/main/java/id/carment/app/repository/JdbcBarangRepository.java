package id.carment.app.repository;

import id.carment.app.config.DatabaseConfig;
import id.carment.app.model.Barang;
import id.carment.app.model.TransaksiException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class JdbcBarangRepository implements BarangRepository {

    private final DatabaseConfig dbConfig;

    public JdbcBarangRepository(DatabaseConfig dbConfig) {
        this.dbConfig = dbConfig;
    }

    @Override
    public List<String> findAllCategories() throws TransaksiException {
        List<String> list = new ArrayList<>();
        String sql = "SELECT nama FROM kategori ORDER BY nama ASC";
        try (Connection conn = dbConfig.getConnection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                list.add(rs.getString("nama"));
            }
        } catch (SQLException ex) {
            throw new TransaksiException("Gagal memuat daftar kategori: " + ex.getMessage(), ex);
        }
        if (list.isEmpty()) {
            list.add("Kamera");
            list.add("Lensa");
            list.add("Aksesori");
        }
        return list;
    }

    @Override
    public List<Barang> findAll(String kategoriFilter) throws TransaksiException {
        List<Barang> list = new ArrayList<>();
        boolean filterAktif = kategoriFilter != null && !kategoriFilter.isBlank() && !"Semua kategori".equalsIgnoreCase(kategoriFilter.trim());
        String sql = filterAktif
                ? "SELECT id, nama, kategori, harga, deposit, spesifikasi, kondisi, status FROM barang WHERE kategori = ? ORDER BY nama ASC"
                : "SELECT id, nama, kategori, harga, deposit, spesifikasi, kondisi, status FROM barang ORDER BY nama ASC";

        try (Connection conn = dbConfig.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            if (filterAktif) {
                ps.setString(1, kategoriFilter.trim());
            }
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    list.add(mapRow(rs));
                }
            }
            return list;
        } catch (SQLException ex) {
            throw new TransaksiException("Gagal memuat daftar barang: " + ex.getMessage(), ex);
        }
    }

    @Override
    public Barang findById(Connection conn, int id) throws SQLException {
        String sql = "SELECT id, nama, kategori, harga, deposit, spesifikasi, kondisi, status FROM barang WHERE id = ?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() ? mapRow(rs) : null;
            }
        }
    }

    @Override
    public void insert(Barang barang) throws TransaksiException {
        String sql = "INSERT INTO barang (nama, kategori, harga, deposit, spesifikasi, kondisi, status) VALUES (?, ?, ?, ?, ?, ?, ?)";
        try (Connection conn = dbConfig.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, barang.getNama());
            ps.setString(2, barang.getKategori());
            ps.setInt(3, barang.getHarga());
            ps.setInt(4, barang.getDeposit());
            ps.setString(5, barang.getSpesifikasi());
            ps.setString(6, barang.getKondisi());
            ps.setString(7, barang.getStatus());
            ps.executeUpdate();
        } catch (SQLException ex) {
            throw new TransaksiException("Gagal menambah data barang: " + ex.getMessage(), ex);
        }
    }

    @Override
    public void update(Barang barang) throws TransaksiException {
        String sql = "UPDATE barang SET nama = ?, kategori = ?, harga = ?, deposit = ?, spesifikasi = ?, kondisi = ?, status = ? WHERE id = ?";
        try (Connection conn = dbConfig.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, barang.getNama());
            ps.setString(2, barang.getKategori());
            ps.setInt(3, barang.getHarga());
            ps.setInt(4, barang.getDeposit());
            ps.setString(5, barang.getSpesifikasi());
            ps.setString(6, barang.getKondisi());
            ps.setString(7, barang.getStatus());
            ps.setInt(8, barang.getId());
            ps.executeUpdate();
        } catch (SQLException ex) {
            throw new TransaksiException("Gagal memperbarui data barang: " + ex.getMessage(), ex);
        }
    }

    @Override
    public void updateStatus(Connection conn, int barangId, String status) throws SQLException {
        String sql = "UPDATE barang SET status = ? WHERE id = ?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, status);
            ps.setInt(2, barangId);
            ps.executeUpdate();
        }
    }

    private Barang mapRow(ResultSet rs) throws SQLException {
        return new Barang(
                rs.getInt("id"),
                rs.getString("nama"),
                rs.getString("kategori"),
                rs.getInt("harga"),
                rs.getInt("deposit"),
                rs.getString("spesifikasi"),
                rs.getString("kondisi"),
                rs.getString("status")
        );
    }
}
