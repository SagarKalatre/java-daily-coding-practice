// package Product_Sales_And_Category_Performance_Analyzer;

public class Product {
    int id;
    String name;
    String category;
    int price;
    int quantitySold;

    Product(int id, String name, String category, int price, int quantitySold) {
        this.id = id;
        this.name = name;
        this.category = category;
        this.price = price;
        this.quantitySold = quantitySold;
    }

    @Override
    public String toString() {
        return id + " | " + name + " | " + category
                + " | ₹" + price + " | Sold: " + quantitySold;
    }
}
