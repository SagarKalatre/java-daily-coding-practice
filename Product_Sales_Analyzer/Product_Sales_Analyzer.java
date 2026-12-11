// package Product_Sales_Analyzer;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;

public class Product_Sales_Analyzer {
    public static void main(String[] args) {
        ArrayList<Product> products = new ArrayList<>();

        products.add(new Product(101, "Laptop", "Electronics", 55000, 10));
        products.add(new Product(102, "Mouse", "Electronics", 800, 50));
        products.add(new Product(103, "Keyboard", "Electronics", 1500, 30));
        products.add(new Product(104, "Shirt", "Clothing", 1200, 40));
        products.add(new Product(105, "Jeans", "Clothing", 2500, 25));
        products.add(new Product(106, "Jacket", "Clothing", 4000, 15));
        products.add(new Product(107, "Rice", "Groceries", 900, 60));
        products.add(new Product(108, "Oil", "Groceries", 1600, 35));


        // 1	Display all product details.	ArrayList
        System.out.println("\nDisplay all product details.");
        for (Product prod : products) {
            System.out.println(prod);
        }


        // 2	Store product names and prices in HashMap.	HashMap
        HashMap<String, Integer> namePrice = new HashMap<>();
        for (Product prod : products) {
            namePrice.put(prod.name, prod.price);
        }

        System.out.println("\nStore product names and prices in HashMap");
        for (Map.Entry<String, Integer> entry : namePrice.entrySet()) {
            System.out.println(entry.getKey() + " : " + entry.getValue());
        }


        // 3	Display products with price above ₹2,000.	Filtering
        System.out.println("\nDisplay products with price above ₹2,000.");
        for (Product prod : products) {
            if (prod.price > 2000) {
                System.out.println(prod);
            }
        }


        // 4	Calculate revenue of each product (price × quantity sold).	Calculation
        System.out.println("\nCalculate revenue of each product (price × quantity sold).");
        for (Product prod : products) {
            int revenue = prod.price * prod.quantitySold;
            System.out.println(prod.name + " : " + revenue);
        }


        // 5	Calculate total sales revenue.	Loop
        int totalRevenue = 0;
        for (Product prod : products) {
            int revenue = prod.price * prod.quantitySold;
            totalRevenue += revenue;
        }
        System.out.println("\nTotal sales revenue are : " + totalRevenue);


        // 6	Find the product with the highest revenue.	Loop
        int highestRevenue = Integer.MIN_VALUE;
        String name = "";
        for (Product prod : products) {
            int revenue = prod.price * prod.quantitySold;

            if (revenue > highestRevenue) {
                highestRevenue = revenue;
                name = prod.name;
            }
        }
        System.out.println("\nHighest Revenue Product: " + name);
        System.out.println("Revenue: ₹" + highestRevenue);


        // 7	Count products category-wise.	HashMap + getOrDefault
        HashMap<String, Integer> category_wise = new HashMap<>();
        for (Product prod : products) {
            category_wise.put(
                prod.category, 
                category_wise.getOrDefault(prod.category, 0) + 1);
        }

        System.out.println("\nCount products category-wise.");
        for (Map.Entry<String, Integer> entry : category_wise.entrySet()) {
            System.out.println(entry.getKey() + " : " + entry.getValue());
        }


        // 8	Find unique product prices using HashSet.	HashSet
        HashSet<Integer> unique = new HashSet<>();
        for (Product prod : products) {
            unique.add(prod.price);
        }
        System.out.println("\nUnique product prices is : " + unique);
        System.out.println("Total Count product : " + unique.size());


        // 9	Sort products by quantity sold in descending order.	Comparator
        products.sort(new Comparator<Product>() {

            @Override
            public int compare(Product p1, Product p2) {
                return Integer.compare(p2.quantitySold, p1.quantitySold);
            }
        });

        System.out.println("\nSort products by quantity sold in descending order.");
        for (Product prod : products) {
            System.out.println(prod);
        }
    }
}
