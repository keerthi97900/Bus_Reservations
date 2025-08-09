import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {
    public static Connection getConnection() throws SQLException {
        String url = "jdbc:mysql://localhost:3306/bus_booking";
        String username = "root"; // your MySQL username
        String password = "keerthi@97900"; // your MySQL password
        return DriverManager.getConnection(url, username, password);
    }
}
