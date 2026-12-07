// package Product_Sales_And_Category_Performance_Analyzer;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;


public class Product_Sales_Category_Analyzer {
    public static void main(String[] args) {
        ArrayList<Product> products = new ArrayList<>();

        products.add(new Product(101, "Laptop", "Electronics", 55000, 12));
        products.add(new Product(102, "Mouse", "Electronics", 800, 50));
        products.add(new Product(103, "Keyboard", "Electronics", 1500, 30));
        products.add(new Product(104, "Shirt", "Clothing", 1200, 40));
        products.add(new Product(105, "Jeans", "Clothing", 2500, 25));
        products.add(new Product(106, "Jacket", "Clothing", 4000, 15));
        products.add(new Product(107, "Rice", "Groceries", 900, 60));
        products.add(new Product(108, "Oil", "Groceries", 1600, 35));
        products.add(new Product(109, "Sugar", "Groceries", 500, 45));

        // Display all product details.
        for (Product prod : products) {
            System.out.println(prod);
        }


        // Store product names and prices in a HashMap.
        HashMap<String, Integer> namePrice = new HashMap<>();
        for (Product prod : products) {
            namePrice.put(prod.name, prod.price);
        }
        System.out.println(namePrice);


        // Display products with a price greater than ₹2,000.
        for (Product prod : products) {
            if (prod.price > 2000) {
                System.out.println(prod);
            }
        }


        // Calculate total revenue for each product (price × quantitySold).
        for (Product prod : products) {
            int totalRevenue = prod.price * prod.quantitySold;
            System.out.println(prod.name + " (" + prod.category + ") Total Revenue : " + totalRevenue);
        }


        // Calculate the overall revenue of all products.
        double overallRevenue = 0;
        for (Product prod : products) {
            overallRevenue += prod.price * prod.quantitySold;
        }
        System.out.println("Overall Revenue of All Products : " + overallRevenue);



        // Find the product that generated the highest revenue.
        int highestRevenue = Integer.MIN_VALUE;
        String name = "";
        
        for (Product prod : products) {
            int revenue = prod.price * prod.quantitySold;
            if (revenue > highestRevenue) {
                highestRevenue = revenue;
                name = prod.name;
            }
        }
        System.out.println(name + " : " + highestRevenue);


        // Count products category-wise using HashMap.
        HashMap<String, Integer> categoryWise = new HashMap<>();
        int count = 0;

        for (Product prod : products) {
            String cat = prod.category;
            if (categoryWise.containsKey(cat)) {
                categoryWise.put(cat, categoryWise.get(cat) + 1);
            } else {
                categoryWise.put(cat, 1);
            }
        }

        for (var ct : categoryWise.entrySet()) {
            System.out.println("Category : " + ct.getKey() + " : " + ct.getValue());
        }


        // Find all unique product prices using HashSet.
        HashSet<Integer> uniqueProduct = new HashSet<>();
        for (Product prod : products) {
            uniqueProduct.add(prod.price);
        }

        System.out.println("\nUnique Product Price..");
        for (Integer price : uniqueProduct) {
            System.out.println(price);
        }


        // Sort products by quantity sold in descending order using Comparator.
        products.sort(new Comparator<Product>() {
            public int compare(Product p1, Product p2) {
                return Integer.compare(p2.quantitySold, p1.quantitySold);
            }
        });
        
        for (Product prod : products) {
            System.out.println(prod);
        }


        // Find the top 3 products based on revenue.
        products.sort(new Comparator<Product>() {
            public int compare(Product p1, Product p2) {
                int revenue1 = p1.price * p1.quantitySold;
                int revenue2 = p2.price * p2.quantitySold;
                
                return Integer.compare(revenue2, revenue1);
            }
        });

        System.out.println("\nTop 3 Product Based on Revenue.");
        int counts = 0;

        for (Product prod : products) {
            if (counts == 3) {
                break;
            }
            System.out.println(prod);
            counts++;
        }
    }
}
