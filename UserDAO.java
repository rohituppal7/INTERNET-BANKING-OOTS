import java.util.*;

public class UserDAO {
    private Map<String, User> users;

    public UserDAO() {
        users = Storage.load("users.db");
    }

    public boolean register(User user) {
        if (users.containsKey(user.getUserId())) return false;
        users.put(user.getUserId(), user);
        Storage.save("users.db", users);
        return true;
    }

    public User login(String userId, String password) {
        User u = users.get(userId);
        if (u != null && u.getPassword().equals(password)) return u;
        return null;
    }
}
