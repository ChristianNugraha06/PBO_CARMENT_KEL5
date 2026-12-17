package id.carment.app.repository;

import id.carment.app.PasswordHasher;
import id.carment.app.config.DatabaseConfig;
import id.carment.app.model.PelangganUser;
import id.carment.app.model.Pengguna;
import id.carment.app.model.StaffUser;
import id.carment.app.model.TransaksiException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class JdbcUserRepository implements UserRepository {

    private final DatabaseConfig dbConfig;

    public JdbcUserRepository(DatabaseConfig dbConfig) {
        this.dbConfig = dbConfig;
    }

    @Override
    public Pengguna authenticate(String email, String password) throws TransaksiException {
        String sql = "SELECT id, nama, email, hp, password, role FROM users WHERE LOWER(email) = LOWER(?) LIMIT 1";
        try (Connection conn = dbConfig.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, email);
            try (ResultSet rs = ps.executeQuery()) {
                if (!rs.next()) {
                    return null;
                }
                String storedHash = rs.getString("password");
                if (!PasswordHasher.verify(password, storedHash)) {
                    return null;
                }
                int id = rs.getInt("id");
                String nama = rs.getString("nama");
                String mail = rs.getString("email");
                String hp = rs.getString("hp");
                String role = rs.getString("role");
                if ("staff".equalsIgnoreCase(role) || "owner".equalsIgnoreCase(role)) {
                    StaffUser staff = new StaffUser(id, nama, mail, hp);
                    staff.setRole(role);
                    return staff;
                }
                return new PelangganUser(id, nama, mail, hp);
            }
        } catch (SQLException ex) {
            throw new TransaksiException("Gagal memverifikasi akun ke database: " + ex.getMessage(), ex);
        }
    }

    @Override
    public int findOrCreateWalkInCustomer(Connection conn, String nama, String hp) throws SQLException {
        String cleanHp = hp.trim();
        String findSql = "SELECT id FROM users WHERE hp = ? ORDER BY id ASC LIMIT 1";
        try (PreparedStatement ps = conn.prepareStatement(findSql)) {
            ps.setString(1, cleanHp);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt("id");
                }
            }
        }

        String slugDigits = cleanHp.replaceAll("[^0-9]", "");
        if (slugDigits.isEmpty()) {
            slugDigits = String.valueOf(System.currentTimeMillis());
        }
        String syntheticEmail = "walkin." + slugDigits + "@carment.local";
        String defaultHash = PasswordHasher.hashBcrypt("walkin-" + slugDigits);

        String insertSql = "INSERT INTO users (nama, email, hp, password, role) VALUES (?, ?, ?, ?, 'customer') "
                + "ON CONFLICT (email) DO UPDATE SET nama = EXCLUDED.nama, hp = EXCLUDED.hp RETURNING id";
        try (PreparedStatement ps = conn.prepareStatement(insertSql)) {
            ps.setString(1, nama.trim());
            ps.setString(2, syntheticEmail);
            ps.setString(3, cleanHp);
            ps.setString(4, defaultHash);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt("id");
                }
            }
        }
        throw new SQLException("Gagal membuat atau menemukan data pelanggan walk-in");
    }
}
