package id.carment.app.ui;

import id.carment.app.model.Pengguna;
import id.carment.app.model.Reservasi;
import id.carment.app.model.TransaksiException;
import id.carment.app.service.LayananReservasiService;
import java.awt.Frame;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JOptionPane;
import javax.swing.ListSelectionModel;
import javax.swing.table.DefaultTableModel;

public class DaftarReservasiPanel extends javax.swing.JPanel {

    private Frame ownerFrame;
    private Pengguna currentUser;
    private LayananReservasiService reservasiService;
    private Runnable onReturnedCallback;
    private List<Reservasi> currentRows = new ArrayList<>();

    public DaftarReservasiPanel() {
        initComponents();
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        table.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                perbaruiStatusTombol();
            }
        });
    }

    public DaftarReservasiPanel(Frame ownerFrame,
                                Pengguna currentUser,
                                LayananReservasiService reservasiService,
                                Runnable onReturnedCallback) {
        this();
        this.ownerFrame = ownerFrame;
        this.currentUser = currentUser;
        this.reservasiService = reservasiService;
        this.onReturnedCallback = onReturnedCallback;
    }

    private void perbaruiStatusTombol() {
        int row = table.getSelectedRow();
        if (row < 0 || row >= currentRows.size()) {
            pengembalianButton.setEnabled(false);
            return;
        }
        Reservasi r = currentRows.get(row);
        pengembalianButton.setEnabled(r.bisaDikembalikan());
    }

    public void muatData() {
        if (reservasiService == null) {
            return;
        }
        try {
            currentRows = reservasiService.ambilReservasiAktif();
            DefaultTableModel tableModel = (DefaultTableModel) table.getModel();
            tableModel.setRowCount(0);
            for (Reservasi r : currentRows) {
                tableModel.addRow(new Object[]{
                        r.getNamaPelanggan(),
                        r.getNamaBarang(),
                        r.getDurasiHari() + " hari",
                        r.getStatus()
                });
            }
            perbaruiStatusTombol();
        } catch (TransaksiException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Kesalahan", JOptionPane.ERROR_MESSAGE);
        }
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        pengembalianButton = new javax.swing.JButton();
        scrollPane = new javax.swing.JScrollPane();
        table = new javax.swing.JTable();

        pengembalianButton.setText("Pengembalian");
        pengembalianButton.setEnabled(false);
        pengembalianButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                pengembalianButtonActionPerformed(evt);
            }
        });

        table.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Pelanggan", "Barang", "Hari", "Status"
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
                        .addComponent(pengembalianButton)
                        .addGap(0, 0, Short.MAX_VALUE)))
                .addGap(12, 12, 12))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(12, 12, 12)
                .addComponent(pengembalianButton)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(scrollPane, javax.swing.GroupLayout.DEFAULT_SIZE, 380, Short.MAX_VALUE)
                .addGap(12, 12, 12))
        );
    }// </editor-fold>//GEN-END:initComponents

    private void pengembalianButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_pengembalianButtonActionPerformed
        int row = table.getSelectedRow();
        if (row < 0 || row >= currentRows.size()) {
            return;
        }
        Reservasi r = currentRows.get(row);
        PengembalianDialog dialog = new PengembalianDialog(ownerFrame, currentUser, reservasiService, r);
        dialog.setVisible(true);
        if (dialog.isSaved()) {
            if (onReturnedCallback != null) {
                onReturnedCallback.run();
            } else {
                muatData();
            }
        }
    }//GEN-LAST:event_pengembalianButtonActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton pengembalianButton;
    private javax.swing.JScrollPane scrollPane;
    private javax.swing.JTable table;
    // End of variables declaration//GEN-END:variables
}
