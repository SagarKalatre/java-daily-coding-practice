// package Warehouse_Inventory_and_Stock_Movement_Analyzer;

public class Item {
    int id;
    String itemName;
    String category;
    int stock;
    double price;
    int reorderLevel;

    public Item(int id, String itemName, String category, int stock, double price, int reorderLevel) {
        this.id = id;
        this.itemName = itemName;
        this.category = category;
        this.stock = stock;
        this.price = price;
        this.reorderLevel = reorderLevel;
    }

    @Override
    public String toString() {
        return "Item [id=" + id + ", itemName=" + itemName + ", category=" + category + ", stock=" + stock + ", price="
                + price + ", reorderLevel=" + reorderLevel + "]";
    }
}