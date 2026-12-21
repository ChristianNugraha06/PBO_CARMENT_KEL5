package id.carment.app.ui;

import id.carment.app.model.Pengguna;
import id.carment.app.repository.UserRepository;
import id.carment.app.service.LayananBarangService;
import id.carment.app.service.LayananReservasiService;
import java.awt.BorderLayout;
import java.awt.FlowLayout;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTabbedPane;

public class MainStaffFrame extends JFrame {

    private final Pengguna currentUser;
    private final UserRepository userRepository;
    private final LayananBarangService barangService;
    private final LayananReservasiService reservasiService;

    private final DaftarBarangPanel daftarBarangPanel;
    private final ReservasiWalkInPanel walkInPanel;
    private final DaftarReservasiPanel daftarReservasiPanel;

    public MainStaffFrame(Pengguna currentUser,
                          UserRepository userRepository,
                          LayananBarangService barangService,
                          LayananReservasiService reservasiService) {
        super("CARMENT Desktop - " + currentUser.getNama() + " (" + currentUser.getLabelPeran() + ")");
        this.currentUser = currentUser;
        this.userRepository = userRepository;
        this.barangService = barangService;
        this.reservasiService = reservasiService;

        this.daftarBarangPanel = new DaftarBarangPanel(this, currentUser, barangService);
        this.daftarReservasiPanel = new DaftarReservasiPanel(this, currentUser, reservasiService, this::muatUlangSemuaData);
        this.walkInPanel = new ReservasiWalkInPanel(currentUser, userRepository, barangService, reservasiService, this::muatUlangSemuaData);

        initComponents();
        muatUlangSemuaData();
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(980, 620);
        setLocationRelativeTo(null);
    }

    private void initComponents() {
        JPanel root = new JPanel(new BorderLayout(8, 8));
        root.setBorder(BorderFactory.createEmptyBorder(10, 12, 10, 12));

        JPanel topBar = new JPanel(new BorderLayout());
        topBar.add(new JLabel("Petugas aktif: " + currentUser.getNama() + " <" + currentUser.getEmail() + ">"), BorderLayout.WEST);

        JPanel rightActions = new JPanel(new FlowLayout(FlowLayout.RIGHT, 6, 0));
        JButton refreshBtn = new JButton("Refresh Data");
        refreshBtn.addActionListener(e -> muatUlangSemuaData());
        JButton logoutBtn = new JButton("Logout");
        logoutBtn.addActionListener(e -> {
            new LoginFrame(userRepository, barangService, reservasiService).setVisible(true);
            dispose();
        });
        rightActions.add(refreshBtn);
        rightActions.add(logoutBtn);
        topBar.add(rightActions, BorderLayout.EAST);

        root.add(topBar, BorderLayout.NORTH);

        JTabbedPane tabs = new JTabbedPane();
        tabs.addTab("Daftar Barang", daftarBarangPanel);
        tabs.addTab("Reservasi Walk-In", walkInPanel);
        tabs.addTab("Daftar Reservasi", daftarReservasiPanel);

        root.add(tabs, BorderLayout.CENTER);
        setContentPane(root);
    }

    public final void muatUlangSemuaData() {
        daftarBarangPanel.muatData();
        walkInPanel.muatPilihanBarang();
        daftarReservasiPanel.muatData();
    }
}
