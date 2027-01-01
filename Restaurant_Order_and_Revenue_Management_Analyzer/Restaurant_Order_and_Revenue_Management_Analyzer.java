// package Restaurant_Order_and_Revenue_Management_Analyzer;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Map.Entry;

public class Restaurant_Order_and_Revenue_Management_Analyzer {
    public static void main(String[] args) {
        
        ArrayList<RestaurantOrder> orders = new ArrayList<>();

        orders.add(new RestaurantOrder(101, "Rahul", "Spice Hub", "Pune", "Indian", 2, 250));
        orders.add(new RestaurantOrder(102, "Priya", "Food Palace", "Mumbai", "Chinese", 3, 300));
        orders.add(new RestaurantOrder(103, "Amit", "Spice Hub", "Pune", "Indian", 4, 200));
        orders.add(new RestaurantOrder(104, "Sneha", "Tasty Corner", "Delhi", "Italian", 2, 450));
        orders.add(new RestaurantOrder(105, "Karan", "Food Palace", "Mumbai", "Chinese", 1, 350));
        orders.add(new RestaurantOrder(106, "Neha", "Tasty Corner", "Delhi", "Italian", 3, 500));
        orders.add(new RestaurantOrder(107, "Rohit", "Spice Hub", "Nashik", "Indian", 2, 300));
        orders.add(new RestaurantOrder(108, "Pooja", "Food Palace", "Pune", "Chinese", 4, 250));
        orders.add(new RestaurantOrder(109, "Sagar", "Tasty Corner", "Mumbai", "Italian", 2, 400));
        orders.add(new RestaurantOrder(110, "Meera", "Spice Hub", "Delhi", "Indian", 3, 350));
        orders.add(new RestaurantOrder(111, "Vishal", "Food Palace", "Nashik", "Chinese", 2, 200));
        orders.add(new RestaurantOrder(112, "Anjali", "Tasty Corner", "Pune", "Italian", 1, 550));


        // 1. Display all restaurant order details.
        System.out.println("\nDisplay all restaurant order details.");
        for (RestaurantOrder ro : orders) {
            System.out.println(ro);
        }
        
        // 2. Store customer name and total order amount in a HashMap.
        HashMap<String, Double> nameOrderAmt = new HashMap<>();
        for (RestaurantOrder ro : orders) {
            nameOrderAmt.put(
                ro.customerName, 
                nameOrderAmt.getOrDefault(ro.customerName, 0.0) + ro.quantity * ro.pricePerItem
            );
        }

        System.out.println("\nCustomer name and total order amount");
        for (Map.Entry<String, Double> entry : nameOrderAmt.entrySet()) {
            System.out.println(entry.getKey() + " : " + entry.getValue());
        }
        
        // 3. Display orders where total amount is greater than ₹1,000.
        System.out.println("\nDisplay orders where total amount is greater than ₹1,000.");
        for (RestaurantOrder ro : orders) {
            if (ro.quantity * ro.pricePerItem > 1000) {
                System.out.println(ro);
            }
        }
        
        // 4. Calculate total revenue from all orders.
        double totalOrderRevenue = 0;
        for (RestaurantOrder ro : orders) {
            totalOrderRevenue += ro.quantity * ro.pricePerItem;
        }
        System.out.println("\nTotal Revenue Of all Orders is : " + totalOrderRevenue);
        
        // 5. Find the customer with the highest total spending.
        double highestTotalSpend = Double.MIN_VALUE;
        String highestSpendName = "";
        for (Map.Entry<String, Double> entry : nameOrderAmt.entrySet()) {
            if (entry.getValue() > highestTotalSpend) {
                highestTotalSpend = entry.getValue();
                highestSpendName = entry.getKey();
            }
        }
        System.out.println("\nCustomer with the highest total spending.");
        System.out.println(highestSpendName + " : " + highestTotalSpend);
        
        // 6. Calculate total revenue for each restaurant.
        HashMap<String, Double> totalRestRevenue = new HashMap<>();
        for (RestaurantOrder ro : orders) {
            totalRestRevenue.put(
                ro.restaurantName, 
                totalRestRevenue.getOrDefault(ro.restaurantName, 0.0) + ro.quantity * ro.pricePerItem
            );
        }

        System.out.println("\nTotal revenue for each restaurant.");
        for (Map.Entry<String, Double> entry : totalRestRevenue.entrySet()) {
            System.out.println(entry.getKey() + " : " + entry.getValue());
        }
        
        // 7. Count orders for each food category.
        HashMap<String, Integer> orderCount = new HashMap<>();
        for (RestaurantOrder ro : orders) {
            orderCount.put(
                ro.foodCategory, 
                orderCount.getOrDefault(ro.foodCategory, 0) + 1
            );
        }

        System.out.println("\nOrders for each food category.");
        for (Map.Entry<String, Integer> entry : orderCount.entrySet()) {
            System.out.println(entry.getKey() + " : " + entry.getValue());
        }
        
        // 8. Calculate total food quantity sold for each city.
        HashMap<String, Integer> totalFood = new HashMap<>();
        for (RestaurantOrder ro : orders) {
            totalFood.put(
                ro.city, 
                totalFood.getOrDefault(ro.city, 0) + ro.quantity
            );
        }

        System.out.println("\nTotal food quantity sold for each city.");
        for (Map.Entry<String, Integer> entry : totalFood.entrySet()) {
            System.out.println(entry.getKey() + " : " + entry.getValue());
        }
        
        // 9. Find the restaurant with the highest total revenue.
        double highestTotalRevenue = Double.MIN_VALUE;
        String restaurantName = "";
        for (Map.Entry<String, Double> entry : totalRestRevenue.entrySet()) {
            if (entry.getValue() > highestTotalRevenue) {
                highestTotalRevenue = entry.getValue();
                restaurantName = entry.getKey();
            }
        }
        System.out.println("\nRestaurant with the highest total revenue.");
        System.out.println(restaurantName + " : " + highestTotalRevenue);
        
        // 10. Store all unique restaurant names using HashSet and display their count.
        HashSet<String> uniqueRest = new HashSet<>();
        for (RestaurantOrder ro : orders) {
            uniqueRest.add(ro.restaurantName);
        }
        System.out.println("\nUnique Restaurant Names : " + uniqueRest);
        System.out.println("Unique Restaurant Count : " + uniqueRest.size());
        
        // 11. Calculate average order amount for each restaurant using nested HashMap.
        HashMap<String, HashMap<String, Double>> restoDetails = new HashMap<>();
        for (RestaurantOrder ro : orders) {
            restoDetails.putIfAbsent(ro.restaurantName, new HashMap<>());

            HashMap<String, Double> details = restoDetails.get(ro.restaurantName);

            details.put(
                "revenue", 
                details.getOrDefault("revenue", 0.0) + ro.quantity * ro.pricePerItem
            );

            details.put(
                "amount", 
                details.getOrDefault("amount", 0.0) + 1
            );
        }

        System.out.println("\nAverage order amount for each restaurant");
        for (Map.Entry<String, HashMap<String, Double>> entry : restoDetails.entrySet()) {
            HashMap<String, Double> details = entry.getValue();

            double revenue = details.get("revenue");
            double amount = details.get("amount");

            double average = revenue / amount;

            System.out.println(entry.getKey() + " : " + average);
        }

        // 12. Find the restaurant with the highest average order amount.
        double highestAverageOrderAmount = Double.MIN_VALUE;
        String restroNameAvgOrderAmt = "";
        for (Map.Entry<String, HashMap<String, Double>> entry : restoDetails.entrySet()) {
            HashMap<String, Double> details = entry.getValue();

            double rev = details.get("revenue");
            double amt = details.get("amount");

            double avg = rev / amt;

            if (avg > highestAverageOrderAmount) {
                highestAverageOrderAmount = avg;
                restroNameAvgOrderAmt = entry.getKey();
            }
        }
        System.out.println("\nRestaurant with the highest average order amount.");
        System.out.println(restroNameAvgOrderAmt + " : " + highestAverageOrderAmount);
        
        // 13. Sort orders by total order amount in descending order and display the top 3.
        orders.sort(new Comparator<RestaurantOrder>() {
            @Override
            public int compare(RestaurantOrder r1, RestaurantOrder r2) {
                return Double.compare(r2.quantity * r2.pricePerItem, r1.quantity * r1.pricePerItem);
            }
        });

        System.out.println("\nSorted orders by total order amount in descending order and display the top 3.");
        int count = 0;
        for (RestaurantOrder ro : orders) {
            if (count < 3) {
                System.out.println(ro);
                count++;
            }
        }
        
        // 14. Find the customer who ordered the maximum quantity of food.
        HashMap<String, Integer> orderQuantity = new HashMap<>();
        for (RestaurantOrder ro : orders) {
            orderQuantity.put(
                ro.customerName, 
                orderQuantity.getOrDefault(ro.customerName, 0) + ro.quantity
            );
        }

        System.out.println("\nCustomer who ordered the maximum quantity of food.");
        int maximumQuantityFood = Integer.MIN_VALUE;
        String custoemrNameMaxFood = "";
        for (Map.Entry<String, Integer> entry : orderQuantity.entrySet()) {
            if (entry.getValue() > maximumQuantityFood) {
                maximumQuantityFood = entry.getValue();
                custoemrNameMaxFood = entry.getKey();
            }
        }
        System.out.println(custoemrNameMaxFood + " : " + maximumQuantityFood);
        
        // 15. Find the top 3 restaurants based on total revenue.
        ArrayList<Map.Entry<String, Double>> restaurantsTotalRevenue = 
                new ArrayList<>(totalRestRevenue.entrySet());

        restaurantsTotalRevenue.sort(new Comparator<Map.Entry<String, Double>>() {
            @Override
            public int compare(Entry<String, Double> e1, Entry<String, Double> e2) {
                return Double.compare(e2.getValue(), e1.getValue());
            }
        });

        System.out.println("\nTop 3 restaurants based on total revenue.");
        for (int i = 0; i < 3 && i < restaurantsTotalRevenue.size(); i++) {
            System.out.println(restaurantsTotalRevenue.get(i).getKey() + " : " + restaurantsTotalRevenue.get(i).getValue());
        }

    }
}
