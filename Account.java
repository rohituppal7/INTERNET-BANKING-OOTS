import java.io.Serializable;

public class Account implements Serializable {
    private String userId;
    private String accountNo;
    private double balance;

    public Account(String userId, String accountNo, double balance) {
        this.userId = userId;
        this.accountNo = accountNo;
        this.balance = balance;
    }

    public String getUserId() { return userId; }
    public String getAccountNo() { return accountNo; }
    public double getBalance() { return balance; }
    public void setBalance(double balance) { this.balance = balance; }
}
