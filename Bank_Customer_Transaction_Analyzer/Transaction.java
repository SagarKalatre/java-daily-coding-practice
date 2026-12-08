// package Bank_Customer_Transaction_Analyzer;

public class Transaction {
    int transactionId;
    String customerName;
    String accountType;
    String transactionType;
    double amount;

    public Transaction(int transactionId, String customerName, String accountType, String transactionType,
            double amount) {
        this.transactionId = transactionId;
        this.customerName = customerName;
        this.accountType = accountType;
        this.transactionType = transactionType;
        this.amount = amount;
    }

    @Override
    public String toString() {
        return transactionId + " | " + customerName + " | "
                + accountType + " | " + transactionType + " | "
                + amount;
    }

}
