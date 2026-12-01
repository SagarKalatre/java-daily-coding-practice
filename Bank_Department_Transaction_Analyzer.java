import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map.Entry;

public class Bank_Department_Transaction_Analyzer {
    public static void main(String[] args) {
        ArrayList<String> departments = new ArrayList<>(Arrays.asList(
                "Savings", "Current", "Business"));

        // Display all department names.
        System.out.println(departments);

        // Store customers and their transaction amounts inside the nested HashMap.
        HashMap<String, HashMap<String, Integer>> transactions = new HashMap<>();
        for (String dept : departments) {
            transactions.put(dept, new HashMap<>());
        }
        transactions.get("Savings").put("Sagar", 30000);
        transactions.get("Savings").put("Ved", 18000);

        transactions.get("Current").put("Vishal", 28000);
        transactions.get("Current").put("Jeevan", 30000);
        
        transactions.get("Business").put("Omkar", 60000);

        // Display all departments with their customers and transaction amounts.
        System.out.println(transactions);

        // Display customers whose transaction amount is greater than ₹30,000.
        for (String dept : departments) {
            HashMap<String, Integer> customer = transactions.get(dept);
            if (customer != null) {
                for (String cust : customer.keySet()) {
                    int amount = customer.get(cust);

                    if (amount > 30000) {
                        System.out.println(cust + " : ₹" + amount);
                    }
                }
            } else {
                System.out.println("Amount is Null....!");
            }
        }

        // Calculate the total transaction amount of each department.
        for (String dept : departments) {
            double total = 0;
            HashMap<String, Integer> customers = transactions.get(dept);

            for (int amount : customers.values()) {
                total += amount;
            }
            System.out.println(dept + " Total: ₹" + total);
        }

        // Calculate the average transaction amount across all customers.
        double total = 0;
        int count = 0 ;
        for (String dept : departments) {
            HashMap<String, Integer> customers = transactions.get(dept);
            if (customers != null) {
                for (int amount : customers.values()) {
                    total += amount;
                    count++;
                }
            }
        }
        double avg = total / count;
        System.out.println("average transaction amount : " + avg);


        // Find the customer with the highest transaction amount in each department.
        for (String dept : departments) {
            int highestTra = Integer.MIN_VALUE;
            String name = "";

            HashMap<String, Integer> customers = transactions.get(dept);
            for (var cust : customers.entrySet()) {
                if (cust.getValue() > highestTra) {
                    highestTra = cust.getValue();
                    name = cust.getKey();
                }
            }
            System.out.println(dept + " Highest Custoemr " + name + " : " +highestTra);
        }

        // Search for a customer and display their department and transaction amount.
        // Handle customer not found.
        String custName = "Omkar";
        boolean found = false;
        for (String dept : departments) {
            HashMap<String, Integer> customers = transactions.get(dept);
            for (Entry<String, Integer> cust : customers.entrySet()) {
                if (cust.getKey().equals(custName)) {
                    System.out.println("Customer Department "+ dept + ", Customer Name : " + cust.getKey() + "'s Transaction Amount : " + cust.getValue());
                    found = true;
                }
            }
        }
        if (!found) {
            System.out.println("Custoemr Not Found...!");
        }

        // Display all unique transaction amounts using HashSet and count them.
        HashSet<Integer> unique = new HashSet<>();
        for (String dept : departments) {
            HashMap<String, Integer> customers = transactions.get(dept);
            unique.addAll(customers.values());
        }
        System.out.println("Unique Transaction Amounts: " + unique);
        System.out.println("Total Unique Transaction Amounts: " + unique.size());

        // Find the department having the highest total transaction amount.
        int highest = Integer.MIN_VALUE;
        String highestDept = "";
        for (String dept : departments) {
            HashMap<String, Integer> customres = transactions.get(dept);
            int totals = 0;
            if (customres != null) {
                for (int amount : customres.values()) {
                    totals += amount;
                }
                if (totals > highest) {
                    highest = totals;
                    highestDept = dept;
                }
            }
        }
        System.out.println("Department with highest total: " + highestDept + " (₹" + highest + ")");
    }
}
