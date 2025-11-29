package charityProject.VolunteerManagementPackage;
//Author: DANIEL TAY YI FUNG 24WMR09174
import charityProject.ADT.LinkedStack;
public class VolunteerManagement {

    private LinkedStack<Volunteer> volunteerList = new LinkedStack<>();
    private int currentVolunteerId = 0;

    // add volunteer to the stack
    public String addVolunteer(Volunteer volunteer) {
        volunteer.setVolunteerId(newVolunteerId());
        volunteerList.push(volunteer);
        return "\nVolunteer added successfully!";
    }

    // remove volunteer from the stack by specifying the ID
    public String removeVolunteer(int volunteerId) {
        LinkedStack<Volunteer> tempLinkedStack = new LinkedStack<>();
        String removedVolunteer = "Volunteer not found.";

        // iterate through the volunteerList to find the volunteer with the specified ID
        while (!volunteerList.isEmpty()) {
            Volunteer volunteer = volunteerList.pop();
            // check if volunteer's ID matches the specified ID
            if (volunteer.getVolunteerId() == volunteerId) {
                removedVolunteer = volunteer.getName();
                break;
            }
            tempLinkedStack.push(volunteer);
        }

        // move all of the elements from tempLinkedStack to volunteerList
        while (!tempLinkedStack.isEmpty()) {
            volunteerList.push(tempLinkedStack.pop());
        }

        return removedVolunteer.equals("Volunteer not found.") ? removedVolunteer : removedVolunteer + " has been removed.";
    }

    // search volunteer from the stack by specifying the ID
    public Volunteer findVolunteerById(int volunteerId) {
        // temporary stack to hold volunteers while searching
        LinkedStack<Volunteer> tempStack = new LinkedStack<>();
        Volunteer foundVolunteer = null;

        // iterate through the volunteerList to find the volunteer with the specified ID
        while (!volunteerList.isEmpty()) {
            Volunteer volunteer = volunteerList.pop();
            // check if volunteer's ID matches the search ID
            if (volunteer.getVolunteerId() == volunteerId) {
                foundVolunteer = volunteer;
            }
            tempStack.push(volunteer);
        }

        // move all of the elements from tempStack to volunteerList
        while (!tempStack.isEmpty()) {
            volunteerList.push(tempStack.pop());
        }

        return foundVolunteer;
    }

    public LinkedStack<Volunteer> getVolunteersByEvent(Volunteer.Events event) {
        // temporary stack to hold volunteers while searching
        LinkedStack<Volunteer> tempStack = new LinkedStack<>();
        LinkedStack<Volunteer> volunteersInEvent = new LinkedStack<>();

        // iterate through the volunteerList to find volunteers assigned to the specified event
        while (!volunteerList.isEmpty()) {
            Volunteer volunteer = volunteerList.pop();
            // check if this volunteer is assigned to the specified event
            if (volunteer.isAssignedToEvent(event)) {
                volunteersInEvent.push(volunteer);
            }
            
            tempStack.push(volunteer);
        }

        // move all of the elements from tempStack to volunteerList
        while (!tempStack.isEmpty()) {
            volunteerList.push(tempStack.pop());
        }

        return volunteersInEvent;
    }

    // retrieves a list of all volunteers
    public String getVolunteerList() {
        // temporary stack to hold volunteers while processing
        LinkedStack<Volunteer> tempLinkedStack = new LinkedStack<>();
        // StringBuilder to construct the formatted volunteer list
        StringBuilder volunteerListStr = new StringBuilder();

        // Header row
        volunteerListStr.append(String.format("%-12s %-22s %-30s %-15s %-30s%n",
                "Volunteer ID", "Volunteer Name", "Events Involved", "Phone Number", "Email"));
        volunteerListStr.append(String.format("%-12s %-22s %-30s %-15s %-30s%n",
                "------------", "--------------", "---------------", "------------", "-----"));

        // Content rows
        // iterate through the volunteerList to format and collect volunteer details
        while (!volunteerList.isEmpty()) {
            Volunteer volunteer = volunteerList.pop();
            String eventNames = volunteer.getEventNames();

            // Format event names to fit within the "Events Involved" column width
            if (eventNames.length() > 28) {
                eventNames = eventNames.substring(0, 25) + "...";
            }

            volunteerListStr.append(String.format("%-12d %-22s %-30s %-15s %-30s%n",
                    volunteer.getVolunteerId(),
                    volunteer.getName(),
                    eventNames,
                    volunteer.getPhoneNumber(),
                    volunteer.getEmail()));
            
            tempLinkedStack.push(volunteer);
        }

        // move all of the elements from tempStack to volunteerList
        while (!tempLinkedStack.isEmpty()) {
            volunteerList.push(tempLinkedStack.pop());
        }

        return volunteerListStr.toString();
    }

    // make a new volunteer ID
    public int newVolunteerId() {
        return ++currentVolunteerId;
    }

    // update volunteer details by ID
    public void updateVolunteer(int volunteerId, Volunteer updatedVolunteer) {
        LinkedStack<Volunteer> tempStack = new LinkedStack<>();
        while (!volunteerList.isEmpty()) {
            Volunteer volunteer = volunteerList.pop();
            if (volunteer.getVolunteerId() == volunteerId) {
                volunteer.setName(updatedVolunteer.getName());
                volunteer.setPhoneNumber(updatedVolunteer.getPhoneNumber());
                volunteer.setEmail(updatedVolunteer.getEmail());
                volunteer.setEvents(updatedVolunteer.getAllEvents());
            }
            tempStack.push(volunteer);
        }

        while (!tempStack.isEmpty()) {
            volunteerList.push(tempStack.pop());
        }
    }

    public String generateVolunteerParticipationReport() {
        StringBuilder report = new StringBuilder();
        LinkedStack<Volunteer> tempLinkedStack = new LinkedStack<>();
        Volunteer mostActiveVolunteer = null;
        Volunteer leastActiveVolunteer = null;
        int maxEvents = Integer.MIN_VALUE;
        int minEvents = Integer.MAX_VALUE;
        int totalVolunteers = 0;

        report.append("\nVolunteer Participation Report\n");
        report.append("====================================\n");
        report.append(String.format("%-20s %-20s%n", "Volunteer Name", "Number of Events"));
        report.append("------------------------------------\n");

        while (!volunteerList.isEmpty()) {
            Volunteer volunteer = volunteerList.pop();
            totalVolunteers++;
            int eventCount = volunteer.getAllEvents().getSize();
            report.append(String.format("%-20s %-20d%n", volunteer.getName(), eventCount));

            if (eventCount > maxEvents) {
                maxEvents = eventCount;
                mostActiveVolunteer = volunteer;
            }

            if (eventCount < minEvents) {
                minEvents = eventCount;
                leastActiveVolunteer = volunteer;
            }

            tempLinkedStack.push(volunteer);
        }

        while (!tempLinkedStack.isEmpty()) {
            volunteerList.push(tempLinkedStack.pop());
        }

        report.append("\nTotal Volunteers: ").append(totalVolunteers).append("\n");
        if (mostActiveVolunteer != null) {
            report.append("Most Active Volunteer: ").append(mostActiveVolunteer.getName()).append(" with ").append(maxEvents).append(" events.\n");
        }
        if (leastActiveVolunteer != null) {
            report.append("Least Active Volunteer: ").append(leastActiveVolunteer.getName()).append(" with ").append(minEvents).append(" events.\n");
        }

        return report.toString();
    }

    public String generateEventParticipationReport() {
        StringBuilder report = new StringBuilder();
        LinkedStack<Volunteer> tempVolunteerStack = new LinkedStack<>();
        LinkedStack<Volunteer.Events> eventStack = new LinkedStack<>();

        report.append("\nEvent Participation Report\n");
        report.append("====================================\n");

        // collect all unique events
        while (!volunteerList.isEmpty()) {
            Volunteer volunteer = volunteerList.pop();
            LinkedStack<Volunteer.Events> volunteerEvents = volunteer.getAllEvents();
            LinkedStack<Volunteer.Events> tempEventStack = new LinkedStack<>();

            while (!volunteerEvents.isEmpty()) {
                Volunteer.Events event = volunteerEvents.pop();

                // check if the event is already recorded
                boolean eventExists = false;
                LinkedStack<Volunteer.Events> checkEventStack = new LinkedStack<>();

                while (!eventStack.isEmpty()) {
                    Volunteer.Events existingEvent = eventStack.pop();
                    if (existingEvent.equals(event)) {
                        eventExists = true;
                    }
                    checkEventStack.push(existingEvent);
                }

                // restore the original event stack
                while (!checkEventStack.isEmpty()) {
                    eventStack.push(checkEventStack.pop());
                }

                // if the event is new, add it to the event stack
                if (!eventExists) {
                    eventStack.push(event);
                }

                tempEventStack.push(event); // restore volunteer's events stack
            }

            while (!tempEventStack.isEmpty()) {
                volunteerEvents.push(tempEventStack.pop());
            }

            tempVolunteerStack.push(volunteer); // restore the volunteer stack
        }

        // generate report for each event
        while (!eventStack.isEmpty()) {
            Volunteer.Events event = eventStack.pop();
            int volunteerCount = 0;

            report.append(String.format("%-30s\n", event.getEventNames()));

            LinkedStack<Volunteer> checkVolunteerStack = new LinkedStack<>();

            // list volunteers for this event
            while (!tempVolunteerStack.isEmpty()) {
                Volunteer volunteer = tempVolunteerStack.pop();
                LinkedStack<Volunteer.Events> volunteerEvents = volunteer.getAllEvents();
                LinkedStack<Volunteer.Events> tempEventStack = new LinkedStack<>();

                while (!volunteerEvents.isEmpty()) {
                    Volunteer.Events volunteerEvent = volunteerEvents.pop();
                    if (volunteerEvent.equals(event)) {
                        report.append(String.format("  %-20s %-20s%n", volunteer.getName(), volunteer.getPhoneNumber()));
                        volunteerCount++;
                    }
                    tempEventStack.push(volunteerEvent);
                }

                while (!tempEventStack.isEmpty()) {
                    volunteerEvents.push(tempEventStack.pop());
                }

                checkVolunteerStack.push(volunteer); // restore volunteer stack
            }

            report.append(String.format("Total Volunteers: %d%n", volunteerCount));
            report.append("-----------------------------------------\n");

            // restore the volunteer stack
            while (!checkVolunteerStack.isEmpty()) {
                tempVolunteerStack.push(checkVolunteerStack.pop());
            }
        }

        // restore the original volunteer list
        while (!tempVolunteerStack.isEmpty()) {
            volunteerList.push(tempVolunteerStack.pop());
        }

        return report.toString();
    }

}
