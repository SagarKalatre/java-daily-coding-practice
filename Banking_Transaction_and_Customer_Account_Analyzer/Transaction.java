// package Banking_Transaction_and_Customer_Account_Analyzer;

public class Transaction {
    int transactionId;
    String customerName;
    String accountType;
    String transactionType; // Deposit or Withdrawal
    double amount;
    String branch;

    public Transaction(int transactionId, String customerName, String accountType, String transactionType,
            double amount, String branch) {
        this.transactionId = transactionId;
        this.customerName = customerName;
        this.accountType = accountType;
        this.transactionType = transactionType;
        this.amount = amount;
        this.branch = branch;
    }

    @Override
    public String toString() {
        return "Transaction [transactionId=" + transactionId + ", customerName=" + customerName + ", accountType="
                + accountType + ", transactionType=" + transactionType + ", amount=" + amount + ", branch=" + branch
                + "]";
    }
}