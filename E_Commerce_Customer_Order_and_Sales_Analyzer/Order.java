// package E_Commerce_Customer_Order_and_Sales_Analyzer;

public class Order {
    int orderId;
    String customerName;
    String productName;
    String category;
    int price;
    int quantity;

    public Order(int orderId, String customerName, String productName, String category, int price, int quantity) {
        this.orderId = orderId;
        this.customerName = customerName;
        this.productName = productName;
        this.category = category;
        this.price = price;
        this.quantity = quantity;
    }

    @Override
    public String toString() {
        return "Order [orderId=" + orderId + ", customerName=" + customerName + ", productName=" + productName
                + ", category=" + category + ", price=" + price + ", quantity=" + quantity + "]";
    }
}
