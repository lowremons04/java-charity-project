package charityProject.EventManagementPackage;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

/**
 *
 * @author Kevin Lo Yung Khang 24WMR09192
 */

public class Event {

    private int eventId;
    private String eventName;
    private String eventDate;
    private String eventLocation;

    // No-argument constructor
    public Event() {
        this.eventId = 0; // or some default value
        this.eventName = "";
        this.eventDate = "";
        this.eventLocation = "";
    }
    
    // Constructor
    public Event(int eventId, String eventName, String eventDate, String eventLocation) {
        this.eventId = eventId;
        this.eventName = eventName;
        this.eventDate = eventDate;
        this.eventLocation = eventLocation;
    }

    // Getter and Setter for eventId
    public int getEventId() {
        return eventId;
    }

    public void setEventId(int eventId) {
        this.eventId = eventId;
    }

    // Getter and Setter for eventName
    public String getEventName() {
        return eventName;
    }

    public void setEventName(String eventName) {
        this.eventName = eventName;
    }

    // Getter and Setter for eventDate
    public String getEventDate() {
        return eventDate;
    }

    public boolean setEventDate(String eventDate) {
        if (isValidDate(eventDate)) {
            this.eventDate = eventDate;
            return true;
        } else {
            this.eventDate = "";
            return false;
        }
    }
    
    private boolean isValidDate(String dateStr) {
        SimpleDateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy");
        dateFormat.setLenient(false);
        try {
            Date date = dateFormat.parse(dateStr);
            return dateFormat.format(date).equals(dateStr);
        } catch (ParseException e) {
            return false;
        }
    }

    // Getter and Setter for eventLocation
    public String getEventLocation() {
        return eventLocation;
    }

    public void setEventLocation(String eventLocation) {
        this.eventLocation = eventLocation;
    }

    @Override
    public String toString() {
        return "\nEvent ID: " + getEventId()
                + "\nEvent Name: " + getEventName()
                + "\nEvent Date: " + getEventDate()
                + "\nEvent Location: " + getEventLocation();
    }

}