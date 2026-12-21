package id.carment.app.repository;

import id.carment.app.model.Barang;
import id.carment.app.model.TransaksiException;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.List;

public interface BarangRepository {

    List<String> findAllCategories() throws TransaksiException;

    List<Barang> findAll(String kategoriFilter) throws TransaksiException;

    Barang findById(Connection conn, int id) throws SQLException;

    void insert(Barang barang) throws TransaksiException;

    void update(Barang barang) throws TransaksiException;

    void updateStatus(Connection conn, int barangId, String status) throws SQLException;
}
