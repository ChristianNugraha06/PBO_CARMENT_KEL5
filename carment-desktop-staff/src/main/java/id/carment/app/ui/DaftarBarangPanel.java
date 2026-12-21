package id.carment.app.ui;

import id.carment.app.model.Barang;
import id.carment.app.model.Pengguna;
import id.carment.app.model.TransaksiException;
import id.carment.app.service.LayananBarangService;
import java.awt.Frame;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JOptionPane;
import javax.swing.ListSelectionModel;
import javax.swing.table.DefaultTableModel;

public class DaftarBarangPanel extends javax.swing.JPanel {

    private Frame ownerFrame;
    private Pengguna currentUser;
    private LayananBarangService barangService;
    private List<Barang> currentItems = new ArrayList<>();

    public DaftarBarangPanel() {
        initComponents();
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        table.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                editButton.setEnabled(table.getSelectedRow() >= 0);
            }
        });
    }

    public DaftarBarangPanel(Frame ownerFrame, Pengguna currentUser, LayananBarangService barangService) {
        this();
        this.ownerFrame = ownerFrame;
        this.currentUser = currentUser;
        this.barangService = barangService;
    }

    private void bukaForm(Barang target) {
        if (barangService == null) {
            return;
        }
        try {
            List<String> kategoriList = barangService.ambilKategori();
            FormBarangDialog dialog = new FormBarangDialog(ownerFrame, currentUser, barangService, kategoriList, target);
            dialog.setVisible(true);
            if (dialog.isSaved()) {
                muatTabelSaja();
            }
        } catch (TransaksiException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Kesalahan", JOptionPane.ERROR_MESSAGE);
        }
    }

    public void muatData() {
        if (barangService == null) {
            return;
        }
        String selected = (String) kategoriCombo.getSelectedItem();
        kategoriCombo.removeAllItems();
        kategoriCombo.addItem("Semua kategori");
        try {
            for (String kat : barangService.ambilKategori()) {
                kategoriCombo.addItem(kat);
            }
        } catch (TransaksiException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Kesalahan", JOptionPane.ERROR_MESSAGE);
        }
        if (selected != null) {
            kategoriCombo.setSelectedItem(selected);
        }
        muatTabelSaja();
    }

    public void muatTabelSaja() {
        if (barangService == null) {
            return;
        }
        String filter = (String) kategoriCombo.getSelectedItem();
        try {
            currentItems = barangService.ambilDaftarBarang(filter);
            DefaultTableModel tableModel = (DefaultTableModel) table.getModel();
            tableModel.setRowCount(0);
            for (Barang b : currentItems) {
                tableModel.addRow(new Object[]{
                        b.getNama(),
                        b.getKategori(),
                        "Rp " + String.format("%,d", b.getHarga()).replace(',', '.'),
                        b.getStatus()
                });
            }
            editButton.setEnabled(table.getSelectedRow() >= 0);
        } catch (TransaksiException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Kesalahan", JOptionPane.ERROR_MESSAGE);
        }
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        filterLabel = new javax.swing.JLabel();
        kategoriCombo = new javax.swing.JComboBox<>();
        tambahButton = new javax.swing.JButton();
        editButton = new javax.swing.JButton();
        scrollPane = new javax.swing.JScrollPane();
        table = new javax.swing.JTable();

        filterLabel.setText("Filter Kategori:");

        kategoriCombo.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                kategoriComboActionPerformed(evt);
            }
        });

        tambahButton.setText("Tambah Barang");
        tambahButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                tambahButtonActionPerformed(evt);
            }
        });

        editButton.setText("Edit");
        editButton.setEnabled(false);
        editButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                editButtonActionPerformed(evt);
            }
        });

        table.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Nama", "Kategori", "Harga", "Status"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        scrollPane.setViewportView(table);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(12, 12, 12)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(scrollPane, javax.swing.GroupLayout.DEFAULT_SIZE, 720, Short.MAX_VALUE)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(filterLabel)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(kategoriCombo, javax.swing.GroupLayout.PREFERRED_SIZE, 180, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(tambahButton)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(editButton)
                        .addGap(0, 0, Short.MAX_VALUE)))
                .addGap(12, 12, 12))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(12, 12, 12)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(filterLabel)
                    .addComponent(kategoriCombo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(tambahButton)
                    .addComponent(editButton))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(scrollPane, javax.swing.GroupLayout.DEFAULT_SIZE, 380, Short.MAX_VALUE)
                .addGap(12, 12, 12))
        );
    }// </editor-fold>//GEN-END:initComponents

    private void kategoriComboActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_kategoriComboActionPerformed
        muatTabelSaja();
    }//GEN-LAST:event_kategoriComboActionPerformed

    private void tambahButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_tambahButtonActionPerformed
        bukaForm(null);
    }//GEN-LAST:event_tambahButtonActionPerformed

    private void editButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_editButtonActionPerformed
        int row = table.getSelectedRow();
        if (row >= 0 && row < currentItems.size()) {
            bukaForm(currentItems.get(row));
        }
    }//GEN-LAST:event_editButtonActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton editButton;
    private javax.swing.JLabel filterLabel;
    private javax.swing.JComboBox<String> kategoriCombo;
    private javax.swing.JScrollPane scrollPane;
    private javax.swing.JTable table;
    private javax.swing.JButton tambahButton;
    // End of variables declaration//GEN-END:variables
}
