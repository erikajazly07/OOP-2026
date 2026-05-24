package practice.week3;

public class Shop {
    String name;
    Product[] productList;
    int productCount = 0;

    public Shop(){
        this.productList = new Product[10];
    }
    public Shop(String name, Product[] list){
        this.name = name;
        this.productList = (list != null) ? list : new Product[10];
    }

    public void addProduct(Product product){
        if(product == null) return;
        if(productList == null) productList = new Product[10];
        if(productCount >= productList.length){
            Product[] tmp = new Product[productList.length * 2];
            System.arraycopy(productList, 0, tmp, 0, productList.length);
            productList = tmp;
        }
        productList[productCount++] = product;
    }

    public void displayProducts(){
        for(int i = 0; i < productCount; i++){
            Product p = productList[i];
            if(p != null){
                System.out.println(p.toString()); 
            }
        }
    }
}