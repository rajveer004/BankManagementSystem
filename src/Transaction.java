
public class Transaction {

    private String accountNumber;
    private String type;
    private double amount;
    private String date;

    public Transaction(String accountNumber, String type, double amount, String date) {
        this.accountNumber = accountNumber;
        this.type = type;
        this.amount = amount;
        this.date = date;
    }

    @Override
    public String toString() {
        return accountNumber + "," + type + "," + amount + "," + date;
    }
}
