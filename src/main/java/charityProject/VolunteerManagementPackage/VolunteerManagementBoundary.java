package charityProject.VolunteerManagementPackage;
//Author: DANIEL TAY YI FUNG 24WMR09174
import charityProject.VolunteerManagementPackage.VolunteerManagement;
import charityProject.VolunteerManagementPackage.Volunteer;
import charityProject.ADT.LinkedStack;

import java.util.Scanner;

public class VolunteerManagementBoundary {

    private final VolunteerManagement volunteerManagement;
    private final Scanner scan;

    // constructor
    public VolunteerManagementBoundary(VolunteerManagement volunteerManagement) {
        this.volunteerManagement = volunteerManagement;
        this.scan = new Scanner(System.in);
    }

    // main loop for menu selection
    public void selection() {
        int choice;

        do {
            displayMenu();
            choice = getUserInput();
            handleChoice(choice);
        } while (choice != 9);
    }

    // display menu
    public void displayMenu() {
        System.out.println("\nVolunteer Management Subsystem");
        System.out.println("1. Add a New Volunteer");
        System.out.println("2. Remove an Existing Volunteer");
        System.out.println("3. Search for a Volunteer by ID");
        System.out.println("4. Assign a Volunteer to an Event");
        System.out.println("5. View Events Associated with a Volunteer");
        System.out.println("6. List All Volunteers");
        System.out.println("7. Filter Volunteers by Events");
        System.out.println("8. Generate Reports");
        System.out.println("9. Exit System");
        System.out.print("\nEnter your choice (1-9): ");
    }

    // get user input
    private int getUserInput() {
        return scan.nextInt();
    }

    // manage menu selection
    private void handleChoice(int choice) {
        switch (choice) {
            case 1:
                addVolunteer();
                break;
            case 2:
                removeVolunteer();
                break;
            case 3:
                searchVolunteer();
                break;
            case 4:
                assignVolunteerToEvent();
                break;
            case 5:
                searchEventsUnderVolunteer();
                break;
            case 6:
                listAllVolunteers();
                break;
            case 7:
                filterVolunteers();
                break;
            case 8:
                generateSummaryReports();
                break;
            case 9:
                System.out.println("Exiting...");
                break;
            default:
                System.out.println("Invalid choice. Please try again.");
                break;
        }
    }

    // adds a volunteer
    private void addVolunteer() {
        scan.nextLine(); // Consume newline

        Volunteer volunteer = new Volunteer();
        boolean inputValidity = false;

        // add name
        System.out.print("Enter new name: ");
        String newName = scan.nextLine();
        volunteer.setName(newName);
        System.out.print("(Volunteer name added)\n\n");

        // add phone number
        while (!inputValidity) {
            System.out.print("Enter new phone number: ");
            String newPhoneNumber = scan.nextLine();
            inputValidity = volunteer.setPhoneNumber(newPhoneNumber);

            if (!inputValidity) {
                System.out.print("(Invalid phone number)\n\n");
            } else {
                System.out.print("(Volunteer phone number added)\n\n");
            }
        }
        inputValidity = false;

        // add email
        while (!inputValidity) {
            System.out.print("Enter new email: ");
            String newEmail = scan.nextLine();
            inputValidity = volunteer.setEmail(newEmail);

            if (!inputValidity) {
                System.out.print("(Invalid email)\n\n");
            } else {
                System.out.print("(Volunteer email added)\n\n");
            }
        }
        inputValidity = false;

        // assign events to volunteer
        boolean continueAssigning = true;

        while (continueAssigning) {
            while (!inputValidity) {
                System.out.println("Select an event to assign: \n");
                for (Volunteer.Events event : Volunteer.Events.values()) {
                    System.out.println((event.ordinal() + 1) + ". " + event.getEventNames());
                }

                System.out.print("\nEnter your choice (1-12): ");
                int eventChoice = scan.nextInt();
                if (eventChoice > 0 && eventChoice <= Volunteer.Events.values().length) {
                    Volunteer.Events selectedEvent = Volunteer.Events.values()[eventChoice - 1];
                    volunteer.assignEvent(selectedEvent);
                    System.out.println("(Event assigned to volunteer)");
                    inputValidity = true;
                } else {
                    System.out.println("(Invalid event selection)");
                }
            }
            inputValidity = false;
            // ask if they want to assign another event
            System.out.print("Would you like to assign another event? (Y/N): ");
            char choice = scan.next().charAt(0);
            continueAssigning = (choice == 'Y' || choice == 'y');
        }
        volunteerManagement.addVolunteer(volunteer);
        System.out.println("(Volunteer added successfully!)");
    }

    // remove volunteer by ID    
    private void removeVolunteer() {
        System.out.print("Enter volunteer ID to remove: ");
        int volunteerId = scan.nextInt();
        String result = volunteerManagement.removeVolunteer(volunteerId);
        System.out.println(result);
    }

    // search volunteer by ID
    private void searchVolunteer() {
        System.out.print("Enter volunteer ID to search: ");
        int volunteerId = scan.nextInt();
        Volunteer volunteer = volunteerManagement.findVolunteerById(volunteerId);
        if (volunteer != null) {
            System.out.println("Volunteer Found: \n" + volunteer);
        } else {
            System.out.println("(Volunteer not found)");
        }
    }

    // assign volunteer to a specific event
    private void assignVolunteerToEvent() {
        System.out.print("Enter volunteer ID to assign to an event: ");
        int volunteerId = scan.nextInt();
        Volunteer volunteer = volunteerManagement.findVolunteerById(volunteerId);
        if (volunteer != null) {
            boolean continueAssigning = true;

            while (continueAssigning) {
                System.out.println("\nSelect an event to assign: ");
                for (Volunteer.Events event : Volunteer.Events.values()) {
                    System.out.println((event.ordinal() + 1) + ". " + event.getEventNames());
                }

                System.out.print("\nEnter your choice (1-12): ");
                int eventChoice = scan.nextInt();
                if (eventChoice > 0 && eventChoice <= Volunteer.Events.values().length) {
                    Volunteer.Events selectedEvent = Volunteer.Events.values()[eventChoice - 1];
                    volunteer.assignEvent(selectedEvent);
                    System.out.println("(Event assigned to volunteer)");
                } else {
                    System.out.println("(Invalid event selection)");
                }
                System.out.print("\nWould you like to assign another event? (Y/N): ");
                char choice = scan.next().charAt(0);
                continueAssigning = (choice == 'Y' || choice == 'y');
            }
        } else {
            System.out.println("(Volunteer not found)");
        }
    }

    private void searchEventsUnderVolunteer() {
        System.out.print("\nEnter volunteer ID to search for events they are involved in: ");
        int volunteerId = scan.nextInt();
        Volunteer volunteer = volunteerManagement.findVolunteerById(volunteerId);

        if (volunteer != null) {
            System.out.println("\nEvents under Volunteer " + volunteer.getName() + ": ");

            LinkedStack<Volunteer.Events> events = volunteer.getAllEvents();
            LinkedStack<Volunteer.Events> tempStack = new LinkedStack<>();

            // use a temporary stack to iterate through the events
            while (!events.isEmpty()) {
                Volunteer.Events event = events.pop();
                System.out.println("- " + event.getEventNames());
                tempStack.push(event);
            }

            // restore the original stack
            while (!tempStack.isEmpty()) {
                events.push(tempStack.pop());
            }

        } else {
            System.out.println("(Volunteer not found)");
        }
    }

    private void listAllVolunteers() {
        System.out.println(volunteerManagement.getVolunteerList());
    }

    private void filterVolunteers() {
        System.out.println("\nSelect an event to filter by:");
        for (Volunteer.Events event : Volunteer.Events.values()) {
            System.out.println((event.ordinal() + 1) + ". " + event.getEventNames());
        }

        System.out.print("\nEnter your choice (1-12): ");
        int eventChoice = scan.nextInt();
        if (eventChoice > 0 && eventChoice <= Volunteer.Events.values().length) {
            Volunteer.Events selectedEvent = Volunteer.Events.values()[eventChoice - 1];
            LinkedStack<Volunteer> volunteers = volunteerManagement.getVolunteersByEvent(selectedEvent);

            if (volunteers.isEmpty()) {
                System.out.println("(No volunteers found for this event)");
            } else {
                System.out.println("List of volunteers for " + selectedEvent.getEventNames() + ":");
                LinkedStack<Volunteer> tempStack = new LinkedStack<>();
                while (!volunteers.isEmpty()) {
                    Volunteer volunteer = volunteers.pop();
                    System.out.println(volunteer.getName() + " (" + volunteer.getPhoneNumber() + ")");
                    tempStack.push(volunteer); // Restore the volunteer stack
                }
                while (!tempStack.isEmpty()) {
                    volunteers.push(tempStack.pop());
                }
            }
        } else {
            System.out.println("(Invalid event selection)");
        }
    }

    private void generateSummaryReports() {
        System.out.println("\nSelect a report to generate: ");
        System.out.println("1. Volunteer Participation Report");
        System.out.println("2. Event Participation Report");

        System.out.print("\nEnter your choice (1-2): ");
        int reportChoice = scan.nextInt();
        String report = "";

        switch (reportChoice) {
            case 1:
                report = volunteerManagement.generateVolunteerParticipationReport();
                break;
            case 2:
                report = volunteerManagement.generateEventParticipationReport();
                break;
            default:
                System.out.println("(Invalid report selection)");
                return;
        }

        System.out.println(report);
    }

    public static void main(String[] args) {
        VolunteerManagement volunteerManagement = new VolunteerManagement();
        VolunteerManagementBoundary boundary = new VolunteerManagementBoundary(volunteerManagement);
        boundary.selection();
    }
}
