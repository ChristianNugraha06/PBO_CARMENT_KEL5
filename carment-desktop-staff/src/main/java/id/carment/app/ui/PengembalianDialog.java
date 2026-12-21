package id.carment.app.ui;

import id.carment.app.model.Pengguna;
import id.carment.app.model.Reservasi;
import id.carment.app.model.TransaksiException;
import id.carment.app.model.ValidasiException;
import id.carment.app.service.LayananReservasiService;
import java.awt.Frame;
import javax.swing.JOptionPane;

public class PengembalianDialog extends javax.swing.JDialog {

    private Pengguna currentUser;
    private LayananReservasiService reservasiService;
    private Reservasi reservasi;
    private boolean saved = false;

    public PengembalianDialog(Frame owner, boolean modal) {
        super(owner, modal);
        initComponents();
        getRootPane().setDefaultButton(simpanButton);
    }

    public PengembalianDialog(Frame owner,
                              Pengguna currentUser,
                              LayananReservasiService reservasiService,
                              Reservasi reservasi) {
        this(owner, true);
        this.currentUser = currentUser;
        this.reservasiService = reservasiService;
        this.reservasi = reservasi;

        setTitle("Pengembalian & Inspeksi - " + reservasi.getNamaBarang());
        infoLabel.setText(
                "Reservasi #" + reservasi.getId()
                        + " | Pelanggan: " + reservasi.getNamaPelanggan()
                        + " | Unit: " + reservasi.getNamaBarang()
        );
        setLocationRelativeTo(owner);
    }

    public boolean isSaved() {
        return saved;
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        kondisiGroup = new javax.swing.ButtonGroup();
        infoLabel = new javax.swing.JLabel();
        kondisiLabel = new javax.swing.JLabel();
        baikRadio = new javax.swing.JRadioButton();
        kurangBaikRadio = new javax.swing.JRadioButton();
        rusakRadio = new javax.swing.JRadioButton();
        catatanLabel = new javax.swing.JLabel();
        catatanScroll = new javax.swing.JScrollPane();
        catatanArea = new javax.swing.JTextArea();
        batalButton = new javax.swing.JButton();
        simpanButton = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Pengembalian & Inspeksi");

        infoLabel.setText("Reservasi # - | Pelanggan: - | Unit: -");

        kondisiLabel.setText("Kondisi unit:");

        kondisiGroup.add(baikRadio);
        baikRadio.setSelected(true);
        baikRadio.setText("Baik");

        kondisiGroup.add(kurangBaikRadio);
        kurangBaikRadio.setText("Kurang Baik");

        kondisiGroup.add(rusakRadio);
        rusakRadio.setText("Rusak");

        catatanLabel.setText("Catatan inspeksi:");

        catatanArea.setColumns(20);
        catatanArea.setRows(4);
        catatanScroll.setViewportView(catatanArea);

        batalButton.setText("Batal");
        batalButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                batalButtonActionPerformed(evt);
            }
        });

        simpanButton.setText("Simpan");
        simpanButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                simpanButtonActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(infoLabel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(kondisiLabel)
                            .addComponent(catatanLabel))
                        .addGap(18, 18, 18)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(catatanScroll, javax.swing.GroupLayout.DEFAULT_SIZE, 300, Short.MAX_VALUE)
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(baikRadio)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(kurangBaikRadio)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(rusakRadio)
                                .addGap(0, 0, Short.MAX_VALUE))))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addGap(0, 0, Short.MAX_VALUE)
                        .addComponent(batalButton)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(simpanButton)))
                .addGap(18, 18, 18))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(16, 16, 16)
                .addComponent(infoLabel)
                .addGap(16, 16, 16)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(kondisiLabel)
                    .addComponent(baikRadio)
                    .addComponent(kurangBaikRadio)
                    .addComponent(rusakRadio))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(catatanLabel)
                    .addComponent(catatanScroll, javax.swing.GroupLayout.PREFERRED_SIZE, 90, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(simpanButton)
                    .addComponent(batalButton))
                .addContainerGap(16, Short.MAX_VALUE))
        );

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void batalButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_batalButtonActionPerformed
        dispose();
    }//GEN-LAST:event_batalButtonActionPerformed

    private void simpanButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_simpanButtonActionPerformed
        if (reservasiService == null) {
            return;
        }
        String kondisi = baikRadio.isSelected() ? "Baik"
                : kurangBaikRadio.isSelected() ? "Kurang Baik"
                : "Rusak";

        try {
            reservasiService.prosesPengembalian(
                    currentUser,
                    reservasi,
                    kondisi,
                    catatanArea.getText().trim()
            );
            saved = true;
            JOptionPane.showMessageDialog(this, "Pengembalian dan inspeksi berhasil disimpan.");
            dispose();
        } catch (ValidasiException | TransaksiException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Gagal Memproses Pengembalian", JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_simpanButtonActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JRadioButton baikRadio;
    private javax.swing.JButton batalButton;
    private javax.swing.JTextArea catatanArea;
    private javax.swing.JLabel catatanLabel;
    private javax.swing.JScrollPane catatanScroll;
    private javax.swing.JLabel infoLabel;
    private javax.swing.ButtonGroup kondisiGroup;
    private javax.swing.JLabel kondisiLabel;
    private javax.swing.JRadioButton kurangBaikRadio;
    private javax.swing.JRadioButton rusakRadio;
    private javax.swing.JButton simpanButton;
    // End of variables declaration//GEN-END:variables
}
