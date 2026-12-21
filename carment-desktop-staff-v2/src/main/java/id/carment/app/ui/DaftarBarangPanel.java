package id.carment.app.ui;

import id.carment.app.model.Barang;
import id.carment.app.model.Pengguna;
import id.carment.app.model.TransaksiException;
import id.carment.app.service.LayananBarangService;
import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.Frame;
import java.util.ArrayList;
import java.util.List;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.ListSelectionModel;
import javax.swing.table.DefaultTableModel;

public class DaftarBarangPanel extends JPanel {

    private final Frame ownerFrame;
    private final Pengguna currentUser;
    private final LayananBarangService barangService;

    private final JComboBox<String> kategoriCombo = new JComboBox<>();
    private final JButton tambahButton = new JButton("Tambah Barang");
    private final JButton editButton = new JButton("Edit");
    private final DefaultTableModel tableModel;
    private final JTable table;
    private List<Barang> currentItems = new ArrayList<>();

    public DaftarBarangPanel(Frame ownerFrame, Pengguna currentUser, LayananBarangService barangService) {
        super(new BorderLayout(8, 8));
        this.ownerFrame = ownerFrame;
        this.currentUser = currentUser;
        this.barangService = barangService;
        setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        String[] columns = {"Nama", "Kategori", "Harga", "Status"};
        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        table = new JTable(tableModel);
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

        JPanel topPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 4));
        topPanel.add(new JLabel("Filter Kategori:"));
        topPanel.add(kategoriCombo);
        topPanel.add(tambahButton);
        editButton.setEnabled(false);
        topPanel.add(editButton);

        add(topPanel, BorderLayout.NORTH);
        add(new JScrollPane(table), BorderLayout.CENTER);

        table.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                editButton.setEnabled(table.getSelectedRow() >= 0);
            }
        });

        kategoriCombo.addActionListener(e -> muatTabelSaja());
        tambahButton.addActionListener(e -> bukaForm(null));
        editButton.addActionListener(e -> {
            int row = table.getSelectedRow();
            if (row >= 0 && row < currentItems.size()) {
                bukaForm(currentItems.get(row));
            }
        });
    }

    private void bukaForm(Barang target) {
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
        String filter = (String) kategoriCombo.getSelectedItem();
        try {
            currentItems = barangService.ambilDaftarBarang(filter);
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
}
