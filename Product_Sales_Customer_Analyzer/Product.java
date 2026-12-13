// package Product_Sales_Customer_Analyzer;

public class Product {
    int id;
    String name;
    String category;
    int price;
    int quantitySold;

    public Product(int id, String name, String category,
                   int price, int quantitySold) {
        this.id = id;
        this.name = name;
        this.category = category;
        this.price = price;
        this.quantitySold = quantitySold;
    }

    @Override
    public String toString() {
        return "Product [id=" + id + ", name=" + name + ", category=" + category + ", price=" + price
                + ", quantitySold=" + quantitySold + "]";
    }

    
}
