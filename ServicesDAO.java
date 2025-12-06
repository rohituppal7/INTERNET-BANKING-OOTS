import java.util.*;

public class ServicesDAO {
    private Map<String, List<String>> requests;

    public ServicesDAO() {
        requests = Storage.load("requests.db");
    }

    public void addInvestment(String userId, String type, double amt) {
        addRequest(userId, "Invested ₹" + amt + " in " + type);
    }

    public void addLoanRequest(String userId, double amt) {
        addRequest(userId, "Loan request of ₹" + amt);
    }

    public void addCardRequest(String userId) {
        addRequest(userId, "New Debit Card Requested");
    }

    private void addRequest(String userId, String req) {
        requests.computeIfAbsent(userId, k -> new ArrayList<>()).add(req);
        Storage.save("requests.db", requests);
    }

    public List<String> getRequests(String userId) {
        return requests.getOrDefault(userId, new ArrayList<>());
    }
}
