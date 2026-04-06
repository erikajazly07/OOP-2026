package exam;

import java.util.ArrayList;

public class Order {
    private String orderId;
    // Using an ArrayList to store the products in this order
    private ArrayList<Product> products;

    public Order(String orderId) {
        this.orderId = orderId;
        this.products = new ArrayList<>(); // Making sure the list is ready to use
    }

    public String getOrderId() { return orderId; }

    // method to add a product object to list
    public void addProduct(Product p) {
        products.add(p);
    }

    // Loop through the list to calculate the total price
    public double getTotalCost() {
        double total = 0;
        for (Product p : products) {
            total += p.getPrice(); // adding up each item's price
        }
        return total;
    }

    // Prints out the whole order summary
    public void displayOrderDetails() {
        System.out.println("\nSummary for Order: " + orderId);
        System.out.println("----------------------------");
        for (Product p : products) {
            p.displayProductInfo(); // Calling the method from the Product class
        }
        System.out.printf("Total Cost: PHP %.2f%n", getTotalCost());
    }
}