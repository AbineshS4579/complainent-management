import java.sql.*;

public class DBConnection {
    public static Connection getConnection() {
        try {
            return DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/cms",
                "root",
                "abinesh@2006"
            );
        } catch (Exception e) {
            e.printStackTrace(); // VERY IMPORTANT
        }
        Connection con = DBConnection.getConnection();

        if (con == null) {
            System.out.println("Database connection failed!");
        }
        
        return null;
    }
}