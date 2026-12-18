package id.carment.app.ui;

import id.carment.app.model.Barang;
import id.carment.app.model.Pengguna;
import id.carment.app.model.TransaksiException;
import id.carment.app.model.ValidasiException;
import id.carment.app.repository.UserRepository;
import id.carment.app.service.LayananBarangService;
import id.carment.app.service.LayananReservasiService;
import java.awt.BorderLayout;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.util.List;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;

public class ReservasiWalkInPanel extends JPanel {

    private final Pengguna currentUser;
    private final UserRepository userRepository;
    private final LayananBarangService barangService;
    private final LayananReservasiService reservasiService;
    private final Runnable onSuccessCallback;

    private final JTextField namaPelangganField = new JTextField(24);
    private final JTextField hpPelangganField = new JTextField(24);
    private final JComboBox<Barang> barangCombo = new JComboBox<>();
    private final JTextField jumlahHariField = new JTextField("1", 24);
    private final JCheckBox sudahBayarCheck = new JCheckBox("Sudah bayar");
    private final JButton simpanButton = new JButton("Simpan");
    private final JLabel ringkasanLabel = new JLabel("Ringkasan biaya: -");

    public ReservasiWalkInPanel(Pengguna currentUser,
                                  UserRepository userRepository,
                                  LayananBarangService barangService,
                                  LayananReservasiService reservasiService,
                                  Runnable onSuccessCallback) {
        super(new BorderLayout(10, 10));
        this.currentUser = currentUser;
        this.userRepository = userRepository;
        this.barangService = barangService;
        this.reservasiService = reservasiService;
        this.onSuccessCallback = onSuccessCallback;

        setBorder(BorderFactory.createEmptyBorder(14, 16, 14, 16));
        initComponents();
    }

    private void initComponents() {
        JPanel form = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(6, 6, 6, 6);
        gbc.anchor = GridBagConstraints.WEST;
        gbc.fill = GridBagConstraints.HORIZONTAL;

        int row = 0;
        addField(form, gbc, row++, "Nama pelanggan:", namaPelangganField);
        addField(form, gbc, row++, "No. HP pelanggan:", hpPelangganField);
        addField(form, gbc, row++, "Barang:", barangCombo);
        addField(form, gbc, row++, "Jumlah hari:", jumlahHariField);

        gbc.gridx = 1;
        gbc.gridy = row++;
        form.add(sudahBayarCheck, gbc);

        ringkasanLabel.setFont(ringkasanLabel.getFont().deriveFont(Font.BOLD));
        gbc.gridx = 1;
        gbc.gridy = row++;
        form.add(ringkasanLabel, gbc);

        gbc.gridx = 1;
        gbc.gridy = row++;
        gbc.fill = GridBagConstraints.NONE;
        form.add(simpanButton, gbc);

        add(form, BorderLayout.NORTH);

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
        simpanButton.addActionListener(e -> simpanWalkIn());
    }

    private void addField(JPanel panel, GridBagConstraints gbc, int row, String label, java.awt.Component comp) {
        gbc.gridx = 0;
        gbc.gridy = row;
        gbc.weightx = 0;
        panel.add(new JLabel(label), gbc);

        gbc.gridx = 1;
        gbc.weightx = 1.0;
        panel.add(comp, gbc);
    }

    public void muatPilihanBarang() {
        barangCombo.removeAllItems();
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

    private void simpanWalkIn() {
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
    }
}
