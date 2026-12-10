import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseConnection {

    private static final String HOST = "gateway01.ap-southeast-1.prod.aws.tidbcloud.com";
    private static final String PORT = "4000";
    private static final String DATABASE = "velora_pos";

    private static final String USER = "4QeouhrxPDrgj4b.root";
    private static final String PASSWORD = System.getenv("DB_PASS");

    private static final String URL =
            "jdbc:mysql://" + HOST + ":" + PORT + "/" + DATABASE
            + "?sslMode=VERIFY_IDENTITY";

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
}