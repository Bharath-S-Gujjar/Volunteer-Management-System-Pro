import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;
import java.util.List;

/**
 * Handles reading and writing volunteer data to volunteers.dat using Java Serialization.
 */
public class FileHandler {

    private static final String DATA_FILE = "volunteers.dat";

    private FileHandler() {
        // Utility class - prevent instantiation
    }

    /**
     * Loads the list of volunteers from the serialized data file.
     * Returns an empty list if the file does not exist or cannot be read.
     */
    @SuppressWarnings("unchecked")
    public static List<Volunteer> loadVolunteers() {
        File file = new File(DATA_FILE);
        if (!file.exists()) {
            return new ArrayList<>();
        }

        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(file))) {
            Object data = ois.readObject();
            if (data instanceof List) {
                return (List<Volunteer>) data;
            }
        } catch (Exception e) {
            System.err.println("Error loading volunteers: " + e.getMessage());
        }

        return new ArrayList<>();
    }

    /**
     * Saves the current list of volunteers to the serialized data file.
     */
    public static boolean saveVolunteers(List<Volunteer> volunteers) {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(DATA_FILE))) {
            oos.writeObject(volunteers);
            return true;
        } catch (Exception e) {
            System.err.println("Error saving volunteers: " + e.getMessage());
            return false;
        }
    }
}
