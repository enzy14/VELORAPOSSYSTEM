import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class TestProduct {

    public static void main(String[] args) {

        String sql = "SELECT * FROM Product";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            System.out.println("CONNECTED TO TI DB CLOUD!");
            System.out.println("PRODUCT LIST:");

            while (rs.next()) {
                System.out.println("--------------------");
                System.out.println("Product Name: " + rs.getString("Product_Name"));
                System.out.println("Price: " + rs.getBigDecimal("Price"));
                System.out.println("Stock: " + rs.getInt("Stock_Quantity"));
            }

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}