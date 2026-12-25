package id.carment.app.ui;

import id.carment.app.model.Reservasi;
import id.carment.app.model.TransaksiException;
import id.carment.app.service.LayananReservasiService;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

public class DaftarRiwayatPanel extends javax.swing.JPanel {

    private LayananReservasiService reservasiService;
    private List<Reservasi> currentRows = new ArrayList<>();

    public DaftarRiwayatPanel() {
        initComponents();
    }

    public DaftarRiwayatPanel(LayananReservasiService reservasiService) {
        this();
        this.reservasiService = reservasiService;
    }

    public void muatData() {
        if (reservasiService == null) {
            return;
        }
        try {
            currentRows = reservasiService.ambilRiwayatReservasi();
            DefaultTableModel model = (DefaultTableModel) table.getModel();
            model.setRowCount(0);
            int total = 0;
            for (Reservasi r : currentRows) {
                int pendapatan = r.getSewa() + r.getDenda();
                model.addRow(new Object[]{
                    r.getNamaPelanggan(),
                    r.getNamaBarang(),
                    r.getTglMulai() + " s/d " + r.getTglSelesai(),
                    r.getStatus(),
                    String.format("%,d", pendapatan).replace(',', '.')
                });
                total += pendapatan;
            }
            totalLabel.setText("Total pemasukan riwayat: Rp "
                    + String.format("%,d", total).replace(',', '.'));
        } catch (TransaksiException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Kesalahan", JOptionPane.ERROR_MESSAGE);
        }
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {
        totalLabel = new javax.swing.JLabel();
        scrollPane = new javax.swing.JScrollPane();
        table = new javax.swing.JTable();

        totalLabel.setText("Total pemasukan riwayat: Rp 0");

        table.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {},
            new String [] {"Pelanggan", "Barang", "Tanggal", "Status", "Sewa + Denda"}
        ) {
            boolean[] canEdit = new boolean [] { false, false, false, false, false };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit[columnIndex];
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
                        .addComponent(totalLabel)
                        .addComponent(scrollPane, javax.swing.GroupLayout.DEFAULT_SIZE, 720, Short.MAX_VALUE))
                    .addGap(12, 12, 12))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(layout.createSequentialGroup()
                    .addGap(12, 12, 12)
                    .addComponent(totalLabel)
                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                    .addComponent(scrollPane, javax.swing.GroupLayout.DEFAULT_SIZE, 380, Short.MAX_VALUE)
                    .addGap(12, 12, 12))
        );
    }// </editor-fold>//GEN-END:initComponents

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel totalLabel;
    private javax.swing.JScrollPane scrollPane;
    private javax.swing.JTable table;
    // End of variables declaration//GEN-END:variables
}
