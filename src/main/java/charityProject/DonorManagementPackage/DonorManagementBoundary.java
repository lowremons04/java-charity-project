package charityProject.DonorManagementPackage;
//Author: LOW JIA YUAN 24WMR09234
import charityProject.DonorManagementPackage.DonorManagement;
import charityProject.DonorManagementPackage.Donor;
import java.util.Scanner;

public class DonorManagementBoundary {

    private DonorManagement donorManagement;
    private Scanner scanner;

    public DonorManagementBoundary(DonorManagement donorManagement) {
        this.donorManagement = donorManagement;
        this.scanner = new Scanner(System.in);
    }

    public void start() {
        int choice;
        do {
            displayMenu();
            choice = getUserChoice();
            handleChoice(choice);
        } while (choice != 7); // Exit choice
    }

    private void displayMenu() {
        System.out.println("\nDonor Management System");
        System.out.println("1. Add Donor");
        System.out.println("2. Remove Donor");
        System.out.println("3. Update Donor");
        System.out.println("4. Display Donor List");
        System.out.println("5. Search for donor by name");
        System.out.println("6. Generate summary report");
        System.out.println("7. Exit");
        System.out.print("Enter your choice: ");
    }

    private int getUserChoice() {
        return scanner.nextInt();
    }

    private void handleChoice(int choice) {
        switch (choice) {
            case 1:
                addDonor();
                break;
            case 2:
                removeDonor();
                break;
            case 3:
                updateDonor();
                break;
            case 4:
                displayDonorList();
                break;
            case 5:
                filterListByDonorName();
                break;
            case 6:
                generateSummaryReport();
                break;
            case 7:
                System.out.println("Exiting...");
                break;
            default:
                System.out.println("Invalid choice. Please try again.");
                break;
        }
    }

    private void addDonor() {
        scanner.nextLine(); // Consume newline

        Donor donor = new Donor();
        boolean inputValidity = false;

        System.out.print("Enter new name: ");
        String newName = scanner.nextLine();
        donor.setDonorName(newName);
        System.out.print("Donor name added.\n\n");

        while (!inputValidity) {
            System.out.print("Enter new phone number: ");
            String newPhoneNumber = scanner.nextLine();

            inputValidity = donor.setPhoneNumber(newPhoneNumber);;

            if (!inputValidity) {
                System.out.print("Invalid phone number.\n\n");
            } else {
                System.out.print("Donor phone number added.\n\n");
            }
        }
        inputValidity = false;

        while (!inputValidity) {
            System.out.print("Enter new email: ");
            String newEmail = scanner.nextLine();

            inputValidity = donor.setEmail(newEmail);

            if (!inputValidity) {
                System.out.print("Invalid email.\n\n");
            } else {
                System.out.print("Donor email added.\n\n");
            }
        }
        inputValidity = false;

        while (!inputValidity) {
            System.out.print("Enter new donor type (Government, Private, Public): ");
            String newDonorType = scanner.nextLine();
            inputValidity = donor.setDonorType(newDonorType);

            if (!inputValidity) {
                System.out.print("Invalid donor type.\n\n");
            } else {
                System.out.print("Donor type added.\n\n");
            }
        }
        inputValidity = false;

        while (!inputValidity) {
            System.out.print("Enter new donated amount: ");
            double newAmount = scanner.nextDouble();
            inputValidity = donor.setDonatedAmount(newAmount);

            if (!inputValidity) {
                System.out.print("Invalid donated amount.\n\n");
            } else {
                System.out.print("Donated amount added.\n\n");
            }
        }

        donorManagement.addDonor(donor);
    }

    private void removeDonor() {
        scanner.nextLine(); // Consume newline
        System.out.print("Enter donor ID to remove: ");
        int donorId = scanner.nextInt();
        System.out.println("Donor " + donorManagement.removeDonor(donorId) + " has been removed.");
    }

    private void updateDonor() {
        scanner.nextLine();
        boolean inputValidity = false;
        Donor foundDonor = new Donor();
        int donorId = 0;

        while (!inputValidity) {
            System.out.print("Enter donor ID to update: \nEnter 0 to exit update.\n");
            donorId = scanner.nextInt();

            if (donorId == 0) {
                return;
            }
            if (donorManagement.findDonorById(donorId) != null) {
                foundDonor.setDonorId(donorId);
                foundDonor = donorManagement.findDonorById(donorId);
                inputValidity = true;
            } else {
                System.out.print("\nPlease enter an existing donor ID.\n");
                return;
            }
        }

        inputValidity = false;
        boolean exitUpdate = false;

        while (!exitUpdate || !inputValidity) {
            inputValidity = false;
            System.out.println("What would you like to update for donor " + foundDonor.getDonorName() + "?");
            System.out.println("1. Name");
            System.out.println("2. Phone Number");
            System.out.println("3. Email");
            System.out.println("4. Donor Type");
            System.out.println("5. Donated Amount");
            System.out.println("6. Exit\n");

            System.out.print("Enter your choice: ");
            int choice = scanner.nextInt();
            scanner.nextLine(); // Consume newline

            switch (choice) {
                case 1:
                    System.out.print("Enter new name: ");
                    String newName = scanner.nextLine();
                    foundDonor.setDonorName(newName);
                    inputValidity = true;

                    System.out.print("Donor name updated.\n\n");
                    break;
                case 2:
                    System.out.print("Enter new phone number: ");
                    String newPhoneNumber = scanner.nextLine();

                    inputValidity = foundDonor.setPhoneNumber(newPhoneNumber);
                    ;

                    if (!inputValidity) {
                        System.out.print("Invalid phone number.\n\n");
                    } else {
                        System.out.print("Donor phone number updated.\n\n");
                    }

                    break;
                case 3:
                    System.out.print("Enter new email: ");
                    String newEmail = scanner.nextLine();

                    inputValidity = foundDonor.setEmail(newEmail);

                    if (!inputValidity) {
                        System.out.print("Invalid email.\n\n");
                    } else {
                        System.out.print("Donor email updated.\n\n");
                    }
                    
                    break;
                case 4:
                    System.out.print("Enter new donor type (Government, Private, Public): ");
                    String newDonorType = scanner.nextLine();
                    inputValidity = foundDonor.setDonorType(newDonorType);

                    if (!inputValidity) {
                        System.out.print("Invalid donor type.\n\n");
                    } else {
                        System.out.print("Donor type updated.\n\n");
                    }
                    break;
                case 5:
                    System.out.print("Enter new donated amount: ");
                    double newAmount = scanner.nextDouble();
                    inputValidity = foundDonor.setDonatedAmount(newAmount);

                    if (!inputValidity) {
                        System.out.print("Invalid donated amount.\n\n");
                    } else {
                        System.out.print("Donated amount updated.\n\n");
                    }
                    break;
                case 6:
                    System.out.println("Exiting update.\n\n");

                    donorManagement.updateDonor(donorId, foundDonor);
                    inputValidity = true;
                    exitUpdate = true;
                    break;
                default:
                    System.out.println("Invalid choice. Please select a valid option.\n\n");
                    break;
            }
        }
    }

    private void displayDonorList() {
        System.out.println(donorManagement.getDonorList());
    }

    private void filterListByDonorName() {
        scanner.nextLine(); // Consume newline
        String donorName;
        System.out.print("\nEnter the donor name to filter: ");
        donorName = scanner.nextLine();
        System.out.println(donorManagement.getFilteredDonorList(donorName));
    }

    private void generateSummaryReport() {
        System.out.println(donorManagement.generateSummaryReport());
    }

    public static void main(String[] args) {
        DonorManagement donorManagement = new DonorManagement();
        DonorManagementBoundary donorBoundary = new DonorManagementBoundary(donorManagement);
        donorBoundary.start(); // Start the boundary interface
    }
}
