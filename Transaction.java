import java.io.Serializable;
import java.time.LocalDateTime;

public class Transaction implements Serializable {
    private String from;
    private String to;
    private double amount;
    private LocalDateTime date;

    public Transaction(String from, String to, double amount) {
        this.from = from;
        this.to = to;
        this.amount = amount;
        this.date = LocalDateTime.now();
    }

    // ✅ Add these getter methods below
    public String getFrom() { return from; }
    public String getTo() { return to; }
    public double getAmount() { return amount; }
    public LocalDateTime getDate() { return date; }

    @Override
    public String toString() {
        return date + " - From: " + from + " To: " + to + " ₹" + amount;
    }
}
