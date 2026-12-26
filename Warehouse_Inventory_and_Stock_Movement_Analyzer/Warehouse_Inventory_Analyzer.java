// package Warehouse_Inventory_and_Stock_Movement_Analyzer;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;

import javax.swing.plaf.basic.BasicComboBoxUI.ItemHandler;

public class Warehouse_Inventory_Analyzer {
    public static void main(String[] args) {
        ArrayList<Item> items = new ArrayList<>();

        items.add(new Item(101, "Laptop", "Electronics", 15, 55000.0, 5));
        items.add(new Item(102, "Smartphone", "Electronics", 8, 25000.0, 10));
        items.add(new Item(103, "Rice Bag", "Grocery", 50, 1200.0, 15));
        items.add(new Item(104, "Cooking Oil", "Grocery", 12, 180.0, 20));
        items.add(new Item(105, "T-Shirt", "Clothing", 30, 499.0, 10));
        items.add(new Item(106, "Jeans", "Clothing", 7, 1299.0, 10));
        items.add(new Item(107, "Office Chair", "Furniture", 6, 4500.0, 5));
        items.add(new Item(108, "Dining Table", "Furniture", 3, 12000.0, 4));
        items.add(new Item(109, "Headphones", "Electronics", 20, 1999.0, 8));
        items.add(new Item(110, "Sugar Bag", "Grocery", 5, 50.0, 10));
        
        
        // 1. Display all item details.
        System.out.println("\nDisplay all item details.");
        for (Item it : items) {
            System.out.println(it);
        }
        

        // 2. Store item name and stock in a HashMap.
        HashMap<String, Integer> nameStock = new HashMap<>();
        for (Item it : items) {
            nameStock.put(it.itemName, it.stock);
        }

        System.out.println("\nItem name and stock");
        for (Map.Entry<String, Integer> entry : nameStock.entrySet()) {
            System.out.println(entry.getKey() + " : " + entry.getValue());
        }

        
        // 3. Display items whose stock is below their reorder level.
        System.out.println("\nDisplay items whose stock is below their reorder level.");
        for (Item it : items) {
            if (it.stock < it.reorderLevel) {
                System.out.println(it);
            }
        }

        
        // 4. Calculate the total inventory value (stock × price) for each item.
        System.out.println("\nTotal inventory value for each item.");
        for (Item it : items) {
            // double totalInventory = 0;
            double totalInventory = it.stock * it.price;
            System.out.println("Item : " + it.itemName + ", total inventory value " + totalInventory);
        }
        

        // 5. Calculate the total value of all inventory.
        double totalValue = 0;
        for (Item it : items) {
            totalValue += it.price * it.stock;
        }
        System.out.println("\nTotal value of all inventory is " + totalValue);
        

        // 6. Find the item with the highest inventory value.
        double highestInventory = Double.MIN_VALUE;
        String highestInventoryName = "";

        for (Item it : items) {
            double inventory_value = it.stock * it.price;
            if (inventory_value > highestInventory) {
                highestInventory = inventory_value;
                highestInventoryName = it.itemName;
            }
        }
        System.out.println("\nItem with the highest inventory value: "
                + highestInventoryName + " = " + highestInventory);
        

        // 7. Count items in each category using a HashMap.
        HashMap<String, Integer> itemCategory = new HashMap<>();
        for (Item it : items) {
            itemCategory.put(
                it.category, 
                itemCategory.getOrDefault(it.category, 0) + 1
            );
        }

        System.out.println("\nItems in each category");
        for (Map.Entry<String, Integer> entry : itemCategory.entrySet()) {
            System.out.println(entry.getKey() + " : " + entry.getValue());
        }
        

        // 8. Calculate total stock available in each category.
        HashMap<String, Integer> stockAvailable = new HashMap<>();
        for (Item it : items) {
            stockAvailable.put(
                it.category, 
                stockAvailable.getOrDefault(it.category, 0) + it.stock
            );
        }

        System.out.println("\nTotal stock available in each category.");
        for (Map.Entry<String, Integer> entry : stockAvailable.entrySet()) {
            System.out.println(entry.getKey() + " : " + entry.getValue());
        }
        

        // 9. Find the category with the highest total inventory value.
        HashMap<String, Double> totalInverntory = new HashMap<>();
        for (Item it : items) {
            totalInverntory.put(
                it.category, 
                totalInverntory.getOrDefault(it.category, 0.0) + it.price * it.stock
            );
        }
        
        System.out.println("\nCategory with the highest total inventory value.");
        double highestTotalInvertory = Double.MIN_VALUE;
        String highestTotalInvertoryName = "";
        for (Map.Entry<String, Double> entry : totalInverntory.entrySet()) {
            if (entry.getValue() > highestTotalInvertory) {
                highestTotalInvertory = entry.getValue();
                highestTotalInvertoryName = entry.getKey();
            }
        }
        System.out.println(highestTotalInvertoryName + " : " + highestTotalInvertory);
        

        // 10. Store all unique category names using a HashSet.
        HashSet<String> uniqueCategory = new HashSet<>();
        for (Item it : items) {
            uniqueCategory.add(it.category);
        }
        System.out.println("\nUnique category names : " + uniqueCategory);
        System.out.println("Unique Uategory Count : " + uniqueCategory.size());

        
        // 11. Sort items by stock in descending order and display the top 3.
        items.sort(new Comparator<Item>() {
            @Override
            public int compare(Item i1, Item i2) {
                return Integer.compare(i2.stock, i1.stock);
            }
        });

        System.out.println("\nSort items by stock in descending order and display the top 3.");
        int count = 0;
        for (Item it : items) {
            if (count < 3) {
                System.out.println(it);
                count++;
            }
        }

        
        // 12. Find the most expensive item.
        double mostExpensiveItem = Double.MIN_VALUE;
        String mostExpensiveItemName = "";
        for (Item it : items) {
            if (it.price > mostExpensiveItem) {
                mostExpensiveItem = it.price;
                mostExpensiveItemName = it.itemName;
            }
        }
        System.out.println("\nMost Expensive Item: "
                + mostExpensiveItemName + " = " + mostExpensiveItem);
        

        // 13. Find the category with the highest average item price.
        HashMap<String, Double> categoryTotalPrice = new HashMap<>();
        HashMap<String, Integer> categoryCount = new HashMap<>();
        for (Item it : items) {
            categoryTotalPrice.put(
                it.category, 
                categoryTotalPrice.getOrDefault(it.category, 0.0) + it.price
            );

            categoryCount.put(
                it.category, 
                categoryCount.getOrDefault(it.category, 0) + 1
            );
        }

        System.out.println("\nCategory with the highest average item price.");
        double highAvgItemPrice = Double.MIN_VALUE;
        String highAvgItemPriceName = "";
        for (Map.Entry<String, Double> entry : categoryTotalPrice.entrySet()) {
            double highAvgPrice = entry.getValue() / categoryCount.get(entry.getKey());

            if (highAvgPrice > highAvgItemPrice) {
                highAvgItemPrice = highAvgPrice;
                highAvgItemPriceName = entry.getKey();
            }
        }
        System.out.println(highAvgItemPriceName + " : " + highAvgItemPrice);
        

        // 14. Find all items having zero stock.
        System.out.println("\nItems having zero stock.");
        for (Item it : items) {
            if (it.stock == 0) {
                System.out.println(it);
            } 
        }

        
        // 15. Find the top 3 items by inventory value.
        items.sort(new Comparator<Item>() {
            @Override
            public int compare(Item i1, Item i2) {
                return Double.compare(i2.price * i2.stock, i1.price * i1.stock);
            }
        });

        System.out.println("\nTop 3 items by inventory value.");
        int counts = 0;
        for (Item it : items) {
            if (counts < 3) {
                System.out.println(it); 
                counts++;
            }
        }




    }
}
