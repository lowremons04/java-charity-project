package charityProject.VolunteerManagementPackage;
//Author: DANIEL TAY YI FUNG 24WMR09174
import charityProject.ADT.LinkedStack;

public class Volunteer {

    private int volunteerId;
    private String name;
    private String phoneNumber;
    private String email;
    private LinkedStack<Events> events;

    // default constructor
    public Volunteer() {
        this.volunteerId = 0;
        this.name = "";
        this.phoneNumber = "";
        this.email = "";
        this.events = new LinkedStack<>();
    }

    // specified constructor
    public Volunteer(int volunteerId, String name, String phoneNumber, String email, LinkedStack<Events> events) {
        this.volunteerId = volunteerId;
        this.name = name;
        this.phoneNumber = phoneNumber;
        this.email = email;
        this.events = new LinkedStack<>();
    }

    public enum Events {
        COMMUNITY_SERVICE_EVENTS("Community Service Events"),
        FUNDRAISING_EVENTS("Fundraising Events"),
        EDUCATIONAL_PROGRAMS("Educational Programs"),
        DISASTER_RELIEF("Disaster Relief"),
        HEALTH_AND_WELLNESS_INITIATIVES("Health and Wellness Intiatives"),
        CULTURAL_AND_ARTS_EVENTS("Cultural and Arts Events"),
        SPORTS_AND_RECREATION_EVENTS("Sports and Recreation Events"),
        ENVIRONMENTAL_CONSERVATION_EVENTS("Environmental Conservation Events"),
        SOCIAL_AND_ADVOCACY_EVENTS("Social and Advocacy Events"),
        HOLIDAY_OR_SEASONAL_EVENTS("Holiday or Seasonal Events"),
        VOLUNTEER_TRAINING_AND_ORIENTATION("Volunteer Training and Orientation"),
        ANIMAL_CARE_EVENTS("Animal Care Events");

        private final String displayEvents;

        Events(String displayEvents) {
            this.displayEvents = displayEvents;
        }

        public String getEventNames() {
            return displayEvents;
        }

        @Override
        public String toString() {
            return displayEvents;
        }
    }

    // -------------------------- SETTERS ----------------------------------------
    public void setVolunteerId(int volunteerId) {
        this.volunteerId = volunteerId;
    }

    public void setName(String name) {
        this.name = name;
    }

    public boolean setPhoneNumber(String phoneNumber) {
        String phoneRegEx = "^01[0-9]{8,9}$";

        if (phoneNumber.matches(phoneRegEx)) {
            this.phoneNumber = phoneNumber;
            return true;
        }

        return false;
    }

    public boolean setEmail(String email) {
        String emailRegEx = "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$";

        if (email.matches(emailRegEx)) {
            this.email = email;
            return true;
        }

        return false;
    }

    public void setEvents(LinkedStack<Events> events) {
        this.events = events;
    }

    // ----------------------------------- GETTERS -----------------------------------
    public int getVolunteerId() {
        return volunteerId;
    }

    public String getName() {
        return name;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public String getEmail() {
        return email;
    }

    public LinkedStack<Events> getAllEvents() {
        return events;
    }

    public String getEventNames() {
        StringBuilder eventNames = new StringBuilder();
        LinkedStack<Events> tempStack = new LinkedStack<>();

        while (!events.isEmpty()) {
            Events event = events.pop();
            if (eventNames.length() > 0) {
                eventNames.append(", ");
            }
            eventNames.append(event.getEventNames()); // Collect event name
            tempStack.push(event); // Restore the original stack
        }

        // Restore the original stack
        while (!tempStack.isEmpty()) {
            events.push(tempStack.pop());
        }

        return eventNames.toString();
    }

    public void assignEvent(Events event) {
        // temporary stack to hold elements while checking for uniqueness
        LinkedStack<Events> tempStack = new LinkedStack<>();
        boolean isDuplicate = false;

        // check if the event already exists in the stack
        while (!events.isEmpty()) {
            Events currentEvent = events.pop();
            if (currentEvent.equals(event)) {
                isDuplicate = true;
            }
            tempStack.push(currentEvent);
        }

        // restore the original stack
        while (!tempStack.isEmpty()) {
            events.push(tempStack.pop());
        }

        // only add the event if it is not a duplicate
        if (!isDuplicate) {
            events.push(event);
        }
    }

    // check if the volunteer is assigned to a specific event
    public boolean isAssignedToEvent(Events event) {
        LinkedStack<Events> tempStack = new LinkedStack<>();
        boolean found = false;

        while (!events.isEmpty()) {
            Events currentEvent = events.pop();
            if (currentEvent.equals(event)) {
                found = true;
            }
            tempStack.push(currentEvent);
        }

        while (!tempStack.isEmpty()) {
            events.push(tempStack.pop());
        }

        return found;
    }

    @Override
    public String toString() {
        return "Volunteer ID: " + volunteerId
                + ", Name: " + name
                + ", Phone: " + phoneNumber
                + ", Email: " + email
                + ", Events: " + getEventNames();
    }
}
