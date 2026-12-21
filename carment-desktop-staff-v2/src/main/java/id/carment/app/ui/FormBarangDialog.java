package id.carment.app.ui;

import id.carment.app.model.Barang;
import id.carment.app.model.Pengguna;
import id.carment.app.model.TransaksiException;
import id.carment.app.model.ValidasiException;
import id.carment.app.service.LayananBarangService;
import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.Frame;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.util.List;
import javax.swing.BorderFactory;
import javax.swing.ButtonGroup;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JRadioButton;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;

public class FormBarangDialog extends JDialog {

    private final Pengguna currentUser;
    private final LayananBarangService barangService;
    private final Barang existingItem;

    private final JTextField namaField = new JTextField(24);
    private final JComboBox<String> kategoriCombo = new JComboBox<>();
    private final JTextField hargaField = new JTextField(24);
    private final JTextField depositField = new JTextField(24);
    private final JTextArea spesifikasiArea = new JTextArea(3, 24);
    private final JTextField kondisiField = new JTextField(24);
    private final JRadioButton availableRadio = new JRadioButton("Available", true);
    private final JRadioButton maintenanceRadio = new JRadioButton("Maintenance");
    private final JButton simpanButton = new JButton("Simpan");
    private final JButton batalButton = new JButton("Batal");

    private boolean saved = false;

    public FormBarangDialog(Frame owner,
                            Pengguna currentUser,
                            LayananBarangService barangService,
                            List<String> categories,
                            Barang existingItem) {
        super(owner, existingItem == null ? "Tambah Barang" : "Edit Barang", true);
        this.currentUser = currentUser;
        this.barangService = barangService;
        this.existingItem = existingItem;

        for (String c : categories) {
            kategoriCombo.addItem(c);
        }

        ButtonGroup statusGroup = new ButtonGroup();
        statusGroup.add(availableRadio);
        statusGroup.add(maintenanceRadio);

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
        } else {
            kondisiField.setText("Baik");
        }

        initComponents();
        pack();
        setMinimumSize(getSize());
        setLocationRelativeTo(owner);
    }

    private void initComponents() {
        JPanel root = new JPanel(new BorderLayout(10, 10));
        root.setBorder(BorderFactory.createEmptyBorder(14, 16, 14, 16));

        JPanel form = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.anchor = GridBagConstraints.WEST;
        gbc.fill = GridBagConstraints.HORIZONTAL;

        int row = 0;
        addRow(form, gbc, row++, "Nama:", namaField);
        addRow(form, gbc, row++, "Kategori:", kategoriCombo);
        addRow(form, gbc, row++, "Harga / hari:", hargaField);
        addRow(form, gbc, row++, "Deposit:", depositField);

        gbc.gridx = 0;
        gbc.gridy = row;
        gbc.weightx = 0;
        form.add(new JLabel("Spesifikasi:"), gbc);
        gbc.gridx = 1;
        gbc.weightx = 1.0;
        form.add(new JScrollPane(spesifikasiArea), gbc);
        row++;

        addRow(form, gbc, row++, "Kondisi:", kondisiField);

        JPanel statusPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 0));
        statusPanel.add(availableRadio);
        statusPanel.add(maintenanceRadio);
        addRow(form, gbc, row++, "Status:", statusPanel);

        root.add(form, BorderLayout.CENTER);

        JPanel actions = new JPanel(new FlowLayout(FlowLayout.RIGHT, 8, 0));
        actions.add(batalButton);
        actions.add(simpanButton);
        root.add(actions, BorderLayout.SOUTH);

        simpanButton.addActionListener(e -> simpan());
        batalButton.addActionListener(e -> dispose());
        getRootPane().setDefaultButton(simpanButton);

        setContentPane(root);
    }

    private void addRow(JPanel panel, GridBagConstraints gbc, int row, String label, java.awt.Component comp) {
        gbc.gridx = 0;
        gbc.gridy = row;
        gbc.weightx = 0;
        panel.add(new JLabel(label), gbc);

        gbc.gridx = 1;
        gbc.weightx = 1.0;
        panel.add(comp, gbc);
    }

    private void simpan() {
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
    }

    public boolean isSaved() {
        return saved;
    }
}
