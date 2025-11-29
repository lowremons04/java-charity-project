package charityProject.EventManagementPackage;

/**
 *
 * @author Kevin Lo Yung Khang 24WMR09192
 */

public class Event_Volunteer {
    private int eventId;
    private int volunteerId;

    // No-argument constructor
    public Event_Volunteer() {
        this.eventId = 0;
        this.volunteerId = 0;
    }

    // Parameterized constructor
    public Event_Volunteer(int eventId, int volunteerId) {
        this.eventId = eventId;
        this.volunteerId = volunteerId;
    }

    // Getter and Setter for eventId
    public int getEventId() {
        return eventId;
    }

    public void setEventId(int eventId) {
        this.eventId = eventId;
    }

    // Getter and Setter for volunteerId
    public int getVolunteerId() {
        return volunteerId;
    }

    public void setVolunteerId(int volunteerId) {
        this.volunteerId = volunteerId;
    }

    @Override
    public String toString() {
        return "\nEvent ID: " + getEventId()
                + "\nVolunteer ID: " + getVolunteerId();
    }
}
