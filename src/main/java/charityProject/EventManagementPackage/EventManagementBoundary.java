package charityProject.EventManagementPackage;

import java.util.Scanner;

/**
 *
 * @author Kevin Lo Yung Khang 24WMR09192
 */



public class EventManagementBoundary {

    private EventManagement eventManagement;
    private Scanner scanner;

    public EventManagementBoundary(EventManagement eventManagement) {
        this.eventManagement = eventManagement;
        this.scanner = new Scanner(System.in);
    }

    public void start() {
        int choice;
        do {
            displayMenu();
            choice = getUserChoice();
            handleChoice(choice);
        } while (choice != 11); // Exit choice
    }

    private void displayMenu() {
        System.out.println("\n|| Event Management System ||");
        System.out.println("1. Add Event");
        System.out.println("2. Remove Event");
        System.out.println("3. Search for Event by Id");
        System.out.println("4. Amend Event Details");
        System.out.println("5. List All Events");
        System.out.println("6. Add Volunteer");
        System.out.println("7. Add Event for Volunteer");
        System.out.println("8. Remove an Event from a Volunteer");
        System.out.println("9. List All Events for a Volunteer");
        System.out.println("10. Generate Summary Report");
        System.out.println("11. Exit");
        System.out.print("\nEnter your choice: ");
    }

    private int getUserChoice() {
        while (!scanner.hasNextInt()) {
            System.out.println("\nInvalid input. Please enter a number.");
            scanner.nextLine(); // Clear invalid input
        }
        return scanner.nextInt();
    }

    private void handleChoice(int choice) {
        switch (choice) {
            case 1:
                addEvent();
                break;
            case 2:
                removeEvent();
                break;
            case 3:
                searchEventById();
                break;
            case 4:
                amendEventDetails();
                break;
            case 5:
                listAllEvents();
                break;
            case 6:
                addVolunteer();
                break;
            case 7:
                addEventForVolunteer();
                break;
            case 8:
                removeEventFromVolunteer();
                break;
            case 9:
                listAllEventsForVolunteer();
                break;
            case 10:
                generateSummaryReport();
                break;
            case 11:
                System.out.println("\nExiting...");
                break;
            default:
                System.out.println("\nInvalid choice. Please try again.");
                break;
        }
    }

    private void addEvent() {
        scanner.nextLine();
        System.out.print("\nEnter Event Name: ");
        String name = scanner.nextLine();
        System.out.print("\nEnter Event Date (dd/MM/yyyy): ");
        String date = scanner.nextLine();
        System.out.print("\nEnter Event Location: ");
        String location = scanner.nextLine();

        Event event = new Event(0, name, date, location); // ID will be set in EventManagement
        String result = eventManagement.addEvent(event);
        System.out.println(result);
    }

    private void removeEvent() {
        System.out.print("\nEnter Event ID to Remove: ");
        int id = scanner.nextInt();
        String result = eventManagement.removeEvent(id);
        System.out.println(result);
    }

    private void searchEventById() {
        System.out.print("\nEnter Event ID to Search: ");
        int id = scanner.nextInt();
        String result = eventManagement.searchEvent(id);
        System.out.println(result);
    }

    private void amendEventDetails() {
        System.out.print("\nEnter Event ID to Amend: ");
        int id = scanner.nextInt();
        scanner.nextLine();
        System.out.print("\nEnter New Event Name: ");
        String name = scanner.nextLine();
        System.out.print("\nEnter New Event Date (dd/MM/yyyy): ");
        String date = scanner.nextLine();
        System.out.print("\nEnter New Event Location: ");
        String location = scanner.nextLine();

        Event newEventDetails = new Event(id, name, date, location);
        String result = eventManagement.updateEvent(id, newEventDetails);
        System.out.println(result);
    }

    private void listAllEvents() {
        String result = eventManagement.getEventList();
        System.out.println(result);
    }

    private void addVolunteer() {
        scanner.nextLine();
        System.out.print("\nEnter Volunteer Name: ");
        String name = scanner.nextLine();
        Volunteer volunteer = new Volunteer(0, name); // ID will be set in EventManagement
        String result = eventManagement.addVolunteer(volunteer);
        System.out.println(result);
    }

    private void addEventForVolunteer() {
        System.out.print("\nEnter Volunteer ID: ");
        int volunteerId = scanner.nextInt();
        System.out.print("\nEnter Event ID: ");
        int eventId = scanner.nextInt();
        eventManagement.addEventToVolunteer(eventId, volunteerId);
        System.out.println("\nEvent added to volunteer successfully.");
    }

    private void removeEventFromVolunteer() {
        System.out.print("\nEnter Volunteer ID: ");
        int volunteerId = scanner.nextInt();
        System.out.print("\nEnter Event ID to Remove: ");
        int eventId = scanner.nextInt();
        String result = eventManagement.removeEventOfVolunteer(volunteerId, eventId);
        System.out.println(result);
    }

    private void listAllEventsForVolunteer() {
        System.out.print("\nEnter Volunteer ID: ");
        int volunteerId = scanner.nextInt();
        String result = eventManagement.getEventListByVolunteer(volunteerId);
        System.out.println(result);
    }

    private void generateSummaryReport() {
        String result = eventManagement.generateSummaryReport();
        System.out.println(result);
    }

    public static void main(String[] args) {
        EventManagement eventManagement = new EventManagement(); // Instantiate EventManagement
        EventManagementBoundary boundary = new EventManagementBoundary(eventManagement);
        boundary.start(); // Start the interaction loop
    }
}
