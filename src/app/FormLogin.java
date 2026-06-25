package app;

import controller.LoginController;
import helper.UIHelper;
import helper.ValidationHelper;
import model.User;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;

public class FormLogin extends JFrame {

    private JTextField txtUsername;
    private JPasswordField txtPassword;
    private JButton btnLogin;
    private JButton btnExit;
    private final LoginController loginController;

    public FormLogin() {
        loginController = new LoginController();
        initUI();
    }

    private void initUI() {
        setTitle("Login - Toko Berkah Jaya");
        setSize(400, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        // Main background
        JPanel mainPanel = new JPanel(new GridBagLayout());
        mainPanel.setBackground(UIHelper.BACKGROUND);

        // Login Card
        JPanel cardPanel = UIHelper.createRoundedPanel(20);
        cardPanel.setBackground(Color.WHITE);
        cardPanel.setPreferredSize(new Dimension(320, 400));
        cardPanel.setLayout(new BoxLayout(cardPanel, BoxLayout.Y_AXIS));
        cardPanel.setBorder(BorderFactory.createEmptyBorder(30, 30, 30, 30));

        // Logo / Title
        JLabel lblLogo = new JLabel("Toko Berkah Jaya");
        lblLogo.setFont(UIHelper.FONT_TITLE);
        lblLogo.setForeground(UIHelper.PRIMARY_DARK);
        lblLogo.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        JLabel lblSub = new JLabel("Sistem Penjualan Modern");
        lblSub.setFont(UIHelper.FONT_REGULAR);
        lblSub.setForeground(UIHelper.TEXT_SECONDARY);
        lblSub.setAlignmentX(Component.CENTER_ALIGNMENT);

        // Form Fields
        JLabel lblUser = UIHelper.createLabel("Username");
        lblUser.setAlignmentX(Component.CENTER_ALIGNMENT);
        txtUsername = UIHelper.createModernTextField();
        txtUsername.setAlignmentX(Component.CENTER_ALIGNMENT);
        txtUsername.setMaximumSize(new Dimension(260, 40));

        JLabel lblPass = UIHelper.createLabel("Password");
        lblPass.setAlignmentX(Component.CENTER_ALIGNMENT);
        txtPassword = UIHelper.createModernPasswordField();
        txtPassword.setAlignmentX(Component.CENTER_ALIGNMENT);
        txtPassword.setMaximumSize(new Dimension(260, 40));

        // Buttons
        btnLogin = UIHelper.createModernButton("LOGIN", UIHelper.PRIMARY, Color.WHITE);
        btnLogin.setAlignmentX(Component.CENTER_ALIGNMENT);
        btnLogin.setMaximumSize(new Dimension(260, 45));

        btnExit = UIHelper.createModernButton("KELUAR", UIHelper.DANGER, Color.WHITE);
        btnExit.setAlignmentX(Component.CENTER_ALIGNMENT);
        btnExit.setMaximumSize(new Dimension(260, 45));

        // Assemble Card
        cardPanel.add(lblLogo);
        cardPanel.add(Box.createVerticalStrut(5));
        cardPanel.add(lblSub);
        cardPanel.add(Box.createVerticalStrut(30));
        cardPanel.add(lblUser);
        cardPanel.add(Box.createVerticalStrut(5));
        cardPanel.add(txtUsername);
        cardPanel.add(Box.createVerticalStrut(15));
        cardPanel.add(lblPass);
        cardPanel.add(Box.createVerticalStrut(5));
        cardPanel.add(txtPassword);
        cardPanel.add(Box.createVerticalStrut(30));
        cardPanel.add(btnLogin);
        cardPanel.add(Box.createVerticalStrut(10));
        cardPanel.add(btnExit);

        mainPanel.add(cardPanel);
        add(mainPanel);

        // Actions
        btnLogin.addActionListener(this::handleLogin);
        btnExit.addActionListener(e -> System.exit(0));

        // Enter key support
        txtPassword.addActionListener(this::handleLogin);
        txtUsername.addActionListener(e -> txtPassword.requestFocus());
    }

    private void handleLogin(ActionEvent e) {
        String username = txtUsername.getText();
        String password = new String(txtPassword.getPassword());

        if (!ValidationHelper.isNotEmpty(username, "Username")) return;
        if (!ValidationHelper.isNotEmpty(password, "Password")) return;

        User user = loginController.login(username, password);

        if (user != null) {
            ValidationHelper.showSuccess("Selamat datang, " + user.getNamaLengkap());
            new MenuUtama(user).setVisible(true);
            this.dispose();
        } else {
            ValidationHelper.showError("Username atau Password salah!");
        }
    }

    public static void main(String[] args) {
        UIHelper.setUILookAndFeel();
        SwingUtilities.invokeLater(() -> {
            new FormLogin().setVisible(true);
        });
    }
}
