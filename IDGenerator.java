import java.util.UUID;

public class IDGenerator {
    public static String generateAccountNo() {
        return "AC" + UUID.randomUUID().toString().substring(0, 8).toUpperCase();
    }
}
