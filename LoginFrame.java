package hotel.ui;

import hotel.dao.UserDAO;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;

/** LoginFrame: username/password/role login and link to signup */
public class LoginFrame extends JFrame {
    private JTextField txtUser;
    private JPasswordField txtPass;
    private JComboBox<String> cmbRole;

    public LoginFrame() {
        setTitle("Hotel Management - Login");
        setSize(360,220);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel();
        panel.setLayout(null);

        JLabel lblUser = new JLabel("Username:"); lblUser.setBounds(20,20,80,25); panel.add(lblUser);
        txtUser = new JTextField(); txtUser.setBounds(110,20,200,25); panel.add(txtUser);

        JLabel lblPass = new JLabel("Password:"); lblPass.setBounds(20,60,80,25); panel.add(lblPass);
        txtPass = new JPasswordField(); txtPass.setBounds(110,60,200,25); panel.add(txtPass);

        JLabel lblRole = new JLabel("Role:"); lblRole.setBounds(20,100,80,25); panel.add(lblRole);
        cmbRole = new JComboBox<>(new String[]{"admin","staff"}); cmbRole.setBounds(110,100,200,25); panel.add(cmbRole);

        JButton btnLogin = new JButton("Login"); btnLogin.setBounds(40,140,110,30); panel.add(btnLogin);
        JButton btnSignup = new JButton("Signup"); btnSignup.setBounds(200,140,110,30); panel.add(btnSignup);

        btnLogin.addActionListener((ActionEvent e) -> doLogin());
        btnSignup.addActionListener((ActionEvent e) -> {
            new SignupFrame().setVisible(true);
        });

        add(panel);
        setVisible(true);
    }

    private void doLogin() {
        String user = txtUser.getText().trim();
        String pass = new String(txtPass.getPassword());
        String roleSel = (String) cmbRole.getSelectedItem();

        if (user.isEmpty() || pass.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Provide username and password.", "Validation", JOptionPane.WARNING_MESSAGE);
            return;
        }

        UserDAO dao = new UserDAO();
        String role = dao.validateLogin(user, pass);
        if (role != null && role.equals(roleSel)) {
            JOptionPane.showMessageDialog(this, "Login successful as " + role);
            // open main frame
            new MainFrame(role).setVisible(true);
            this.dispose();
        } else {
            JOptionPane.showMessageDialog(this, "Invalid credentials or role mismatch.", "Login Failed", JOptionPane.ERROR_MESSAGE);
        }
    }
}
