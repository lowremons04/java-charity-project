package charityProject.EventManagementPackage;

/**
 *
 * @author Kevin Lo Yung Khang 24WMR09192
 */

public class Volunteer {
    private int volunteerId;
    private String volunteerName;

    // No-argument constructor
    public Volunteer() {
        this.volunteerId = 0;
        this.volunteerName = "";
    }

    // Parameterized constructor
    public Volunteer(int volunteerId, String volunteerName) {
        this.volunteerId = volunteerId;
        this.volunteerName = volunteerName;
    }

    // Getter and Setter for volunteerId
    public int getVolunteerId() {
        return volunteerId;
    }

    public void setVolunteerId(int volunteerId) {
        this.volunteerId = volunteerId;
    }

    // Getter and Setter for volunteerName
    public String getVolunteerName() {
        return volunteerName;
    }

    public void setVolunteerName(String volunteerName) {
        this.volunteerName = volunteerName;
    }


    @Override
    public String toString() {
        return "\nVolunteer ID: " + getVolunteerId()
                + "\nVolunteer Name: " + getVolunteerName();
    }
}
