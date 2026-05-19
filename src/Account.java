
import java.io.Serializable;

public class Account implements Serializable {

    private String accountNumber;
    private String fullName;
    private String fatherName;
    private String mobile;
    private String address;
    private String aadhaar;
    private String accountType;
    private double balance;
    private String pin;

    public Account(String accountNumber, String fullName, String fatherName,
                   String mobile, String address, String aadhaar,
                   String accountType, double balance, String pin) {

        this.accountNumber = accountNumber;
        this.fullName = fullName;
        this.fatherName = fatherName;
        this.mobile = mobile;
        this.address = address;
        this.aadhaar = aadhaar;
        this.accountType = accountType;
        this.balance = balance;
        this.pin = pin;
    }

    public String getAccountNumber() { return accountNumber; }
    public String getFullName() { return fullName; }
    public String getFatherName() { return fatherName; }
    public String getMobile() { return mobile; }
    public String getAddress() { return address; }
    public String getAadhaar() { return aadhaar; }
    public String getAccountType() { return accountType; }
    public double getBalance() { return balance; }
    public String getPin() { return pin; }

    public void setBalance(double balance) {
        this.balance = balance;
    }

    public void setPin(String pin) {
        this.pin = pin;
    }

    @Override
    public String toString() {
        return accountNumber + "," + fullName + "," + fatherName + "," +
                mobile + "," + address + "," + aadhaar + "," +
                accountType + "," + balance + "," + pin;
    }
}
