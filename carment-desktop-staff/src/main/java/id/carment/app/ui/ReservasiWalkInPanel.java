package id.carment.app.ui;

import id.carment.app.model.Barang;
import id.carment.app.model.Pengguna;
import id.carment.app.model.TransaksiException;
import id.carment.app.model.ValidasiException;
import id.carment.app.repository.UserRepository;
import id.carment.app.service.LayananBarangService;
import id.carment.app.service.LayananReservasiService;
import java.util.List;
import javax.swing.JOptionPane;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;

public class ReservasiWalkInPanel extends javax.swing.JPanel {

    private Pengguna currentUser;
    private UserRepository userRepository;
    private LayananBarangService barangService;
    private LayananReservasiService reservasiService;
    private Runnable onSuccessCallback;

    public ReservasiWalkInPanel() {
        initComponents();
        barangCombo.addActionListener(e -> perbaruiRingkasan());
        jumlahHariField.getDocument().addDocumentListener(new DocumentListener() {
            @Override
            public void insertUpdate(DocumentEvent e) {
                perbaruiRingkasan();
            }

            @Override
            public void removeUpdate(DocumentEvent e) {
                perbaruiRingkasan();
            }

            @Override
            public void changedUpdate(DocumentEvent e) {
                perbaruiRingkasan();
            }
        });
    }

    public ReservasiWalkInPanel(Pengguna currentUser,
                                UserRepository userRepository,
                                LayananBarangService barangService,
                                LayananReservasiService reservasiService,
                                Runnable onSuccessCallback) {
        this();
        this.currentUser = currentUser;
        this.userRepository = userRepository;
        this.barangService = barangService;
        this.reservasiService = reservasiService;
        this.onSuccessCallback = onSuccessCallback;
    }

    public void muatPilihanBarang() {
        barangCombo.removeAllItems();
        if (barangService == null) {
            perbaruiRingkasan();
            return;
        }
        try {
            List<Barang> items = barangService.ambilDaftarBarang(null);
            for (Barang b : items) {
                if (b.bisaDisewakan()) {
                    barangCombo.addItem(b);
                }
            }
        } catch (TransaksiException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Kesalahan", JOptionPane.ERROR_MESSAGE);
        }
        perbaruiRingkasan();
    }

    private void perbaruiRingkasan() {
        Barang selected = (Barang) barangCombo.getSelectedItem();
        if (selected == null) {
            ringkasanLabel.setText("Ringkasan biaya: tidak ada unit Available");
            return;
        }
        int hari;
        try {
            hari = Integer.parseInt(jumlahHariField.getText().trim());
            if (hari <= 0) {
                ringkasanLabel.setText("Ringkasan biaya: jumlah hari harus >= 1");
                return;
            }
        } catch (NumberFormatException ex) {
            ringkasanLabel.setText("Ringkasan biaya: masukkan angka hari yang valid");
            return;
        }
        int sewa = selected.getHarga() * hari;
        int deposit = selected.getDeposit();
        int total = sewa + deposit;
        ringkasanLabel.setText(String.format(
                "Sewa (%d hari): Rp %,d | Deposit: Rp %,d | Total: Rp %,d",
                hari, sewa, deposit, total
        ).replace(',', '.'));
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        judulLabel = new javax.swing.JLabel();
        namaLabel = new javax.swing.JLabel();
        namaPelangganField = new javax.swing.JTextField();
        hpLabel = new javax.swing.JLabel();
        hpPelangganField = new javax.swing.JTextField();
        barangLabel = new javax.swing.JLabel();
        barangCombo = new javax.swing.JComboBox<>();
        hariLabel = new javax.swing.JLabel();
        jumlahHariField = new javax.swing.JTextField();
        sudahBayarCheck = new javax.swing.JCheckBox();
        ringkasanLabel = new javax.swing.JLabel();
        simpanButton = new javax.swing.JButton();

        judulLabel.setFont(new java.awt.Font("Segoe UI", 1, 15)); // NOI18N
        judulLabel.setText("Reservasi Walk-In");

        namaLabel.setText("Nama pelanggan:");

        hpLabel.setText("No. HP pelanggan:");

        barangLabel.setText("Barang:");

        hariLabel.setText("Jumlah hari:");

        jumlahHariField.setText("1");

        sudahBayarCheck.setText("Sudah bayar");

        ringkasanLabel.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        ringkasanLabel.setText("Ringkasan biaya: -");

        simpanButton.setText("Simpan");
        simpanButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                simpanButtonActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(judulLabel)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(namaLabel)
                            .addComponent(hpLabel)
                            .addComponent(barangLabel)
                            .addComponent(hariLabel))
                        .addGap(18, 18, 18)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(namaPelangganField)
                            .addComponent(hpPelangganField)
                            .addComponent(barangCombo, 0, 320, Short.MAX_VALUE)
                            .addComponent(jumlahHariField)
                            .addComponent(sudahBayarCheck)
                            .addComponent(ringkasanLabel)
                            .addComponent(simpanButton, javax.swing.GroupLayout.PREFERRED_SIZE, 110, javax.swing.GroupLayout.PREFERRED_SIZE))))
                .addContainerGap(40, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(18, 18, 18)
                .addComponent(judulLabel)
                .addGap(16, 16, 16)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(namaLabel)
                    .addComponent(namaPelangganField, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(hpLabel)
                    .addComponent(hpPelangganField, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(barangLabel)
                    .addComponent(barangCombo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(hariLabel)
                    .addComponent(jumlahHariField, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(sudahBayarCheck)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(ringkasanLabel)
                .addGap(18, 18, 18)
                .addComponent(simpanButton)
                .addContainerGap(40, Short.MAX_VALUE))
        );
    }// </editor-fold>//GEN-END:initComponents

    private void simpanButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_simpanButtonActionPerformed
        if (reservasiService == null || userRepository == null) {
            JOptionPane.showMessageDialog(this, "Dependensi layanan belum diinisialisasi.", "Kesalahan", JOptionPane.ERROR_MESSAGE);
            return;
        }
        Barang selected = (Barang) barangCombo.getSelectedItem();
        if (selected == null) {
            JOptionPane.showMessageDialog(this, "Tidak ada unit Available yang dipilih.", "Validasi", JOptionPane.WARNING_MESSAGE);
            return;
        }
        int hari;
        try {
            hari = Integer.parseInt(jumlahHariField.getText().trim());
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Jumlah hari harus berupa angka bulat.", "Validasi", JOptionPane.WARNING_MESSAGE);
            return;
        }

        try {
            int reservasiId = reservasiService.buatReservasiWalkIn(
                    currentUser,
                    userRepository,
                    namaPelangganField.getText().trim(),
                    hpPelangganField.getText().trim(),
                    selected.getId(),
                    hari,
                    sudahBayarCheck.isSelected()
            );
            JOptionPane.showMessageDialog(this, "Reservasi walk-in #" + reservasiId + " berhasil disimpan.");
            namaPelangganField.setText("");
            hpPelangganField.setText("");
            jumlahHariField.setText("1");
            sudahBayarCheck.setSelected(false);
            if (onSuccessCallback != null) {
                onSuccessCallback.run();
            } else {
                muatPilihanBarang();
            }
        } catch (ValidasiException | TransaksiException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Gagal Menyimpan Reservasi", JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_simpanButtonActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JComboBox<Barang> barangCombo;
    private javax.swing.JLabel barangLabel;
    private javax.swing.JLabel hariLabel;
    private javax.swing.JLabel hpLabel;
    private javax.swing.JTextField hpPelangganField;
    private javax.swing.JLabel judulLabel;
    private javax.swing.JTextField jumlahHariField;
    private javax.swing.JLabel namaLabel;
    private javax.swing.JTextField namaPelangganField;
    private javax.swing.JLabel ringkasanLabel;
    private javax.swing.JButton simpanButton;
    private javax.swing.JCheckBox sudahBayarCheck;
    // End of variables declaration//GEN-END:variables
}
