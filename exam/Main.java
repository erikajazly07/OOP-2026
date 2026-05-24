package exam;

public class Main {
    public static void main(String[] args) {
        // Step 1: Create Product objects
        Product p1 = new Product("01", "Headphones", 2500.00);
        Product p2 = new Product("02", "Webcam", 1850.50);
        Product p3 = new Product("03", "Keyboard", 3200.00);
        Product p4 = new Product("04", "Mouse", 850.75);

        // Step 2: Create Order objects
        Order order1 = new Order("ORD-101");
        Order order2 = new Order("ORD-102");

        // Step 3: Add products to orders
        order1.addProduct(p1);
        order1.addProduct(p2);

        order2.addProduct(p3);
        order2.addProduct(p4);
        order2.addProduct(p2); 

        // Step 4: Demonstration
        System.out.println("--- Order Processing System ---");
        order1.displayOrderDetails();
        order2.displayOrderDetails();
    }
}