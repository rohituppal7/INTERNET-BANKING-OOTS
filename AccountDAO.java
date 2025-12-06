import java.util.*;

public class AccountDAO {
    private Map<String, Account> accounts;

    public AccountDAO() {
        accounts = Storage.load("accounts.db");
    }

    public Account createAccount(String userId) {
        Account acc = new Account(userId, IDGenerator.generateAccountNo(), 5000);
        accounts.put(userId, acc);
        Storage.save("accounts.db", accounts);
        return acc;
    }

    public Account getAccount(String userId) {
        return accounts.get(userId);
    }

    public boolean transfer(String fromUser, String toUser, double amt) {
        Account from = accounts.get(fromUser);
        Account to = accounts.get(toUser);
        if (from == null || to == null || from.getBalance() < amt) return false;
        from.setBalance(from.getBalance() - amt);
        to.setBalance(to.getBalance() + amt);
        Storage.save("accounts.db", accounts);
        return true;
    }

    public boolean deduct(String userId, double amt) {
        Account acc = accounts.get(userId);
        if (acc == null || acc.getBalance() < amt) return false;
        acc.setBalance(acc.getBalance() - amt);
        Storage.save("accounts.db", accounts);
        return true;
    }
}
