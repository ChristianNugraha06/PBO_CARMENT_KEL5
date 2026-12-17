package id.carment.app.ui;

import id.carment.app.model.Pengguna;
import id.carment.app.model.TransaksiException;
import id.carment.app.repository.UserRepository;
import id.carment.app.service.LayananBarangService;
import id.carment.app.service.LayananReservasiService;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;

public class LoginFrame extends JFrame {

    private final UserRepository userRepository;
    private final LayananBarangService barangService;
    private final LayananReservasiService reservasiService;

    private final JTextField emailField = new JTextField(22);
    private final JPasswordField passwordField = new JPasswordField(22);
    private final JButton loginButton = new JButton("Login");
    private final JLabel pesanLabel = new JLabel(" ");

    public LoginFrame(UserRepository userRepository,
                      LayananBarangService barangService,
                      LayananReservasiService reservasiService) {
        super("CARMENT Desktop - Login Staff");
        this.userRepository = userRepository;
        this.barangService = barangService;
        this.reservasiService = reservasiService;

        initComponents();
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        pack();
        setMinimumSize(getSize());
        setLocationRelativeTo(null);
    }

    private void initComponents() {
        JPanel root = new JPanel(new BorderLayout(12, 12));
        root.setBorder(BorderFactory.createEmptyBorder(18, 22, 18, 22));

        JLabel title = new JLabel("CARMENT - Portal Staff", JLabel.CENTER);
        title.setFont(title.getFont().deriveFont(Font.BOLD, 16f));
        root.add(title, BorderLayout.NORTH);

        JPanel form = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(6, 6, 6, 6);
        gbc.anchor = GridBagConstraints.WEST;
        gbc.fill = GridBagConstraints.HORIZONTAL;

        gbc.gridx = 0;
        gbc.gridy = 0;
        form.add(new JLabel("Email:"), gbc);

        gbc.gridx = 1;
        gbc.weightx = 1.0;
        form.add(emailField, gbc);

        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.weightx = 0;
        form.add(new JLabel("Password:"), gbc);

        gbc.gridx = 1;
        gbc.weightx = 1.0;
        form.add(passwordField, gbc);

        gbc.gridx = 1;
        gbc.gridy = 2;
        gbc.fill = GridBagConstraints.NONE;
        gbc.anchor = GridBagConstraints.EAST;
        form.add(loginButton, gbc);

        root.add(form, BorderLayout.CENTER);

        pesanLabel.setForeground(new Color(176, 32, 32));
        root.add(pesanLabel, BorderLayout.SOUTH);

        loginButton.addActionListener(e -> prosesLogin());
        passwordField.addActionListener(e -> prosesLogin());
        getRootPane().setDefaultButton(loginButton);

        setContentPane(root);
    }

    private void prosesLogin() {
        String email = emailField.getText().trim();
        String password = new String(passwordField.getPassword());

        if (email.isEmpty() || password.isEmpty()) {
            pesanLabel.setText("Email dan password tidak boleh kosong.");
            return;
        }

        loginButton.setEnabled(false);
        pesanLabel.setText("Memverifikasi akun...");

        try {
            Pengguna pengguna = userRepository.authenticate(email, password);
            if (pengguna == null) {
                pesanLabel.setText("Email atau password salah.");
                loginButton.setEnabled(true);
                return;
            }
            if (!pengguna.bisaKelolaOperasional()) {
                pesanLabel.setText("Akun ini bukan peran staff/owner.");
                loginButton.setEnabled(true);
                return;
            }

            MainStaffFrame mainFrame = new MainStaffFrame(pengguna, userRepository, barangService, reservasiService);
            mainFrame.setVisible(true);
            dispose();
        } catch (TransaksiException ex) {
            pesanLabel.setText(ex.getMessage());
            loginButton.setEnabled(true);
        }
    }
}
