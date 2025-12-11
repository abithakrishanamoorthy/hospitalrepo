import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {

    // Use your existing database (hospital_db) — do not change if you used defaults
    private static final String URL = "jdbc:mysql://localhost:3306/hospital_db?useSSL=false&serverTimezone=UTC";
    private static final String USER = "root";   // XAMPP default
    private static final String PASS = "";       // XAMPP default (empty)

    public static Connection getConnection() throws SQLException {
        try {
            // load driver (safe to call)
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            System.err.println("MySQL JDBC driver not found. Add the connector JAR to the project's build path.");
            e.printStackTrace();
        }
        return DriverManager.getConnection(URL, USER, PASS);
    }
}
