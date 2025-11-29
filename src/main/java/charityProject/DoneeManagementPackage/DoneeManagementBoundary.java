package charityProject.DoneeManagementPackage;
//Author: ABIGAIL CHONG YUNG PING 24WMR09132
import java.util.Scanner;

public class DoneeManagementBoundary {

    private DoneeManagement doneeManagement;
    private Scanner scanner;

    public DoneeManagementBoundary(DoneeManagement doneeManagement) {
        this.doneeManagement = doneeManagement;
        this.scanner = new Scanner(System.in);
    }

    // Menu selection
    public void start() {
        int choice;
        do {
            displayMenu();
            choice = getUserChoice();
            handleChoice(choice);
        } while (choice != 7); // Exit choice
    }

    // Display menu
    private void displayMenu() {
        System.out.println("\nDonee Management System");
        System.out.println("1. Add Donee");
        System.out.println("2. Remove Donee");
        System.out.println("3. Update Donee");
        System.out.println("4. Display All Donees with Donations");
        System.out.println("5. Filter Donees by Their Category");
        System.out.println("6. Generate Summary Report");
        System.out.println("7. Exit");
        System.out.print("Enter your choice: ");
    }

    private int getUserChoice() {
        return scanner.nextInt();
    }

    private void handleChoice(int choice) {
        switch (choice) {
            case 1:
                addDonee();
                break;
            case 2:
                removeDonee();
                break;
            case 3:
                updateDonee();
                break;
            case 4:
                listDoneesWithAllDonations();
                break;
            case 5:
                filterDoneesByType();
                break;
            case 6:
                generateSummaryReport();
            case 7:
                System.out.println("Bye bye...Thanks for using me...");
                break;
            default:
                System.out.println("Invalid choice. Try again. Type it correctly please.");
                break;
        }
    }

    // Add donee
    private void addDonee() {
        scanner.nextLine();

        Donee donee = new Donee();
        boolean inputValidity = false;

        System.out.print("Enter new Donee name: ");
        String newName = scanner.nextLine();
        donee.setDoneeName(newName);
        System.out.println("Donee name has been successfully added!\n");

        while (!inputValidity) {
            System.out.print("Enter new Donee's phone number: ");
            String newPhoneNumber = scanner.nextLine();
            inputValidity = donee.setPhoneNumber(newPhoneNumber);
            if (!inputValidity) {
                System.out.println("Invalid phone number. Please input the correct number.\n");
            } else {
                System.out.println("Donee phone number has been successfully added!\n");
            }
        }
        inputValidity = false;

        while (!inputValidity) {
            System.out.print("Enter new Donee's email: ");
            String newEmail = scanner.nextLine();
            inputValidity = donee.setEmail(newEmail);
            if (!inputValidity) {
                System.out.println("Invalid email.\n");
            } else {
                System.out.println("Donee email has been successfully added!\n");
            }
        }
        inputValidity = false;

        int typeChoice = 0;
        while (typeChoice < 1 || typeChoice > 3) {
            System.out.println("Select donee type:");
            System.out.println("1. Individual");
            System.out.println("2. Organisation");
            System.out.println("3. Family");
            System.out.print("Enter your choice: ");
            typeChoice = scanner.nextInt();

            if (typeChoice == 1) {
                donee.setDoneeType("Individual");
                //inputValidity = true;
                System.out.println("Donee type set to Individual.\n");
            } else if (typeChoice == 2) {
                donee.setDoneeType("Organisation");
                //inputValidity = true;
                System.out.println("Donee type set to Organisation.\n");
            } else if (typeChoice == 3) {
                donee.setDoneeType("Family");
                //inputValidity = true;
                System.out.println("Donee type set to Family.\n");
            } else {
                System.out.println("Invalid choice. Please select a valid donee type.\n");
            }
            //System.out.println("Debug: User selected type choice: " + typeChoice);
        }
        //inputValidity = false;

        while (!inputValidity) {
            System.out.print("Enter new Donee's received amount: ");
            double newAmount = scanner.nextDouble();
            donee.addDonation(newAmount);
            inputValidity = true; // No validation for amount, set to true directly
            System.out.println("Donated amount has been successfully added!\n");
        }

        // Just to immediately confirm
        System.out.println(doneeManagement.addDonee(donee));
    }

    // Remove donee
    private void removeDonee() {
        System.out.print("Enter donee ID to remove: ");
        int doneeId = scanner.nextInt();
        String result = doneeManagement.removeDonee(doneeId);
        System.out.println(result);
    }

    // Update donee
    private void updateDonee() {
        // Donee donee = new Donee();
        boolean inputValidity = false;
        //Donee foundDonee = new Donee();
        int doneeId = 0;
        Donee donee = new Donee();

        // Get the donee ID and find the donee
        while (!inputValidity) {
            System.out.print("Enter donee ID to update (Enter 0 to exit): ");
            doneeId = scanner.nextInt();
            scanner.nextLine(); // Consume newline

            if (doneeId == 0) {
                return; // Exit update
            }

            donee = doneeManagement.findDoneeById(doneeId);
            
            if (/*doneeManagement.findDoneeById(doneeId)*/ donee != null) {
                //donee.setDoneeId(doneeId);
                //Donee foundDonee = doneeManagement.findDoneeById(doneeId);
                inputValidity = true;
            } else {
                System.out.println("Donee not found. Please enter a valid donee ID.\n");
                break;
            }
        }
        inputValidity = false;
        boolean exitUpdate = false;

        // Allow user to update the donee information
        while (!exitUpdate && !inputValidity) {
            inputValidity = false;
            System.out.println("What would you like to update for donee " + /*foundDonee*/donee.getDoneeName() + "?");
            System.out.println("1. Name");
            System.out.println("2. Phone Number");
            System.out.println("3. Email");
            System.out.println("4. Donee Type");
            System.out.println("5. Received Amount");
            System.out.println("6. Exit");

            System.out.print("Enter your choice: ");
            int choice = scanner.nextInt();
            scanner.nextLine(); // Consume newline

            switch (choice) {
                case 1:
                    System.out.print("Enter new name: ");
                    String newName = scanner.nextLine();
                    donee.setDoneeName(newName);
                    inputValidity = true;

                    System.out.println("Donee name updated, " + newName);
                    break;
                case 2:
                    System.out.print("Enter new phone number: ");
                    String newPhoneNumber = scanner.nextLine();
                    inputValidity = donee.setPhoneNumber(newPhoneNumber);

                    System.out.println(inputValidity ? "Donee phone number updated, " + newPhoneNumber : "Invalid phone number.\n");
                    break;
                case 3:
                    System.out.print("Enter new email: ");
                    String newEmail = scanner.nextLine();
                    inputValidity = donee.setEmail(newEmail);

                    System.out.println(inputValidity ? "Donee email updated, " + newEmail : "Invalid email.\n");
                    break;
                case 4:
                    int typeChoice = 0;
                    while (typeChoice < 1 || typeChoice > 3) {
                        System.out.println("Select new donee type:");
                        System.out.println("1. Individual");
                        System.out.println("2. Organisation");
                        System.out.println("3. Family");
                        System.out.print("Enter your choice: ");
                        typeChoice = scanner.nextInt();
                        scanner.nextLine(); // Consume newline

                        switch (typeChoice) {
                            case 1:
                                donee.setDoneeType("Individual");
                                inputValidity = true;
                                System.out.println("Donee type updated to Individual " + donee.getDoneeType());
                                break;
                            case 2:
                                donee.setDoneeType("Organisation");
                                inputValidity = true;
                                System.out.println("Donee type updated to Organisation " + donee.getDoneeType());
                                break;
                            case 3:
                                donee.setDoneeType("Family");
                                inputValidity = true;
                                System.out.println("Donee type updated to Family " + donee.getDoneeType());
                                break;
                            default:
                                System.out.println("Invalid choice. Please select a valid donee type.\n");
                                break;
                        }
                    }
                    break;
                case 5:
                    System.out.print("Enter new donated amount: ");
                    double newDonation = scanner.nextDouble();
                    scanner.nextLine(); // Consume newline
                    inputValidity = donee.addDonation(newDonation);

                    System.out.println(inputValidity ? "Donated amount updated, RM" + newDonation : "Invalid donated amount.\n");
                    break;
                case 6:
                    doneeManagement.updateDonee(doneeId, donee); // Update donee in management system
                    System.out.println("Exiting update.\n");
                    inputValidity = true;
                    exitUpdate = true;
                    break;
                default:
                    System.out.println("Invalid choice. Please select a valid option!!\n");
                    break;
            }
        }
    }

    // Display all donees with donations
    private void listDoneesWithAllDonations() {
        String doneeList = doneeManagement.getDoneeList();
        System.out.println(doneeList);
    }

    // Filter donees by their category
    private void filterDoneesByType() {
        scanner.nextLine(); // Consume newline
        int choice = 0;
        while (choice != 4) {
            choice = 0;
            System.out.println("\nWhich donee type would you like to filter?");
            System.out.println("1. Individual");
            System.out.println("2. Organisation");
            System.out.println("3. Family");
            System.out.println("4. Exit");

            System.out.print("Enter your choice: ");
            choice = scanner.nextInt();
            switch (choice) {
                case 1:
                    System.out.println(doneeManagement.getFilteredDoneeList("INDIVIDUAL"));
                    break;
                case 2:
                    System.out.println(doneeManagement.getFilteredDoneeList("ORGANISATION"));
                    break;
                case 3:
                    System.out.println(doneeManagement.getFilteredDoneeList("FAMILY"));
                    break;
                case 4:
                    System.out.println("Exiting filtered list");
                    break;
                default:
                    System.out.println("Invalid choice. Please try again!!");
                    break;
            }
        }
    }
    
    public void generateSummaryReport() {
        System.out.println(doneeManagement.generateSummaryReport());
    }
    
    public static void main(String[] args) {
        DoneeManagement doneeManagement = new DoneeManagement();
        DoneeManagementBoundary doneeBoundary = new DoneeManagementBoundary(doneeManagement);
        doneeBoundary.start(); // Start the boundary interface
    }
}
