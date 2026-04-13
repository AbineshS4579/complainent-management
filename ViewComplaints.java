import java.sql.*;
import javax.swing.*;

public class ViewComplaints extends JFrame {
    public ViewComplaints(int userId) {
        setTitle("Complaints");
        setSize(400, 300);

        JTextArea area = new JTextArea();

        try {
            Connection con = DBConnection.getConnection();
            String q = "SELECT * FROM complaints WHERE user_id=?";
            PreparedStatement ps = con.prepareStatement(q);

            ps.setInt(1, userId);

            ResultSet rs = ps.executeQuery();

            while(rs.next()) {
                area.append(
                    rs.getInt("id") + " | " +
                    rs.getString("category") + " | " +
                    rs.getString("status") + "\n"
                );
            }

        } catch(Exception e) {
            e.printStackTrace();
        }

        add(new JScrollPane(area));
        setVisible(true);
    }
}