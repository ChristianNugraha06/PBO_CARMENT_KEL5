package id.carment.app;

import id.carment.app.config.DatabaseConfig;
import id.carment.app.repository.JdbcBarangRepository;
import id.carment.app.repository.JdbcInspeksiRepository;
import id.carment.app.repository.JdbcReservasiRepository;
import id.carment.app.repository.JdbcUserRepository;
import id.carment.app.service.LayananBarangService;
import id.carment.app.service.LayananReservasiService;
import id.carment.app.ui.LoginFrame;
import javax.swing.SwingUtilities;
import javax.swing.UIManager;

public class Main {

    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception ignored) {
        }

        SwingUtilities.invokeLater(() -> {
            DatabaseConfig dbConfig = new DatabaseConfig();
            JdbcUserRepository userRepo = new JdbcUserRepository(dbConfig);
            JdbcBarangRepository barangRepo = new JdbcBarangRepository(dbConfig);
            JdbcReservasiRepository reservasiRepo = new JdbcReservasiRepository(dbConfig);
            JdbcInspeksiRepository inspeksiRepo = new JdbcInspeksiRepository(dbConfig);

            LayananBarangService barangService = new LayananBarangService(barangRepo);
            LayananReservasiService reservasiService = new LayananReservasiService(dbConfig, reservasiRepo, barangRepo, inspeksiRepo);

            LoginFrame loginFrame = new LoginFrame(userRepo, barangService, reservasiService);
            loginFrame.setVisible(true);
        });
    }
}
