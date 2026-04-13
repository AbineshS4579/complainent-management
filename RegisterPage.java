import java.awt.*;
import java.sql.*;
import javax.swing.*;

public class RegisterPage extends JFrame {
    JTextField name, email, password;

    public RegisterPage() {
        setTitle("Register");
        setSize(300, 200);
        setLayout(new GridLayout(4,2));

        add(new JLabel("Name"));
        name = new JTextField();
        add(name);

        add(new JLabel("Email"));
        email = new JTextField();
        add(email);

        add(new JLabel("Password"));
        password = new JTextField();
        add(password);

        JButton btn = new JButton("Register");
        add(btn);

        btn.addActionListener(e -> register());

        setVisible(true);
    }

    void register() {
        try {
            Connection con = DBConnection.getConnection();
            String q = "INSERT INTO users(name,email,password) VALUES(?,?,?)";

            PreparedStatement ps = con.prepareStatement(q);
            ps.setString(1, name.getText());
            ps.setString(2, email.getText());
            ps.setString(3, password.getText());

            ps.executeUpdate();

            JOptionPane.showMessageDialog(this, "Registered!");
            dispose();

        } catch(Exception e) {
            e.printStackTrace();
        }
    }
}