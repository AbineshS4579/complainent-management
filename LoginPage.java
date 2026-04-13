import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class LoginPage extends JFrame {
    JTextField email;
    JPasswordField password;

    public LoginPage() {
        setTitle("Login");
        setSize(300, 200);
        setLayout(new GridLayout(3,2));

        add(new JLabel("Email"));
        email = new JTextField();
        add(email);

        add(new JLabel("Password"));
        password = new JPasswordField();
        add(password);

        JButton loginBtn = new JButton("Login");
        add(loginBtn);

        JButton registerBtn = new JButton("Register");
        add(registerBtn);

        loginBtn.addActionListener(e -> login());
        registerBtn.addActionListener(e -> new RegisterPage());

        setVisible(true);
    }

    void login() {
        try {
            Connection con = DBConnection.getConnection();
            String q = "SELECT * FROM users WHERE email=? AND password=?";
            PreparedStatement ps = con.prepareStatement(q);

            ps.setString(1, email.getText());
            ps.setString(2, new String(password.getPassword()));

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                new Dashboard(rs.getInt("id"));
                dispose();
            } else {
                JOptionPane.showMessageDialog(this, "Invalid Login");
            }
        } catch(Exception e) {
            e.printStackTrace();
        }
    }
}