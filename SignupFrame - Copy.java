package hotel.ui;

import hotel.dao.UserDAO;
import javax.swing.*;
import java.awt.*;

public class SignupFrame extends JFrame {
    private JTextField txtUser;
    private JPasswordField txtPass;
    private JComboBox<String> cmbRole;

    public SignupFrame() {
        setTitle("Signup - Create User");
        setSize(360,220);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel(); panel.setLayout(null);

        JLabel lblUser = new JLabel("Username:"); lblUser.setBounds(20,20,80,25); panel.add(lblUser);
        txtUser = new JTextField(); txtUser.setBounds(110,20,200,25); panel.add(txtUser);

        JLabel lblPass = new JLabel("Password:"); lblPass.setBounds(20,60,80,25); panel.add(lblPass);
        txtPass = new JPasswordField(); txtPass.setBounds(110,60,200,25); panel.add(txtPass);

        JLabel lblRole = new JLabel("Role:"); lblRole.setBounds(20,100,80,25); panel.add(lblRole);
        cmbRole = new JComboBox<>(new String[]{"admin","staff"}); cmbRole.setBounds(110,100,200,25); panel.add(cmbRole);

        JButton btnCreate = new JButton("Create"); btnCreate.setBounds(120,140,110,30); panel.add(btnCreate);
        btnCreate.addActionListener(e -> createUser());

        add(panel);
    }

    private void createUser() {
        String u = txtUser.getText().trim();
        String p = new String(txtPass.getPassword());
        String r = (String) cmbRole.getSelectedItem();
        if (u.isEmpty() || p.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Provide username and password.", "Validation", JOptionPane.WARNING_MESSAGE);
            return;
        }
        UserDAO dao = new UserDAO();
        boolean ok = dao.createUser(u, p, r);
        if (ok) JOptionPane.showMessageDialog(this, "User created. You can now login.");
        else JOptionPane.showMessageDialog(this, "Failed to create user (maybe username exists).", "Error", JOptionPane.ERROR_MESSAGE);
    }
}
