import java.sql.*;
import javax.swing.*;

public class ComplaintForm extends JFrame {
    JTextField category;
    JTextArea desc;
    int userId;

    public ComplaintForm(int userId) {
        this.userId = userId;

        setTitle("Add Complaint");
        setSize(300, 300);
        setLayout(new java.awt.FlowLayout());

        category = new JTextField(20);
        desc = new JTextArea(5,20);

        JButton submit = new JButton("Submit");

        add(new JLabel("Category"));
        add(category);
        add(new JLabel("Description"));
        add(desc);
        add(submit);

        submit.addActionListener(e -> addComplaint());

        setVisible(true);
    }

    void addComplaint() {
        try {
            Connection con = DBConnection.getConnection();
            String q = "INSERT INTO complaints(user_id,category,description) VALUES(?,?,?)";

            PreparedStatement ps = con.prepareStatement(q);
            ps.setInt(1, userId);
            ps.setString(2, category.getText());
            ps.setString(3, desc.getText());

            ps.executeUpdate();

            JOptionPane.showMessageDialog(this, "Submitted!");
            dispose();
        } catch(Exception e) {
            e.printStackTrace();
        }
    }
}