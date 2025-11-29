package charityProject.EventManagementPackage;

import charityProject.EventManagementPackage.Event;
import charityProject.EventManagementPackage.Volunteer;
import charityProject.EventManagementPackage.Event_Volunteer;
import charityProject.ADT.LinkedStack;

/**
 *
 * @author Kevin Lo Yung Khang 24WMR09192
 */
public class EventManagement {

    private final LinkedStack<Event> eventList = new LinkedStack<>();
    private final LinkedStack<Volunteer> volunteerList = new LinkedStack<>();
    private final LinkedStack<Event_Volunteer> event_volunteerList = new LinkedStack<>();
    private int currentEventId = 0;
    private int currentVolunteerId = 0;

    public String addEvent(Event event) {
        event.setEventId(newEventId());
        eventList.push(event);
        return "\nEvent added successfully." + eventList.peek().toString();
    }

    public String removeEvent(int eventId) {
        LinkedStack<Event> tempLinkedStack = new LinkedStack<>();
        String removedEvent = "\nEvent not found."; //default message if Event not found

        while (!eventList.isEmpty()) {
            Event event = eventList.pop();
            if (event.getEventId() == eventId) {
                removedEvent = event.getEventName();
                break; // Exit loop once the Event is found and removed
            }
            tempLinkedStack.push(event); // Move other Events to temp stack
        }

        while (!tempLinkedStack.isEmpty()) {
            eventList.push(tempLinkedStack.pop());
        }

        return removedEvent;
    }

    public String searchEvent(int eventId) {
        LinkedStack<Event> tempLinkedStack = new LinkedStack<>();
        String result = "\nEvent not found."; // Default message if Event not found

        // Traverse eventList to find the event with the specified eventId
        while (!eventList.isEmpty()) {
            Event event = eventList.pop();
            if (event.getEventId() == eventId) {
                result = String.format("\nEvent Found: \nEvent ID: %d \n Event Name: %s \nEvent Date: %s \nEvent Location: %s",
                        event.getEventId(),
                        event.getEventName(),
                        event.getEventDate(),
                        event.getEventLocation());
                tempLinkedStack.push(event); // Push the found event to the temp stack
                break; // Exit loop once the Event is found
            }
            tempLinkedStack.push(event); // Push other events to the temp stack
        }

        // Restore the original stack order
        while (!tempLinkedStack.isEmpty()) {
            eventList.push(tempLinkedStack.pop());
        }

        return result;
    }

    public String updateEvent(int eventId, Event newEventDetails) {
        LinkedStack<Event> tempLinkedStack = new LinkedStack<>();
        String result = "\nEvent not found."; // Default message

        // Traverse EventList to find and update the event
        while (!eventList.isEmpty()) {
            Event existingEvent = eventList.pop();

            if (existingEvent.getEventId() == eventId) {
                // Update the existing event with the new details
                existingEvent.setEventName(newEventDetails.getEventName());
                existingEvent.setEventDate(newEventDetails.getEventDate()); // Update event date
                existingEvent.setEventLocation(newEventDetails.getEventLocation());

                result = "\nEvent details of " + existingEvent.getEventName() + " have been updated.";
                // Push the updated event to the temp stack
                tempLinkedStack.push(existingEvent);
                break; // Exit loop once the Event is found and updated
            }

            // Push other events to the temp stack
            tempLinkedStack.push(existingEvent);
        }

        // Restore the original stack order with the updated event
        while (!tempLinkedStack.isEmpty()) {
            eventList.push(tempLinkedStack.pop());
        }

        return result;
    }

    public String getEventList() {
        LinkedStack<Event> tempLinkedStack = new LinkedStack<>();
        StringBuilder eventListStr = new StringBuilder();

        // Header of the table
        eventListStr.append(String.format("\n%-10s %-20s %-15s %-20s%n",
                "Event ID", "Event Name", "Event Date", "Event Location"));
        eventListStr.append(String.format("%-10s %-20s %-15s %-20s%n",
                "--------", "----------", "----------", "---------------"));

        // Process stack and build the string
        while (!eventList.isEmpty()) {
            Event event = eventList.pop();
            eventListStr.append(String.format("%-10d %-20s %-15s %-20s%n",
                    event.getEventId(),
                    event.getEventName(),
                    event.getEventDate(),
                    event.getEventLocation()));
            tempLinkedStack.push(event);
        }

        // Restore the original stack order
        while (!tempLinkedStack.isEmpty()) {
            eventList.push(tempLinkedStack.pop());
        }
        return eventListStr.toString();
    }

    private int newEventId() {
        currentEventId++;
        return currentEventId;
    }

    public Event findEventById(int eventId) {
        LinkedStack<Event> tempLinkedStack = new LinkedStack<>();
        Event foundEvent = null;

        while (!eventList.isEmpty()) {
            Event existingEvent = eventList.pop();
            if (existingEvent.getEventId() == eventId) {
                foundEvent = existingEvent;
            }
            tempLinkedStack.push(existingEvent);
        }

        // Restore the original stack order
        while (!tempLinkedStack.isEmpty()) {
            eventList.push(tempLinkedStack.pop());
        }

        return foundEvent;
    }

    public String addVolunteer(Volunteer volunteer) {
        volunteer.setVolunteerId(newVolunteerId());
        volunteerList.push(volunteer);
        return "\nVolunteer added successfully.\n" + volunteerList.peek().toString();
    }

    private int newVolunteerId() {
        currentVolunteerId++;
        return currentVolunteerId;
    }

    public void addEventToVolunteer(int eventId, int volunteerId) {
        Event_Volunteer event_volunteer = new Event_Volunteer(eventId, volunteerId);
        event_volunteerList.push(event_volunteer);
    }

    public String getEventListByVolunteer(int volunteerId) {
        LinkedStack<Event_Volunteer> tempLinkedStack = new LinkedStack<>();
        StringBuilder eventListStr = new StringBuilder();

        // Header of the table
        eventListStr.append(String.format("%-10s %-20s %-15s %-20s%n",
                "Event ID", "Event Name", "Event Date", "Event Location"));
        eventListStr.append(String.format("%-10s %-20s %-15s %-20s%n",
                "--------", "----------", "----------", "---------------"));

        // Process event_volunteerList to find all events for the given volunteer
        while (!event_volunteerList.isEmpty()) {
            Event_Volunteer eventVolunteer = event_volunteerList.pop();
            if (eventVolunteer.getVolunteerId() == volunteerId) {
                // Find and format the event associated with this volunteer
                Event event = findEventById(eventVolunteer.getEventId());
                if (event != null) {
                    eventListStr.append(String.format("%-10d %-20s %-15s %-20s%n",
                            event.getEventId(),
                            event.getEventName(),
                            event.getEventDate(),
                            event.getEventLocation()));
                }
            }
            tempLinkedStack.push(eventVolunteer);
        }

        // Restore the original event_volunteerList order
        while (!tempLinkedStack.isEmpty()) {
            event_volunteerList.push(tempLinkedStack.pop());
        }

        return eventListStr.toString();
    }

    public String removeEventOfVolunteer(int volunteerId, int eventId) {
        LinkedStack<Event_Volunteer> tempLinkedStack = new LinkedStack<>();
        String result = "\nNo matching event-volunteer relationship found."; // Default message

        // Traverse the event_volunteerList to find and remove the event-volunteer relationship
        while (!event_volunteerList.isEmpty()) {
            Event_Volunteer eventVolunteer = event_volunteerList.pop();

            if (eventVolunteer.getVolunteerId() == volunteerId && eventVolunteer.getEventId() == eventId) {
                result = "\nRemoved event ID " + eventId + " from volunteer ID " + volunteerId;
                break; // Exit loop once the Event-Volunteer relationship is found and removed
            }

            // Push other event-volunteer relationships to the temp stack
            tempLinkedStack.push(eventVolunteer);
        }

        // Restore the original event_volunteerList order
        while (!tempLinkedStack.isEmpty()) {
            event_volunteerList.push(tempLinkedStack.pop());
        }

        return result;
    }

    public String generateSummaryReport() {
        LinkedStack<Event> tempEventStack = new LinkedStack<>();
        LinkedStack<Volunteer> tempVolunteerStack = new LinkedStack<>();
        LinkedStack<Event_Volunteer> tempEventVolunteerStack = new LinkedStack<>();
        StringBuilder reportBuilder = new StringBuilder();

        // Count Events
        int eventCount = 0;
        while (!eventList.isEmpty()) {
            tempEventStack.push(eventList.pop());
            eventCount++;
        }
        while (!tempEventStack.isEmpty()) {
            eventList.push(tempEventStack.pop());
        }

        // Count Volunteers
        int volunteerCount = 0;
        while (!volunteerList.isEmpty()) {
            tempVolunteerStack.push(volunteerList.pop());
            volunteerCount++;
        }
        while (!tempVolunteerStack.isEmpty()) {
            volunteerList.push(tempVolunteerStack.pop());
        }

        // Count Event-Volunteer Relationships
        int eventVolunteerCount = 0;
        while (!event_volunteerList.isEmpty()) {
            tempEventVolunteerStack.push(event_volunteerList.pop());
            eventVolunteerCount++;
        }
        while (!tempEventVolunteerStack.isEmpty()) {
            event_volunteerList.push(tempEventVolunteerStack.pop());
        }

        // Build the summary report with only statistics
        reportBuilder.append("Summary Report\n");
        reportBuilder.append("-----------------------\n");
        reportBuilder.append("Total Number of Events: ").append(eventCount).append("\n");
        reportBuilder.append("Total Number of Volunteers: ").append(volunteerCount).append("\n");
        reportBuilder.append("Total Number of Event-Volunteer Relationships: ").append(eventVolunteerCount).append("\n");

        return reportBuilder.toString();
    }

}
