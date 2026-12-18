package id.carment.app.ui;

import id.carment.app.model.Pengguna;
import id.carment.app.model.Reservasi;
import id.carment.app.model.TransaksiException;
import id.carment.app.model.ValidasiException;
import id.carment.app.service.LayananReservasiService;
import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.Frame;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import javax.swing.BorderFactory;
import javax.swing.ButtonGroup;
import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JRadioButton;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;

public class PengembalianDialog extends JDialog {

    private final Pengguna currentUser;
    private final LayananReservasiService reservasiService;
    private final Reservasi reservasi;

    private final JRadioButton baikRadio = new JRadioButton("Baik", true);
    private final JRadioButton kurangBaikRadio = new JRadioButton("Kurang Baik");
    private final JRadioButton rusakRadio = new JRadioButton("Rusak");
    private final JTextArea catatanArea = new JTextArea(4, 26);
    private final JButton simpanButton = new JButton("Simpan");
    private final JButton batalButton = new JButton("Batal");

    private boolean saved = false;

    public PengembalianDialog(Frame owner,
                              Pengguna currentUser,
                              LayananReservasiService reservasiService,
                              Reservasi reservasi) {
        super(owner, "Pengembalian & Inspeksi - " + reservasi.getNamaBarang(), true);
        this.currentUser = currentUser;
        this.reservasiService = reservasiService;
        this.reservasi = reservasi;

        ButtonGroup kondisiGroup = new ButtonGroup();
        kondisiGroup.add(baikRadio);
        kondisiGroup.add(kurangBaikRadio);
        kondisiGroup.add(rusakRadio);

        initComponents();
        pack();
        setMinimumSize(getSize());
        setLocationRelativeTo(owner);
    }

    private void initComponents() {
        JPanel root = new JPanel(new BorderLayout(10, 10));
        root.setBorder(BorderFactory.createEmptyBorder(14, 16, 14, 16));

        JLabel infoLabel = new JLabel(
                "Reservasi #" + reservasi.getId() + " | Pelanggan: " + reservasi.getNamaPelanggan()
                        + " | Unit: " + reservasi.getNamaBarang()
        );
        root.add(infoLabel, BorderLayout.NORTH);

        JPanel form = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(6, 6, 6, 6);
        gbc.anchor = GridBagConstraints.WEST;
        gbc.fill = GridBagConstraints.HORIZONTAL;

        JPanel kondisiPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 0));
        kondisiPanel.add(baikRadio);
        kondisiPanel.add(kurangBaikRadio);
        kondisiPanel.add(rusakRadio);

        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.weightx = 0;
        form.add(new JLabel("Kondisi unit:"), gbc);

        gbc.gridx = 1;
        gbc.weightx = 1.0;
        form.add(kondisiPanel, gbc);

        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.weightx = 0;
        form.add(new JLabel("Catatan inspeksi:"), gbc);

        gbc.gridx = 1;
        gbc.weightx = 1.0;
        form.add(new JScrollPane(catatanArea), gbc);

        root.add(form, BorderLayout.CENTER);

        JPanel actions = new JPanel(new FlowLayout(FlowLayout.RIGHT, 8, 0));
        actions.add(batalButton);
        actions.add(simpanButton);
        root.add(actions, BorderLayout.SOUTH);

        simpanButton.addActionListener(e -> simpanPengembalian());
        batalButton.addActionListener(e -> dispose());
        getRootPane().setDefaultButton(simpanButton);

        setContentPane(root);
    }

    private void simpanPengembalian() {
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
    }

    public boolean isSaved() {
        return saved;
    }
}
