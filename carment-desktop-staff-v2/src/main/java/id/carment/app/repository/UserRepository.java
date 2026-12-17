package id.carment.app.repository;

import id.carment.app.model.Pengguna;
import id.carment.app.model.TransaksiException;
import java.sql.Connection;
import java.sql.SQLException;

public interface UserRepository {

    Pengguna authenticate(String email, String password) throws TransaksiException;

    int findOrCreateWalkInCustomer(Connection conn, String nama, String hp) throws SQLException;
}
