// package Banking_Transaction_and_Customer_Account_Analyzer;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Map.Entry;

public class Banking_Transaction_Analyzer {
    public static void main(String[] args) {
        ArrayList<Transaction> transactions = new ArrayList<>();

        transactions.add(new Transaction(101, "Sagar", "Savings", "Deposit", 15000, "Pune"));
        transactions.add(new Transaction(102, "Rahul", "Current", "Withdrawal", 5000, "Mumbai"));
        transactions.add(new Transaction(103, "Amit", "Savings", "Deposit", 12000, "Nashik"));
        transactions.add(new Transaction(104, "Priya", "Salary", "Withdrawal", 3000, "Pune"));
        transactions.add(new Transaction(105, "Sneha", "Savings", "Deposit", 21000, "Mumbai"));
        transactions.add(new Transaction(106, "Rahul", "Current", "Deposit", 8000, "Nashik"));
        transactions.add(new Transaction(107, "Sagar", "Salary", "Withdrawal", 4000, "Pune"));
        transactions.add(new Transaction(108, "Amit", "Current", "Withdrawal", 6000, "Mumbai"));
        transactions.add(new Transaction(109, "Priya", "Savings", "Deposit", 10000, "Nashik"));
        transactions.add(new Transaction(110, "Sneha", "Salary", "Withdrawal", 7000, "Pune"));
        transactions.add(new Transaction(111, "Karan", "Savings", "Deposit", 18000, "Mumbai"));
        transactions.add(new Transaction(112, "Karan", "Current", "Withdrawal", 2000, "Nashik"));


        // 1. Display all transaction details.
        System.out.println("\nDisplay all transaction details.");
        for (Transaction tra : transactions) {
            System.out.println(tra);
        }

        
        // 2. Store customer name and total transaction amount in a HashMap.
        HashMap<String, Double> nameTransaction = new HashMap<>();
        for (Transaction tra : transactions) {
            nameTransaction.put(
                tra.customerName, 
                nameTransaction.getOrDefault(tra.customerName, 0.0) + tra.amount
            );
        }

        System.out.println("\nCustomer name and total transaction amount");
        for (Map.Entry<String, Double> entry : nameTransaction.entrySet()) {
            System.out.println(entry.getKey() + " : " + entry.getValue());
        }
        

        // 3. Display transactions with an amount greater than ₹20,000.
        System.out.println("\nDisplay transactions with an amount greater than ₹20,000.");
        for (Transaction tra : transactions) {
            if (tra.amount > 20000) {
                System.out.println(tra);
            }
        }
        

        // 4. Calculate total deposit amount.
        // 5. Calculate total withdrawal amount.
        double total_deposit_amount = 0;
        double total_withdrawal_amount = 0;

        for (Transaction tra : transactions) {
            if (tra.transactionType.equals("Deposit")) {
                total_deposit_amount += tra.amount;
            }

            if (tra.transactionType.equals("Withdrawal")) {
                total_withdrawal_amount += tra.amount;
            }
        }
        System.out.println("\nTotal deposit amount : " + total_deposit_amount);
        System.out.println("\nTotal withdrawal amount : " + total_withdrawal_amount);

        
        // 6. Calculate net transaction amount (deposits − withdrawals).
        double net_transaction_amount = total_deposit_amount - total_withdrawal_amount;
        System.out.println("\nNet transaction amount : " + net_transaction_amount);

        
        // 7. Calculate total transaction amount for each account type.
        HashMap<String, Double> totalTraAmtAcc = new HashMap<>();
        for (Transaction tra : transactions) {
            totalTraAmtAcc.put(
                tra.accountType, 
                totalTraAmtAcc.getOrDefault(tra.accountType, 0.0) + tra.amount
            );
        }

        System.out.println("\nTotal transaction amount for each account type.");
        for (Map.Entry<String, Double> entry : totalTraAmtAcc.entrySet()) {
            System.out.println(entry.getKey() + " : " + entry.getValue());
        }
        

        // 8. Calculate total transaction amount for each branch.
        HashMap<String, Double> transactionAmtBranch = new HashMap<>();
        for (Transaction tra : transactions) {
            transactionAmtBranch.put(
                tra.branch, 
                transactionAmtBranch.getOrDefault(tra.branch, 0.0) + tra.amount
            );
        }

        System.out.println("\nTotal transaction amount for each branch.");
        for (Map.Entry<String, Double> entry : transactionAmtBranch.entrySet()) {
            System.out.println(entry.getKey() + " : " + entry.getValue());
        }
        

        // 9. Find the customer with the highest total transaction amount.
        double highTotalTraAmt = Double.MIN_VALUE;
        String highCustomerName = "";

        for (Map.Entry<String, Double> entry : nameTransaction.entrySet()) {
            if (entry.getValue() > highTotalTraAmt) {
                highTotalTraAmt = entry.getValue();
                highCustomerName = entry.getKey();
            }
        }
        System.out.println("\nCustomer with the highest total transaction amount: "
                + highCustomerName + " (" + highTotalTraAmt + ")");


        // 10. Store all unique customer names using a HashSet.
        HashSet<String> uniqueCutName = new HashSet<>();
        for (Transaction tra : transactions) {
            uniqueCutName.add(tra.customerName);
        }
        System.out.println("\nUnique customer names : " + uniqueCutName);
        System.out.println("Unique customer count : " + uniqueCutName.size());
        
        
        // 11. Count deposits and withdrawals separately.
        int countDeposits = 0;
        int countWithdrawals = 0;

        for (Transaction tra : transactions) {
            if (tra.transactionType.equals("Deposit")) {
                countDeposits++;
            }

            if (tra.transactionType.equals("Withdrawal")) {
                countWithdrawals++;
            }
        }
        System.out.println("\nDeposit Count : " + countDeposits);
        System.out.println("Withdrawals Count : " + countWithdrawals);
        
        
        // 12. Find the branch with the highest total transaction amount.
        HashMap<String, Double> branchTotalAmount = new HashMap<>();
        for (Transaction tra : transactions) {
            branchTotalAmount.put(
                tra.branch, 
                branchTotalAmount.getOrDefault(tra.branch, 0.0) + tra.amount
            );
        }

        double branchWithHigTotalTraAmt = Double.MIN_VALUE;
        String branchWithHigTotalTraAmtName = "";

        for (Map.Entry<String, Double> entry : branchTotalAmount.entrySet()) {
            if (entry.getValue() > branchWithHigTotalTraAmt) {
                branchWithHigTotalTraAmt = entry.getValue();
                branchWithHigTotalTraAmtName = entry.getKey();
            }
        }
        System.out.println("\nBranch with the highest total transaction amount " + 
            branchWithHigTotalTraAmtName + " (" + branchWithHigTotalTraAmt + ") "
        );
        
        
        // 13. Sort transactions by amount in descending order and display the top 3.
        transactions.sort(new Comparator<Transaction>() {
            @Override
            public int compare(Transaction t1, Transaction t2) {
                return Double.compare(t2.amount, t1.amount);
            }
        });
        
        System.out.println("\nSorted Transactions by amount in descending order and display the top 3.");
        int count = 0;
        for (Transaction tra : transactions) {
            if (count < 3) {
                System.out.println(tra);
                count++;
            }
        }
        

        // 14. Find the customer with the highest number of transactions.
        HashMap<String, Integer> customerTransactionCount = new HashMap<>();
        for (Transaction tra : transactions) {
            customerTransactionCount.put(
                tra.customerName, 
                customerTransactionCount.getOrDefault(tra.customerName, 0) + 1
            );
        }

        System.out.println("\nCustomer with the highest number of transactions.");
        int high = Integer.MIN_VALUE;
        String name = "";
        for (Map.Entry<String, Integer> entry : customerTransactionCount.entrySet()) {
            if (entry.getValue() > high) {
                high = entry.getValue();
                name = entry.getKey();
            }
        }
        System.out.println(name + " : " + high);
        

        // 15. Find the top 3 customers by total transaction amount.
        HashMap<String, Double> customerTotalAmount = new HashMap<>();
        HashMap<String, Integer> customerCount = new HashMap<>();

        for (Transaction tra : transactions) {
            
            customerTotalAmount.put(
                tra.customerName, 
                customerTotalAmount.getOrDefault(tra.customerName, 0.0) + tra.amount    
            );

            customerCount.put(
                tra.customerName, 
                customerCount.getOrDefault(tra.customerName, 0) + 1
            );
        }

        ArrayList<Map.Entry<String, Double>> customerList = new ArrayList<>(customerTotalAmount.entrySet());

        customerList.sort(new Comparator<Map.Entry<String, Double>>() {
            @Override
            public int compare(Entry<String, Double> t1, Entry<String, Double> t2) {
                return Double.compare(t2.getValue(), t1.getValue());
            }
        });

        System.out.println("\nTop 3 customers by total transaction amount:");

        for (int i = 0; i < 3 && i < customerList.size(); i++) {
            System.out.println(
                customerList.get(i).getKey() + " : " +
                customerList.get(i).getValue()    
            );
        }
        // System.out.println("\nTop 3 customers by total transaction amount.");
        // int counts = 0;

        // double totalTransactionAmount = Double.MIN_VALUE;
        // String totalTransactionAmountName = "";
        // for (Map.Entry<String, Double> entry : customerTotalAmount.entrySet()) {
        //     if (counts < 3) {
        //         if (entry.getValue() > totalTransactionAmount) {
        //             totalTransactionAmount = entry.getValue();
        //             totalTransactionAmountName = entry.getKey();
        //         }
        //         System.out.println(totalTransactionAmountName + " : " + totalTransactionAmount);
        //     }
        //     counts++;
        // }
        

        // 16	Display only Deposit transactions
        System.out.println("\nDisplay only Deposit transactions");
        for (Transaction tra : transactions) {
            if (tra.transactionType.equals("Deposit")) {
                System.out.println(tra);
            }
        }

        
        // 17	Display only Withdrawal transactions
        System.out.println("\nDisplay only Withdrawal transactions");
        for (Transaction tra : transactions) {
            if (tra.transactionType.equals("Withdrawal")) {
                System.out.println(tra);
            }
        }
        
        
        // 18	Find total number of transactions
        System.out.println("\nTotal number of transactions : " + transactions.size());

        
        // 19	Find the lowest transaction
        double lowestTransaction = Double.MAX_VALUE;
        String lowestTransactionCustomer = "";

        for (Transaction tra : transactions) {
            if (tra.amount < lowestTransaction) {
                lowestTransaction = tra.amount;
                lowestTransactionCustomer = tra.customerName;
            }
        }
        System.out.println("\nLowest transaction: "
                + lowestTransactionCustomer + " (" + lowestTransaction + ")"
        );


        // double lowerTra = Double.MAX_VALUE;
        // String lowerTraName = "";
        // for (Map.Entry<String, Double> entry : nameTransaction.entrySet()) {
        //     if (entry.getValue() < lowerTra) {
        //         lowerTra = entry.getValue();
        //         lowerTraName = entry.getKey();
        //     }
        // }
        // System.out.println("\nLowest transaction " + lowerTraName + " : (" + lowerTra + ").");
        

        // 20	Count transactions branch-wise using HashMap
        HashMap<String, Integer> traBranchWise = new HashMap<>();
        for (Transaction tra : transactions) {
            traBranchWise.put(
                tra.branch, 
                traBranchWise.getOrDefault(tra.branch, 0) + 1
            );
        }

        System.out.println("\nBranch-wise transaction count:");
        for (Map.Entry<String, Integer> entry : traBranchWise.entrySet()) {
            System.out.println(entry.getKey() + " : " + entry.getValue());
        }
        

        // 21	Calculate total deposit amount branch-wise
        HashMap<String, Double> totalDepositAmt = new HashMap<>();
        for (Transaction tra : transactions) {
            if (tra.transactionType.equals("Deposit")) {
                totalDepositAmt.put(
                    tra.branch, 
                    totalDepositAmt.getOrDefault(tra.branch, 0.0) + tra.amount
                );
            }
        }

        System.out.println("\nBranch-wise total deposit amount:");
        for (Map.Entry<String, Double> entry : totalDepositAmt.entrySet()) {
            System.out.println(entry.getKey() + " : " + entry.getValue());
        }
        

        // 22	Calculate total withdrawal amount branch-wise
        HashMap<String, Double> totalWithdrawalAmt = new HashMap<>();
        for (Transaction tra : transactions) {
            if (tra.transactionType.equals("Withdrawal")) {
                totalWithdrawalAmt.put(
                    tra.branch, 
                    totalWithdrawalAmt.getOrDefault(tra.branch, 0.0) + tra.amount
                );
            }
        }

        System.out.println("\nBranch-wise total withdrawal amount:");
        for (Map.Entry<String, Double> entry : totalWithdrawalAmt.entrySet()) {
            System.out.println(entry.getKey() + " : " + entry.getValue());
        }
        

        // 23	Find customers who performed both Deposit and Withdrawal
        HashMap<String, HashSet<String>> customerTransactions = new HashMap<>();
        for (Transaction tra : transactions) {
            
            customerTransactions.putIfAbsent(tra.customerName, new HashSet<>());
            
            customerTransactions.get(tra.customerName).add(tra.transactionType);
        }

        System.out.println("\nCustomers who performed both Deposit and Withdrawal:");

        for (Map.Entry<String, HashSet<String>> entry : customerTransactions.entrySet()) {
            if (entry.getValue().contains("Deposit") && entry.getValue().contains("Withdrawal")) {
                System.out.println(entry.getKey());
            }
        }

        // for (Transaction tra : transactions) {
        //     if (tra.transactionType.equals("Deposit") && tra.transactionType.equals("Withdrawal")) {
        //         System.out.println(tra);
        //     }
        // }
        
        
        // 24	Find top 3 customers by total deposit amount
        HashMap<String, Double> customerDepositAmount = new HashMap<>();

        for (Transaction tra : transactions) {
            if (tra.transactionType.equals("Deposit")) {
                customerDepositAmount.put(
                    tra.customerName, 
                    customerDepositAmount.getOrDefault(tra.customerName, 0.0) + tra.amount
                );
            }
        }

        ArrayList<Map.Entry<String, Double>> customerDepList =
                new ArrayList<>(customerDepositAmount.entrySet());

        customerDepList.sort(new Comparator<Map.Entry<String, Double>>() {
            @Override
            public int compare(Map.Entry<String, Double> e1, Map.Entry<String, Double> e2) {
                return Double.compare(e2.getValue(), e1.getValue());
            }
        });

        System.out.println("\nTop 3 customers by total deposit amount:");
        for (int i = 0; i < 3 && i < customerDepList.size(); i++) {
            System.out.println(
                customerDepList.get(i).getKey() + " : " +
                customerDepList.get(i).getValue()
            );
        }

        
        // 25	Calculate net transaction amount branch-wise
        HashMap<String, Double> branchNetAmount = new HashMap<>();

        double netTransactionAmount = 0;
        
        for (Transaction tra : transactions) {
            if (tra.transactionType.equals("Deposit")) {
                branchNetAmount.put(
                    tra.branch, 
                    branchNetAmount.getOrDefault(tra.branch, 0.0) + tra.amount
                );
            } else if (tra.transactionType.equals("Withdrawal")) {
                branchNetAmount.put(
                    tra.branch, 
                    branchNetAmount.getOrDefault(tra.branch, 0.0) - tra.amount
                );
            }
        }
        
        System.out.println("\nBranch-wise net transaction amount:");

        for (Map.Entry<String, Double> entry : branchNetAmount.entrySet()) {
            System.out.println(entry.getKey() + " : " + entry.getValue());
        }


        
        // 26	Display customers whose total withdrawals exceed ₹5,000
        HashMap<String, Double> customerWithdrawals = new HashMap<>();

        for (Transaction tra : transactions) {
            if (tra.transactionType.equals("Withdrawal")) {
                customerWithdrawals.put(
                    tra.customerName, 
                    customerWithdrawals.getOrDefault(tra.customerName, 0.0) + tra.amount
                );
            }
        }

        System.out.println("\nDisplay customers whose total withdrawals exceed ₹5,000");
        for (Map.Entry<String, Double> entry : customerWithdrawals.entrySet()) {
            if (entry.getValue() > 5000) {
                System.out.println(entry.getKey() + " : " + entry.getValue());
            }
        }

    

    }
}
