import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class ProductDAO {

    public List<Product> getAllProducts() {

        List<Product> products = new ArrayList<>();

        String sql = "SELECT Category_ID, Product_Name, Description, "
                   + "Price, Unit, Stock_Quantity, Barcode, "
                   + "Image_Path, Status FROM Product";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {

                Product product = new Product(
                    rs.getInt("Category_ID"),
                    rs.getString("Product_Name"),
                    rs.getString("Description"),
                    rs.getDouble("Price"),
                    rs.getString("Unit"),
                    rs.getInt("Stock_Quantity"),
                    rs.getString("Barcode"),
                    rs.getString("Image_Path"),
                    rs.getString("Status")
                );

                products.add(product);
            }

        } catch (Exception e) {
            System.out.println("Error loading products: " + e.getMessage());
        }

        return products;
    }
}