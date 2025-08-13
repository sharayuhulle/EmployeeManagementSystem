import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConnectionDB {
    private static final String URL = "jdbc:mysql://127.0.0.1:3306/employeedb"; // change to your DB name
    private static final String USER = "root";  // change if needed
    private static final String PASSWORD = "Sharayu@123";  // change if your MySQL has a password

    public static Connection getConnection() {
        Connection conn = null;
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            conn = DriverManager.getConnection(URL, USER, PASSWORD);
            System.out.println("connection successful");
        } catch (ClassNotFoundException e) {
            System.out.println("JDBC Driver not found.");
           e.printStackTrace();
        } catch (SQLException e) {
            System.out.println("Database connection error.");
            e.printStackTrace();
        }
        return conn;
    }
}
