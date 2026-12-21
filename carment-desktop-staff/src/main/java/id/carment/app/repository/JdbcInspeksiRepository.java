package id.carment.app.repository;

import id.carment.app.config.DatabaseConfig;
import id.carment.app.model.Inspeksi;
import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class JdbcInspeksiRepository implements InspeksiRepository {

    private final DatabaseConfig dbConfig;

    public JdbcInspeksiRepository() {
        this.dbConfig = new DatabaseConfig();
    }

    public JdbcInspeksiRepository(DatabaseConfig dbConfig) {
        this.dbConfig = dbConfig;
    }

    @Override
    public void insert(Connection conn, Inspeksi inspeksi) throws SQLException {
        String sql = "INSERT INTO inspeksi (reservasi_id, kondisi, catatan, tgl) VALUES (?, ?, ?, ?)";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, inspeksi.getReservasiId());
            ps.setString(2, inspeksi.getKondisi());
            ps.setString(3, inspeksi.getCatatan());
            ps.setDate(4, Date.valueOf(inspeksi.getTanggal()));
            ps.executeUpdate();
        }
    }

    @Override
    public void insertMaintenanceTicket(Connection conn, int barangId, String masalah, Inspeksi inspeksi) throws SQLException {
        String sql = "INSERT INTO maintenance (barang_id, masalah, status, tgl) VALUES (?, ?, 'Dibuka', ?)";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, barangId);
            ps.setString(2, masalah);
            ps.setDate(3, Date.valueOf(inspeksi.getTanggal()));
            ps.executeUpdate();
        }
    }
}
