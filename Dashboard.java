import javax.swing.*;

public class Dashboard extends JFrame {
    int userId;

    public Dashboard(int userId) {
        this.userId = userId;

        setTitle("Dashboard");
        setSize(300, 200);

        JButton add = new JButton("Add Complaint");
        JButton view = new JButton("View Complaints");

        add(add);
        add(view);

        add.addActionListener(e -> new ComplaintForm(userId));
        view.addActionListener(e -> new ViewComplaints(userId));

        setLayout(new java.awt.FlowLayout());
        setVisible(true);
    }
}