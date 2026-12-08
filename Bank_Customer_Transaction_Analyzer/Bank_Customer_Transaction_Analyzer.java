// package Bank_Customer_Transaction_Analyzer;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;

public class Bank_Customer_Transaction_Analyzer {
    public static void main(String[] args) {

        ArrayList<Transaction> transactions = new ArrayList<>();
        transactions.add(new Transaction(101, "Rahul", "Savings", "Deposit", 25000));
        transactions.add(new Transaction(102, "Sagar", "Current", "Withdrawal", 80000));
        transactions.add(new Transaction(103, "Priya", "Savings", "Deposit", 45000));
        transactions.add(new Transaction(104, "Sneha", "Business", "Withdrawal", 12000));
        transactions.add(new Transaction(105, "Karan", "Current", "Deposit", 30000));
        transactions.add(new Transaction(106, "Neha", "Business", "Deposit", 60000));
        transactions.add(new Transaction(107, "Rahul", "Savings", "Withdrawal", 5000));
        transactions.add(new Transaction(108, "Pooja", "Current", "Deposit", 40000));
        transactions.add(new Transaction(109, "Amit", "Current", "Deposit", 15000));
        transactions.add(new Transaction(110, "Sneha", "Business", "Deposit", 35000));

        // for (Transaction tr : transactions) {
        //     System.out.println(tr);
        // }


        // 1. Display all transaction details.
        System.out.println("\nDisplay all transaction details");
        for (Transaction tr : transactions) {
            System.out.println(tr);
        }


        // 2. Store customer names and their total transaction amounts in a HashMap.
        System.out.println("\nStore customer names and their total transaction amounts in a HashMap");
        HashMap<String, Double> transactionAmount = new HashMap<>();
        for (Transaction tra : transactions) {
            transactionAmount.put(
                tra.customerName, 
                transactionAmount.getOrDefault(tra.customerName, 0.0) + tra.amount
            );
        }
        for (Map.Entry<String, Double> t : transactionAmount.entrySet()) {
            System.out.println(t.getKey() + " : " + t.getValue());
        }


        // 3. Display all transactions with an amount greater than ₹20,000.
        System.out.println("\nDisplay all transactions with an amount greater than ₹20,000");
        for (Transaction tra : transactions) {
            if (tra.amount > 20000) {
                System.out.println(tra);
            }
        }


        // 4. Calculate total deposit amount.
        double totalDeposit = 0;
        System.out.println("\nCalculate total deposit amount");
        for (Transaction tra : transactions) {
            if (tra.transactionType.equals("Deposit")) {
                totalDeposit += tra.amount;
            }
        }
        System.out.println("total deposit amount " + totalDeposit);



        // 5. Calculate total withdrawal amount.
        double totalAmount = 0;
        for (Transaction tra : transactions) {
            if (tra.transactionType.equals("Withdrawal")) {
                totalAmount += tra.amount;
            }
        }
        System.out.println("\nTotal Withdrawal amount : " + totalAmount);


        // 6. Calculate net bank transaction amount (Total Deposits - Total Withdrawals).
        double dep = 0;
        double wit = 0;

        for (Transaction tra : transactions) {
        
            if (tra.transactionType.equals("Deposit")) {
                dep += tra.amount;
            }
        
            if (tra.transactionType.equals("Withdrawal")) {
                wit += tra.amount;
            }
        }
        
        double calc = dep - wit;
        System.out.println("\nTotal Bank Net Amount : " + calc);



        // 7. Calculate total transaction amount account-type-wise using a HashMap.
        HashMap<String, Double> tranAccTypeWise = new HashMap<>();
        for (Transaction tra : transactions) {
            String acc = tra.accountType;

            tranAccTypeWise.put(
                acc, 
                tranAccTypeWise.getOrDefault(acc, 0.0) + tra.amount
            );
        }

        System.out.println("\nAccount Type Wise Transaction Amount:");
        for (Map.Entry<String, Double> entry : tranAccTypeWise.entrySet()) {
            System.out.println(entry.getKey() + " : " + entry.getValue());
        }


        // 8. Find unique transaction amounts using HashSet.
        HashSet<Double> unique = new HashSet<>();

        for (Transaction tra : transactions) {
            unique.add(tra.amount);
        }
        System.out.println("\nUnique transaction amounts : " + unique);


        // 9. Sort transactions by amount in descending order using Comparator.
        transactions.sort(new Comparator<Transaction>() {
            @Override
            public int compare(Transaction t1, Transaction t2) {
                return Double.compare(t2.amount, t1.amount);
            }
        });

        System.out.println("\nTransactions Sorted by Amount (Descending):");
        for (Transaction tra : transactions) {
            System.out.println(tra);
        }


        // 10. Find the top 3 customers based on their total transaction amount.
        ArrayList<Map.Entry<String, Double>> customerList = 
            new ArrayList<>(transactionAmount.entrySet());

        customerList.sort((t1, t2) ->
            Double.compare(t2.getValue(), t1.getValue()));

        // transactions.sort(new Comparator<Transaction>() {
        //     @Override
        //     public int compare(Transaction t1, Transaction t2) {
        //         return Double.compare(t2.amount, t1.amount);
        //     }
        // });

        System.out.println("\nTop 3 Product Based on Revenue.");

        for (int i = 0; i < 3 &&  i < customerList.size(); i++) {
            System.out.println(
                customerList.get(i).getKey() + " : " +
                customerList.get(i).getValue()
            );
        }
        // int count = 0;

        // for (Transaction tra : transactions) {
        //     if (count == 3) {
        //         break;
        //     }
        //     System.err.println(tra);
        //     count++;
        // }
    }
}
