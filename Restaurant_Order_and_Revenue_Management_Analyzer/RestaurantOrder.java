// package Restaurant_Order_and_Revenue_Management_Analyzer;

public class RestaurantOrder {

    int orderId;
    String customerName;
    String restaurantName;
    String city;
    String foodCategory;
    int quantity;
    double pricePerItem;

    public RestaurantOrder(int orderId, String customerName, String restaurantName, String city, String foodCategory,
            int quantity, double pricePerItem) {
        this.orderId = orderId;
        this.customerName = customerName;
        this.restaurantName = restaurantName;
        this.city = city;
        this.foodCategory = foodCategory;
        this.quantity = quantity;
        this.pricePerItem = pricePerItem;
    }

    @Override
    public String toString() {
        return "RestaurantOrder [orderId=" + orderId + ", customerName=" + customerName + ", restaurantName="
                + restaurantName + ", city=" + city + ", foodCategory=" + foodCategory + ", quantity=" + quantity
                + ", pricePerItem=" + pricePerItem + "]";
    }
}
