public class Product {

    private int categoryID;
    private String productName;
    private String description;
    private double price;
    private String unit;
    private int stockQuantity;
    private String barcode;
    private String imagePath;
    private String status;

    public Product(int categoryID, String productName,
                   String description, double price,
                   String unit, int stockQuantity,
                   String barcode, String imagePath,
                   String status) {

        this.categoryID = categoryID;
        this.productName = productName;
        this.description = description;
        this.price = price;
        this.unit = unit;
        this.stockQuantity = stockQuantity;
        this.barcode = barcode;
        this.imagePath = imagePath;
        this.status = status;
    }

    public int getCategoryID() {
        return categoryID;
    }

    public String getProductName() {
        return productName;
    }

    public String getDescription() {
        return description;
    }

    public double getPrice() {
        return price;
    }

    public String getUnit() {
        return unit;
    }

    public int getStockQuantity() {
        return stockQuantity;
    }

    public String getBarcode() {
        return barcode;
    }

    public String getImagePath() {
        return imagePath;
    }

    public String getStatus() {
        return status;
    }
}