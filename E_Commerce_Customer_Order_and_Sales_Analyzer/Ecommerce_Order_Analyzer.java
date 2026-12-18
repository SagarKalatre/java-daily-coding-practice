// package E_Commerce_Customer_Order_and_Sales_Analyzer;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;

public class Ecommerce_Order_Analyzer {
    public static void main(String[] args) {
        ArrayList<Order> orders = new ArrayList<>();

        orders.add(new Order(101, "Rahul", "Laptop", "Electronics", 55000, 1));
        orders.add(new Order(102, "Amit", "Mouse", "Electronics", 800, 2));
        orders.add(new Order(103, "Priya", "Shirt", "Clothing", 1200, 3));
        orders.add(new Order(104, "Sneha", "Jeans", "Clothing", 2500, 2));
        orders.add(new Order(105, "Karan", "Rice", "Groceries", 900, 5));
        orders.add(new Order(106, "Neha", "Laptop", "Electronics", 55000, 2));
        orders.add(new Order(107, "Rohit", "Jacket", "Clothing", 4000, 1));
        orders.add(new Order(108, "Pooja", "Oil", "Groceries", 1600, 4));
        orders.add(new Order(109, "Rahul", "Keyboard", "Electronics", 1500, 2));
        orders.add(new Order(110, "Sneha", "Rice", "Groceries", 900, 3));

        // 1. Display all order details using ArrayList.
        System.out.println("\nDisplay all order details");
        for (Order od : orders) {
            System.out.println(od);
        }
        

        // 2. Store customer name and total order amount in a HashMap.
        //    - Formula: price * quantity
        //    - If a customer has multiple orders, add their amounts.
        HashMap<String, Double> namaeOrder = new HashMap<>();
        for (Order od : orders) {
            namaeOrder.put(
                od.customerName, 
                namaeOrder.getOrDefault(od.customerName, 0.0) + (od.price * od.quantity));
            
        }

        System.out.println("\nStore customer name and total order amount");
        for (Map.Entry<String, Double> entry : namaeOrder.entrySet()) {
            double totalOrder = entry.getValue();
            System.out.println(entry.getKey() + " : " + totalOrder);
        }
        

        // 3. Display orders whose total order amount is greater than ₹5,000.
        System.out.println("\nDisplay orders whose total order amount is greater than ₹5,000.");
        for (Order od : orders) {
            if ((od.price * od.quantity) > 5000) {
                System.out.println(od);
            }
        }
        

        // 4. Calculate the total revenue of all orders.
        int totalRevenue = 0;
        for (Order od : orders) {
            totalRevenue += od.price * od.quantity;
        }
        System.out.println("\nTotal Revenue : " + totalRevenue);

        
        // 5. Find the customer who spent the highest total amount.
        double high = Double.MIN_VALUE;
        String name = "";
        for (Map.Entry<String, Double> entry : namaeOrder.entrySet()) {
            if (entry.getValue() > high) {
                high = entry.getValue();
                name = entry.getKey();
            }
        }
        System.out.println("\nHighest Spending Customer: " + name + " | Total Amount: ₹" + high);

        // int highest = Integer.MIN_VALUE;
        // for (Order od : orders) {
        //     int spent = od.price * od.quantity;
        //     if (spent > highest) {
        //         highest = spent;
        //         name = od.customerName;
        //     }
        // }
        // System.out.println("First : " + name + " : " + highest);

        // int hight = Integer.MIN_VALUE;
        // for (Order od : orders) {
        //     if ((od.price * od.quantity) > hight) {
        //         hight = od.price * od.quantity;
        //     }
        // }
        // System.out.println("Second : " + hight);
        

        // 6. Calculate category-wise revenue using HashMap.
        HashMap<String, Double> categoryRevenue = new HashMap<>();

        for (Order od : orders) {
            double rev = od.price * od.quantity;
            categoryRevenue.put(
                od.category, 
                categoryRevenue.getOrDefault(od.category, 0.0) + rev);
        }

        System.out.println("\nCategory-wise revenue");
        for (Map.Entry<String, Double> entry : categoryRevenue.entrySet()) {
            System.out.println(entry.getKey() + " : ₹" + entry.getValue());
        }

        
        // 7. Calculate the average order amount for each customer.
        HashMap<String, Integer> customerTotal = new HashMap<>();
        HashMap<String, Integer> customerCount = new HashMap<>();

        for (Order od : orders) {
            customerTotal.put(
                od.customerName, 
                customerTotal.getOrDefault(od.customerName, 0) + (od.price * od.quantity)
            );

            customerCount.put(
                od.customerName, 
                customerCount.getOrDefault(od.customerName, 0) + 1
            );
        }

        System.out.println();
        for (Map.Entry<String, Integer> entry : customerTotal.entrySet()) {
            String customer = entry.getKey();
            double avg = (double) entry.getValue() / customerCount.get(customer);
            System.out.println(" " + customer + " : " + avg);
        }

        
        // 8. Find the product with the highest total quantity sold.
        //    - If a product appears in multiple orders, combine its quantities.
        HashMap<String, Integer> totalQuantity = new HashMap<>();
        for (Order od : orders) {
            totalQuantity.put(od.productName, totalQuantity.getOrDefault(od.productName, 0) + od.quantity);
        }

        int highestQuantity = Integer.MIN_VALUE;
        String product = "";

        for (Map.Entry<String, Integer> entry : totalQuantity.entrySet()) {
            if (entry.getValue() > highestQuantity) {
                highestQuantity = entry.getValue();
                product = entry.getKey();
            }
        }
        // System.out.println(product + " : " + highestQuantity);
        for (Map.Entry<String, Integer> entry : totalQuantity.entrySet()) {
            if (entry.getValue() == highestQuantity) {
                System.out.println(entry.getKey() + " : " + entry.getValue());
            }
        }
        

        // 9. Find all unique product names using HashSet and display their count.
        HashSet<String> unique = new HashSet<>();
        for (Order od : orders) {
            unique.add(od.productName);
        }
        System.out.println("\nUniue Product name are : " + unique);
        System.out.println("Unique Product Count   : " + unique.size());
        

        // 10. Sort orders by total order amount (price * quantity) in descending order and display the top 3 orders.
        orders.sort(new Comparator<Order>() {

            @Override
            public int compare(Order o1, Order o2) {
                return Integer.compare(o2.price * o2.quantity, o1.price * o1.quantity);
            }
        });

        int count = 0;
        for (Order od : orders) {
            if (count < 3) {
                System.out.println(od);
                count++;
            }
        }


    }
}
