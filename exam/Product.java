package exam;

/**
 * Represents an individual item in the store
 * Demonstrates Encapsulation
 */
public class Product {
    // These are private to keep the data safe (encapsulation)
    private String productId;
    private String name;
    private double price;

    // Constructor to initialize product details
    public Product(String productId, String name, double price) {
        this.productId = productId;
        this.name = name;
        this.price = price;
    }

    // Accessor methods 
    public String getProductId() { return productId; }
    public String getName() { return name; }
    public double getPrice() { return price; }

    // Method to print the product info in one line
    public void displayProductInfo() {
        // Using printf to make the price show 2 decimal places
        System.out.printf("ID: %s | Item: %-10s | Price: PHP %.2f%n", productId, name, price);
    }
}