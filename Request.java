import java.io.Serializable;

public class Request implements Serializable {
    private String userId;
    private String type;
    private double amount;

    public Request(String userId, String type, double amount) {
        this.userId = userId;
        this.type = type;
        this.amount = amount;
    }

    public String toString() {
        return type + " request of ₹" + amount + " for " + userId;
    }
}
