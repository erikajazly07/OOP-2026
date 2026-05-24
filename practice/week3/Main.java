package practice.week3;

public class Main {
    public static void main(String[] args) {
        Shop shop = new Shop();
        shop.name = "Benchiling Ice Cream Yummy";

        Product product1 = new Product("Vanilla Ice Cream", 3.99, 50);
        Product.totalProducts++;
        Product product2 = new Product("Chocolate Ice Cream", 4.49, 30);
        Product.totalProducts++;
        Product product3 = new Product("Strawberry Ice Cream", 4.29, 20);
        Product.totalProducts++;

        shop.productList = new Product[50];
        shop.productList[0] = product1;
        shop.productCount++;
        shop.productList[1] = product2;
        shop.productCount++;
        shop.productList[2] = product3;  
        shop.productCount++;
        shop.addProduct(new Product("Matcha Ice Cream", 4.59, 25));
    
        System.out.println("Welcome to " + shop.name );
        shop.displayProducts();

    }
}
