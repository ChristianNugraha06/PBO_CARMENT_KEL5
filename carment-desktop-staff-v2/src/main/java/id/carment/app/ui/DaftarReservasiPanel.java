package id.carment.app.ui;

import id.carment.app.model.Pengguna;
import id.carment.app.model.Reservasi;
import id.carment.app.model.TransaksiException;
import id.carment.app.service.LayananReservasiService;
import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.Frame;
import java.util.ArrayList;
import java.util.List;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.ListSelectionModel;
import javax.swing.table.DefaultTableModel;

public class DaftarReservasiPanel extends JPanel {

    private final Frame ownerFrame;
    private final Pengguna currentUser;
    private final LayananReservasiService reservasiService;
    private final Runnable onReturnedCallback;

    private final JButton pengembalianButton = new JButton("Pengembalian");
    private final DefaultTableModel tableModel;
    private final JTable table;
    private List<Reservasi> currentRows = new ArrayList<>();

    public DaftarReservasiPanel(Frame ownerFrame,
                                  Pengguna currentUser,
                                  LayananReservasiService reservasiService,
                                  Runnable onReturnedCallback) {
        super(new BorderLayout(8, 8));
        this.ownerFrame = ownerFrame;
        this.currentUser = currentUser;
        this.reservasiService = reservasiService;
        this.onReturnedCallback = onReturnedCallback;
        setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        String[] columns = {"Pelanggan", "Barang", "Hari", "Status"};
        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        table = new JTable(tableModel);
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

        JPanel topPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 4));
        pengembalianButton.setEnabled(false);
        topPanel.add(pengembalianButton);

        add(topPanel, BorderLayout.NORTH);
        add(new JScrollPane(table), BorderLayout.CENTER);

        table.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                perbaruiStatusTombol();
            }
        });

        pengembalianButton.addActionListener(e -> bukaPengembalian());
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

    private void bukaPengembalian() {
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
    }

    public void muatData() {
        try {
            currentRows = reservasiService.ambilReservasiAktif();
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
}
