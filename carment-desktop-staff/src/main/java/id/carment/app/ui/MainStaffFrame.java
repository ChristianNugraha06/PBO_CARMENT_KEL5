package id.carment.app.ui;

import id.carment.app.model.Pengguna;
import id.carment.app.repository.UserRepository;
import id.carment.app.service.LayananBarangService;
import id.carment.app.service.LayananReservasiService;

public class MainStaffFrame extends javax.swing.JFrame {

    private Pengguna currentUser;
    private UserRepository userRepository;
    private LayananBarangService barangService;
    private LayananReservasiService reservasiService;

    private DaftarBarangPanel daftarBarangPanel;
    private ReservasiWalkInPanel walkInPanel;
    private DaftarReservasiPanel daftarReservasiPanel;
    private DaftarRiwayatPanel daftarRiwayatPanel;

    public MainStaffFrame() {
        initComponents();
    }

    public MainStaffFrame(Pengguna currentUser,
                          UserRepository userRepository,
                          LayananBarangService barangService,
                          LayananReservasiService reservasiService) {
        this();
        this.currentUser = currentUser;
        this.userRepository = userRepository;
        this.barangService = barangService;
        this.reservasiService = reservasiService;

        setTitle("CARMENT Desktop - " + currentUser.getNama() + " (" + currentUser.getLabelPeran() + ")");
        petugasLabel.setText("Petugas aktif: " + currentUser.getNama() + " <" + currentUser.getEmail() + ">");

        this.daftarBarangPanel = new DaftarBarangPanel(this, currentUser, barangService);
        this.daftarReservasiPanel = new DaftarReservasiPanel(this, currentUser, reservasiService, this::muatUlangSemuaData);
        this.walkInPanel = new ReservasiWalkInPanel(currentUser, userRepository, barangService, reservasiService, this::muatUlangSemuaData);
        this.daftarRiwayatPanel = new DaftarRiwayatPanel(reservasiService);

        mainTabs.addTab("Daftar Barang", daftarBarangPanel);
        mainTabs.addTab("Reservasi Walk-In", walkInPanel);
        mainTabs.addTab("Daftar Reservasi", daftarReservasiPanel);
        mainTabs.addTab("Riwayat Reservasi", daftarRiwayatPanel);

        muatUlangSemuaData();
        setSize(980, 620);
        setLocationRelativeTo(null);
    }

    public final void muatUlangSemuaData() {
        if (daftarBarangPanel != null) {
            daftarBarangPanel.muatData();
        }
        if (walkInPanel != null) {
            walkInPanel.muatPilihanBarang();
        }
        if (daftarReservasiPanel != null) {
            daftarReservasiPanel.muatData();
        }
        if (daftarRiwayatPanel != null) {
            daftarRiwayatPanel.muatData();
        }
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        petugasLabel = new javax.swing.JLabel();
        refreshButton = new javax.swing.JButton();
        logoutButton = new javax.swing.JButton();
        mainTabs = new javax.swing.JTabbedPane();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("CARMENT Desktop - Staff");

        petugasLabel.setText("Petugas aktif: -");

        refreshButton.setText("Refresh Data");
        refreshButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                refreshButtonActionPerformed(evt);
            }
        });

        logoutButton.setText("Logout");
        logoutButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                logoutButtonActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(12, 12, 12)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(mainTabs)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(petugasLabel)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 480, Short.MAX_VALUE)
                        .addComponent(refreshButton)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(logoutButton)))
                .addGap(12, 12, 12))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(10, 10, 10)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(petugasLabel)
                    .addComponent(refreshButton)
                    .addComponent(logoutButton))
                .addGap(10, 10, 10)
                .addComponent(mainTabs, javax.swing.GroupLayout.DEFAULT_SIZE, 540, Short.MAX_VALUE)
                .addGap(12, 12, 12))
        );

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void refreshButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_refreshButtonActionPerformed
        muatUlangSemuaData();
    }//GEN-LAST:event_refreshButtonActionPerformed

    private void logoutButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_logoutButtonActionPerformed
        new LoginFrame(userRepository, barangService, reservasiService).setVisible(true);
        dispose();
    }//GEN-LAST:event_logoutButtonActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton logoutButton;
    private javax.swing.JTabbedPane mainTabs;
    private javax.swing.JLabel petugasLabel;
    private javax.swing.JButton refreshButton;
    // End of variables declaration//GEN-END:variables
}
