package hotel;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * DBConnection: provides a Connection to the MySQL database.
 * Edit URL/USER/PASS if your environment differs.
 */
public class DBConnection {
    private static final String URL = "jdbc:mysql://localhost:3306/hotel_db?allowPublicKeyRetrieval=true&useSSL=false&serverTimezone=UTC&createDatabaseIfNotExist=true&defaultAuthenticationPlugin=caching_sha2_password";
    private static final String USER = "hotel";
    private static final String PASS = "hotel";  // Using dedicated hotel user

    static {
        try {
            // Load MySQL JDBC driver
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
        }
    }

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASS);
    }
}
