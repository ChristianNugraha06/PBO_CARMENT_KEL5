package id.carment.app.repository;

import id.carment.app.model.Inspeksi;
import java.sql.Connection;
import java.sql.SQLException;

public interface InspeksiRepository {

    void insert(Connection conn, Inspeksi inspeksi) throws SQLException;

    void insertMaintenanceTicket(Connection conn, int barangId, String masalah, Inspeksi inspeksi) throws SQLException;
}
