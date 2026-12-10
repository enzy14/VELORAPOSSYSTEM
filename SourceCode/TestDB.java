import java.sql.Connection;

public class TestDB {

    public static void main(String[] args) {

        try (Connection connection = DatabaseConnection.getConnection()) {

            if (connection.isValid(2)) {
                System.out.println("Connected to TiDB Cloud successfully!");
            } else {
                System.out.println("Database connection is not valid.");
            }

        } catch (Exception e) {

            System.out.println("Database connection failed!");
            System.err.println("Error: " + e.getMessage());

        }
    }
}