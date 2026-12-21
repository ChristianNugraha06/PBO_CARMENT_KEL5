package id.carment.app.ui;

import id.carment.app.model.Barang;
import id.carment.app.model.Pengguna;
import id.carment.app.model.TransaksiException;
import id.carment.app.model.ValidasiException;
import id.carment.app.service.LayananBarangService;
import java.awt.Frame;
import java.util.List;
import javax.swing.JOptionPane;

public class FormBarangDialog extends javax.swing.JDialog {

    private Pengguna currentUser;
    private LayananBarangService barangService;
    private Barang existingItem;
    private boolean saved = false;

    public FormBarangDialog(Frame owner, boolean modal) {
        super(owner, modal);
        initComponents();
        getRootPane().setDefaultButton(simpanButton);
    }

    public FormBarangDialog(Frame owner,
                            Pengguna currentUser,
                            LayananBarangService barangService,
                            List<String> categories,
                            Barang existingItem) {
        this(owner, true);
        this.currentUser = currentUser;
        this.barangService = barangService;
        this.existingItem = existingItem;
        setTitle(existingItem == null ? "Tambah Barang" : "Edit Barang");

        for (String c : categories) {
            kategoriCombo.addItem(c);
        }

        if (existingItem != null) {
            namaField.setText(existingItem.getNama());
            kategoriCombo.setSelectedItem(existingItem.getKategori());
            hargaField.setText(String.valueOf(existingItem.getHarga()));
            depositField.setText(String.valueOf(existingItem.getDeposit()));
            spesifikasiArea.setText(existingItem.getSpesifikasi());
            kondisiField.setText(existingItem.getKondisi());
            if ("Maintenance".equalsIgnoreCase(existingItem.getStatus())) {
                maintenanceRadio.setSelected(true);
            } else {
                availableRadio.setSelected(true);
            }
        }
        setLocationRelativeTo(owner);
    }

    public boolean isSaved() {
        return saved;
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        statusGroup = new javax.swing.ButtonGroup();
        namaLabel = new javax.swing.JLabel();
        namaField = new javax.swing.JTextField();
        kategoriLabel = new javax.swing.JLabel();
        kategoriCombo = new javax.swing.JComboBox<>();
        hargaLabel = new javax.swing.JLabel();
        hargaField = new javax.swing.JTextField();
        depositLabel = new javax.swing.JLabel();
        depositField = new javax.swing.JTextField();
        spesifikasiLabel = new javax.swing.JLabel();
        spesifikasiScroll = new javax.swing.JScrollPane();
        spesifikasiArea = new javax.swing.JTextArea();
        kondisiLabel = new javax.swing.JLabel();
        kondisiField = new javax.swing.JTextField();
        statusLabel = new javax.swing.JLabel();
        availableRadio = new javax.swing.JRadioButton();
        maintenanceRadio = new javax.swing.JRadioButton();
        batalButton = new javax.swing.JButton();
        simpanButton = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Form Barang");

        namaLabel.setText("Nama:");

        kategoriLabel.setText("Kategori:");

        hargaLabel.setText("Harga / hari:");

        depositLabel.setText("Deposit:");

        spesifikasiLabel.setText("Spesifikasi:");

        spesifikasiArea.setColumns(20);
        spesifikasiArea.setRows(3);
        spesifikasiScroll.setViewportView(spesifikasiArea);

        kondisiLabel.setText("Kondisi:");

        kondisiField.setText("Baik");

        statusLabel.setText("Status:");

        statusGroup.add(availableRadio);
        availableRadio.setSelected(true);
        availableRadio.setText("Available");

        statusGroup.add(maintenanceRadio);
        maintenanceRadio.setText("Maintenance");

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
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(namaLabel)
                            .addComponent(kategoriLabel)
                            .addComponent(hargaLabel)
                            .addComponent(depositLabel)
                            .addComponent(spesifikasiLabel)
                            .addComponent(kondisiLabel)
                            .addComponent(statusLabel))
                        .addGap(18, 18, 18)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(namaField)
                            .addComponent(kategoriCombo, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(hargaField)
                            .addComponent(depositField)
                            .addComponent(spesifikasiScroll, javax.swing.GroupLayout.DEFAULT_SIZE, 280, Short.MAX_VALUE)
                            .addComponent(kondisiField)
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(availableRadio)
                                .addGap(18, 18, 18)
                                .addComponent(maintenanceRadio)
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
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(namaLabel)
                    .addComponent(namaField, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(kategoriLabel)
                    .addComponent(kategoriCombo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(hargaLabel)
                    .addComponent(hargaField, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(depositLabel)
                    .addComponent(depositField, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(spesifikasiLabel)
                    .addComponent(spesifikasiScroll, javax.swing.GroupLayout.PREFERRED_SIZE, 72, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(kondisiLabel)
                    .addComponent(kondisiField, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(statusLabel)
                    .addComponent(availableRadio)
                    .addComponent(maintenanceRadio))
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
        if (barangService == null) {
            return;
        }
        int harga;
        int deposit;
        try {
            harga = Integer.parseInt(hargaField.getText().trim());
            deposit = Integer.parseInt(depositField.getText().trim());
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Harga dan deposit harus berupa bilangan bulat (angka).", "Validasi Angka", JOptionPane.WARNING_MESSAGE);
            return;
        }

        int confirm = JOptionPane.showConfirmDialog(
                this,
                "Simpan data barang ini?",
                "Konfirmasi Simpan",
                JOptionPane.YES_NO_OPTION
        );
        if (confirm != JOptionPane.YES_OPTION) {
            return;
        }

        Barang target = existingItem == null ? new Barang() : existingItem;
        target.setNama(namaField.getText().trim());
        target.setKategori((String) kategoriCombo.getSelectedItem());
        target.setHarga(harga);
        target.setDeposit(deposit);
        target.setSpesifikasi(spesifikasiArea.getText().trim());
        target.setKondisi(kondisiField.getText().trim());
        target.setStatus(maintenanceRadio.isSelected() ? "Maintenance" : "Available");

        try {
            barangService.simpanBarang(currentUser, target, existingItem != null);
            saved = true;
            JOptionPane.showMessageDialog(this, "Data barang berhasil disimpan.");
            dispose();
        } catch (ValidasiException | TransaksiException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Gagal Menyimpan", JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_simpanButtonActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JRadioButton availableRadio;
    private javax.swing.JButton batalButton;
    private javax.swing.JTextField depositField;
    private javax.swing.JLabel depositLabel;
    private javax.swing.JTextField hargaField;
    private javax.swing.JLabel hargaLabel;
    private javax.swing.JComboBox<String> kategoriCombo;
    private javax.swing.JLabel kategoriLabel;
    private javax.swing.JTextField kondisiField;
    private javax.swing.JLabel kondisiLabel;
    private javax.swing.JRadioButton maintenanceRadio;
    private javax.swing.JTextField namaField;
    private javax.swing.JLabel namaLabel;
    private javax.swing.JButton simpanButton;
    private javax.swing.JTextArea spesifikasiArea;
    private javax.swing.JLabel spesifikasiLabel;
    private javax.swing.JScrollPane spesifikasiScroll;
    private javax.swing.ButtonGroup statusGroup;
    private javax.swing.JLabel statusLabel;
    // End of variables declaration//GEN-END:variables
}
