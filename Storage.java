import java.io.*;
import java.util.*;

public class Storage {
    // Save data to file
    public static <T> void save(String file, Map<String, T> data) {
        try {
            File dir = new File("data");
            if (!dir.exists()) {
                dir.mkdirs(); // ✅ auto-create data folder
            }

            try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream("data/" + file))) {
                oos.writeObject(data);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Load data from file
    @SuppressWarnings("unchecked")
    public static <T> Map<String, T> load(String file) {
        try {
            File dir = new File("data");
            if (!dir.exists()) {
                dir.mkdirs(); // ✅ create on first run
            }

            File dataFile = new File("data/" + file);
            if (!dataFile.exists()) {
                return new HashMap<>(); // no file yet
            }

            try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(dataFile))) {
                return (Map<String, T>) ois.readObject();
            }
        } catch (Exception e) {
            return new HashMap<>();
        }
    }
}
