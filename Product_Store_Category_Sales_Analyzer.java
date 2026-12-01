import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;


public class Product_Store_Category_Sales_Analyzer {
    public static void main(String[] args) {
        ArrayList<String> categories = new ArrayList<>(Arrays.asList(
                "Electronics", "Clothing", "Groceries"
        ));

        // Display all product categories.
        System.out.println(categories);

        // Category -> Product -> Price
        
        
        // Store products and their prices inside the nested HashMap.
        HashMap<String, HashMap<String, Integer>> products = new HashMap<>();

        for (String cat : categories) {
            products.put(cat, new HashMap<>());
        }

        products.get("Electronics").put("Laptop", 55000);
        products.get("Electronics").put("Mouse", 800);
        products.get("Electronics").put("Keyboard", 1500);

        products.get("Clothing").put("Shirt", 1200);
        products.get("Clothing").put("Jeans", 2500);
        products.get("Clothing").put("Jacket", 4000);

        products.get("Groceries").put("Rice", 900);
        products.get("Groceries").put("Oil", 1600);
        products.get("Groceries").put("Suger", 500);


        // Display all categories with their products and prices.
        for (String cat : categories) {
            System.out.println(cat + " : " + products.get(cat));
        }


        // Display products whose price is greater than ₹2,000.
        for (String cat : categories) {
            HashMap<String, Integer> product = products.get(cat);
            if (product != null) {
                for (String prod : product.keySet()) {
                    int amount = product.get(prod);
    
                    if (amount > 2000) {
                        System.out.println(prod + " : ₹" + amount);
                    }
                }
            }
        }


        // Calculate the total price of products in each category.
        for (String cat : categories) {
            double total = 0;
            HashMap<String, Integer> product = products.get(cat);
            for (int amount : product.values()) {
                total += amount;
            }
            System.out.println(cat + " Total : " + total);
        }


        // Calculate the average product price across all categories.
        double total = 0;
        int count = 0;
        for (String cat : categories) {
            HashMap<String, Integer> product = products.get(cat);
            for (int amount : product.values()) {
                total += amount;
                count++;
            }
        }
        double avg = total / count;
        System.out.println(avg);


        // Find the most expensive product in each category.
        for (String cat : categories) {
            int expensiveProduct = Integer.MIN_VALUE;
            String name = "";
            HashMap<String, Integer> product = products.get(cat);

            for (var prod : product.entrySet()) {
                if (prod.getValue() > expensiveProduct) {
                    expensiveProduct = prod.getValue();
                    name = prod.getKey();
                }
            }

            System.out.println(cat + " Expensive Product " + name + " : " + expensiveProduct);
        }


        // Search for a product and display its category and price. Handle product not found.
        String productName = "Laptop";
        boolean found = false;
        for (String cat : categories) {
            HashMap<String, Integer> product = products.get(cat);
            for (var prod : product.entrySet()) {
                if (prod.getKey().equals(productName)) {
                    System.out.println(cat + " " + productName + " : " + prod.getValue());
                    found = true;
                    break;
                }
            }
        }
        if (!found) {
            System.out.println("Product Not Found....!");
        }


        // Display all unique product prices using HashSet and count them.
        HashSet<Integer> unique = new HashSet<>();
        for (String cat : categories) {
            HashMap<String, Integer> product = products.get(cat);
            unique.addAll(product.values());
        }
        System.out.println("Unique Product Price : " + unique);
        System.out.println("Total Unique Product Price : " + unique.size());


        // Find the category having the highest average product price.
        double highestAvg = Double.MIN_VALUE;
        String highestProd = "";
        for (String cat : categories) {
            HashMap<String, Integer> product = products.get(cat);

            double totals = 0;
            for (int amount : product.values()) {
                totals += amount;
            }

            double avgPrice = totals / product.size();
            
            if (avgPrice > highestAvg) {
                highestAvg = avgPrice;
                highestProd = cat;
            }
        }
        System.out.println("Category with highest average : " + highestProd + " : ₹" + highestAvg);
    }
}
