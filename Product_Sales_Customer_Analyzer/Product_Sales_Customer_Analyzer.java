// package Product_Sales_Customer_Analyzer;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;

public class Product_Sales_Customer_Analyzer {
    public static void main(String[] args) {

        // Part 1 

        ArrayList<Product> products = new ArrayList<>();

        products.add(new Product(101, "Laptop", "Electronics", 55000, 10));
        products.add(new Product(102, "Mouse", "Electronics", 800, 50));
        products.add(new Product(103, "Keyboard", "Electronics", 1500, 30));
        products.add(new Product(104, "Shirt", "Clothing", 1200, 40));
        products.add(new Product(105, "Jeans", "Clothing", 2500, 25));
        products.add(new Product(106, "Jacket", "Clothing", 4000, 15));
        products.add(new Product(107, "Rice", "Groceries", 900, 60));
        products.add(new Product(108, "Oil", "Groceries", 1600, 35));


        // Product Analysis
        // 1. Display all product details.
        System.out.println("\nDisplay all product details.");
        for (Product prod : products) {
            System.out.println(prod);
        }
        
        // 2. Store product names and prices in a HashMap.
        System.out.println("\nStore product names and prices in a HashMap.");
        HashMap<String, Integer> map = new HashMap<>();
        for (Product prod : products) {
            map.put(prod.name, prod.price);
        }

        for (Map.Entry<String, Integer> entry : map.entrySet()) {
            System.out.println(entry.getKey() + " : " + entry.getValue());
        }
        // for (var prod : map.entrySet()) {
        //     System.out.println(prod.getKey() + " : " + prod.getValue());
        // }
        
        // 3. Display products whose price is greater than ₹2,000.
        System.out.println("\nDisplay products whose price is greater than ₹2,000.");
        for (Product prod : products) {
            if (prod.price > 2000) {
                System.out.println(prod.name + " : " + prod.price);
            }
        }
        
        // 4. Calculate revenue of each product (price × quantitySold).
        System.out.println("\nRevenue of each product.");
        int totalSales = 0;
        for (Product prod : products) {
            int revenue = prod.price * prod.quantitySold;
            System.out.println(prod.name + " : " + revenue);
            totalSales += revenue;
        }

        // 5. Calculate total sales revenue.
        System.out.println("\nTotal sales revenue: " + totalSales);
    
        
        // 6. Find the product with the highest revenue.
        int highestRevenue = Integer.MIN_VALUE;
        String name = "";
        for (Product prod : products) {
            int revenue = prod.price * prod.quantitySold;
            if (revenue > highestRevenue) {
                highestRevenue = revenue;
                name = prod.name;
            }
        }
        System.out.println(name + ", with the highest revenue is " + highestRevenue);



        // Part 2

        HashMap<String, ArrayList<String>> customerPurchases = new HashMap<>();

        customerPurchases.put("Rahul", new ArrayList<>());
        customerPurchases.put("Amit", new ArrayList<>());
        customerPurchases.put("Priya", new ArrayList<>());
        customerPurchases.put("Sneha", new ArrayList<>());
        customerPurchases.put("Karan", new ArrayList<>());

        customerPurchases.get("Rahul").add("Laptop");
        customerPurchases.get("Rahul").add("Mouse");

        customerPurchases.get("Amit").add("Shirt");
        customerPurchases.get("Amit").add("Jeans");

        customerPurchases.get("Priya").add("Laptop");
        customerPurchases.get("Priya").add("Keyboard");

        customerPurchases.get("Sneha").add("Jacket");
        customerPurchases.get("Sneha").add("Shirt");
        customerPurchases.get("Sneha").add("Mouse");

        customerPurchases.get("Karan").add("Rice");
        customerPurchases.get("Karan").add("Oil");

        // Customer Analysis
        // 7. Display each customer's purchased products using the nested HashMap.
        System.out.println("\n--- Customer Purchases ---");
        for (Map.Entry<String, ArrayList<String>> entry : customerPurchases.entrySet()) {
            System.out.println(entry.getKey() + " : " + entry.getValue());
        }
        
        // 8. Count how many products each customer purchased.
        System.out.println("\n--- Product Count Per Customer ---");
        for (Map.Entry<String, ArrayList<String>> entry : customerPurchases.entrySet()) {
            String customerName = entry.getKey();
            int productCount = entry.getValue().size();
            System.out.println(customerName + " : " + productCount + " products");
        }
        
        // 9. Find unique purchased product names using HashSet.
        HashSet<String> unique = new HashSet<>();
        for (Map.Entry<String, ArrayList<String>> entry : customerPurchases.entrySet()) {
            unique.addAll(entry.getValue());
        }
        System.out.println("\n--- Unique Purchased Products ---");
        System.out.println(unique);
        
        // 10. Find the customer who purchased the maximum number of products.
        int maxProd = Integer.MIN_VALUE;
        String topCustomer = "";
        for (Map.Entry<String, ArrayList<String>> entry : customerPurchases.entrySet()) {
            int count = entry.getValue().size();
            if (count > maxProd) {
                maxProd = count;
                topCustomer = entry.getKey();
            }
        }
        System.out.println("\n--- Top Customer ---");
        System.out.println("Customer: " + topCustomer + " (" + maxProd + " products)");
    }
}
