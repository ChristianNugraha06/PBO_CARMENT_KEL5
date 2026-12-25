package id.carment.app.repository;

import id.carment.app.model.Reservasi;
import id.carment.app.model.TransaksiException;
import java.sql.Connection;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.List;

public interface ReservasiRepository {

    List<Reservasi> findActiveReservations() throws TransaksiException;

    List<Reservasi> findHistoryReservations() throws TransaksiException;

    boolean hasDateConflict(Connection conn, int barangId, LocalDate tglMulai, LocalDate tglSelesai) throws SQLException;

    int insertWalkIn(Connection conn, Reservasi reservasi) throws SQLException;

    void markReturned(Connection conn, int reservasiId, String nextStatus) throws SQLException;
}
