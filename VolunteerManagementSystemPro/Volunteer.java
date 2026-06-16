import java.io.Serializable;

/**
 * Represents a volunteer in the NayePankh Foundation system.
 * Implements Serializable for persistence via Java Serialization.
 */
public class Volunteer implements Serializable {

    private static final long serialVersionUID = 1L;

    private String volunteerId;
    private String name;
    private String email;
    private String phone;
    private String interest;
    private String availability;

    public Volunteer() {
    }

    public Volunteer(String volunteerId, String name, String email, String phone,
                     String interest, String availability) {
        this.volunteerId = volunteerId;
        this.name = name;
        this.email = email;
        this.phone = phone;
        this.interest = interest;
        this.availability = availability;
    }

    public String getVolunteerId() {
        return volunteerId;
    }

    public void setVolunteerId(String volunteerId) {
        this.volunteerId = volunteerId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getInterest() {
        return interest;
    }

    public void setInterest(String interest) {
        this.interest = interest;
    }

    public String getAvailability() {
        return availability;
    }

    public void setAvailability(String availability) {
        this.availability = availability;
    }

    @Override
    public String toString() {
        return volunteerId + " - " + name;
    }
}
