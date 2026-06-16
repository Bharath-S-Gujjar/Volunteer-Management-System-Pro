import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * Central manager for volunteer CRUD operations and ID generation.
 * Loads data on startup and persists changes through FileHandler.
 */
public class VolunteerManager {

    private static VolunteerManager instance;

    private final List<Volunteer> volunteers;

    private VolunteerManager() {
        volunteers = FileHandler.loadVolunteers();
    }

    public static synchronized VolunteerManager getInstance() {
        if (instance == null) {
            instance = new VolunteerManager();
        }
        return instance;
    }

    /**
     * Generates the next volunteer ID in the format NP001, NP002, etc.
     */
    public String generateNextVolunteerId() {
        int maxNumber = 0;

        for (Volunteer volunteer : volunteers) {
            String id = volunteer.getVolunteerId();
            if (id != null && id.startsWith("NP") && id.length() > 2) {
                try {
                    int number = Integer.parseInt(id.substring(2));
                    maxNumber = Math.max(maxNumber, number);
                } catch (NumberFormatException ignored) {
                    // Skip IDs that do not follow the expected format
                }
            }
        }

        return String.format("NP%03d", maxNumber + 1);
    }

    public List<Volunteer> getAllVolunteers() {
        return new ArrayList<>(volunteers);
    }

    public boolean addVolunteer(Volunteer volunteer) {
        volunteers.add(volunteer);
        return FileHandler.saveVolunteers(volunteers);
    }

    public boolean deleteVolunteer(String volunteerId) {
        boolean removed = volunteers.removeIf(v -> v.getVolunteerId().equals(volunteerId));
        if (removed) {
            return FileHandler.saveVolunteers(volunteers);
        }
        return false;
    }

    /**
     * Searches volunteers by ID (exact match, case-insensitive).
     */
    public List<Volunteer> searchById(String volunteerId) {
        if (volunteerId == null || volunteerId.trim().isEmpty()) {
            return new ArrayList<>();
        }

        String query = volunteerId.trim().toLowerCase();
        return volunteers.stream()
                .filter(v -> v.getVolunteerId() != null
                        && v.getVolunteerId().toLowerCase().equals(query))
                .collect(Collectors.toList());
    }

    /**
     * Searches volunteers by name (partial match, case-insensitive).
     */
    public List<Volunteer> searchByName(String name) {
        if (name == null || name.trim().isEmpty()) {
            return new ArrayList<>();
        }

        String query = name.trim().toLowerCase();
        return volunteers.stream()
                .filter(v -> v.getName() != null
                        && v.getName().toLowerCase().contains(query))
                .collect(Collectors.toList());
    }

    public int getTotalVolunteerCount() {
        return volunteers.size();
    }

    /**
     * Groups volunteers by their area of interest for reporting.
     */
    public Map<String, Integer> getVolunteersByInterest() {
        Map<String, Integer> counts = new LinkedHashMap<>();

        for (Volunteer volunteer : volunteers) {
            String interest = volunteer.getInterest();
            if (interest == null || interest.trim().isEmpty()) {
                interest = "Unspecified";
            }
            counts.put(interest, counts.getOrDefault(interest, 0) + 1);
        }

        return counts;
    }
}
