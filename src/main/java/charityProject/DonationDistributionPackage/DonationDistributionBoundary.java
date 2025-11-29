package charityProject.DonationDistributionPackage;
//AUTHOR: ABBEL LEOWANDAY MODUYING
import charityProject.DoneeManagementPackage.DoneeManagement;
import charityProject.DoneeManagementPackage.Donee;

import java.util.Scanner;

public class DonationDistributionBoundary {

    private DonationDistributionManager distributionManager;
    private DoneeManagement doneeManagement;
    private Scanner scanner;

    public DonationDistributionBoundary(DonationDistributionManager distributionManager, DoneeManagement doneeManagement) {
        this.distributionManager = distributionManager;
        this.doneeManagement = doneeManagement;
        this.scanner = new Scanner(System.in);
    }

    public void start() {
        int choice;
        do {
            displayMenu();
            choice = getUserChoice();
            handleChoice(choice);
        } while (choice != 6); // Exit
    }

    private void displayMenu() {
        System.out.println("\nDonation Distribution Management");
        System.out.println("1. Add Donation Distribution");
        System.out.println("2. Remove Donation Distribution");
        System.out.println("3. Update Donation Distribution");
        System.out.println("4. Display Distribution List");
        System.out.println("5. Generate Summary Report");
        System.out.println("6. Exit");
        System.out.print("Enter your choice: ");
    }

    private int getUserChoice() {
        return scanner.nextInt();
    }

    private void handleChoice(int choice) {
        switch (choice) {
            case 1:
                addDistribution();
                break;
            case 2:
                removeDistribution();
                break;
            case 3:
                updateDistribution();
                break;
            case 4:
                displayDistributionList();
                break;
            case 5:
                generateSummaryReport();
                break;
            case 6:
                System.out.println("Exiting...");
                break;
            default:
                System.out.println("Invalid choice. Please try again.");
        }
    }

    private void addDistribution() {
        scanner.nextLine(); // Consume newline
        System.out.print("Enter distribution date: ");
        String date = scanner.nextLine();

        System.out.print("Enter donee ID: ");
        int doneeId = scanner.nextInt();
        scanner.nextLine(); // Consume newline

        Donee donee = doneeManagement.findDoneeById(doneeId);
        if (donee == null) {
            System.out.println("Donee not found. Please enter a valid donee ID.");
            return;
        }

        DonationDistribution distribution = new DonationDistribution(0, date, donee);

        boolean addMoreItems = true;
        while (addMoreItems) {
            System.out.print("Select item (1: Clothes, 2: Stationeries, 3: Foods): ");
            int itemChoice = scanner.nextInt();
            scanner.nextLine(); // Consume newline

            DonationDistribution.ItemType itemType = null;
            switch (itemChoice) {
                case 1:
                    itemType = DonationDistribution.ItemType.CLOTHES;
                    break;
                case 2:
                    itemType = DonationDistribution.ItemType.STATIONERIES;
                    break;
                case 3:
                    itemType = DonationDistribution.ItemType.FOODS;
                    break;
                default:
                    System.out.println("Invalid choice. Please select a valid item type.");
                    continue;
            }

            System.out.print("Enter quantity for " + itemType + ": ");
            int quantity = scanner.nextInt();
            scanner.nextLine(); // Consume newline

            distribution.addItem(itemType, quantity);

            System.out.print("Do you want to add more items? (yes/no): ");
            String response = scanner.nextLine().trim().toLowerCase();
            addMoreItems = response.equals("yes");
        }

        System.out.println(distributionManager.addDistribution(distribution));
    }

    private void removeDistribution() {
        System.out.print("Enter distribution ID to remove: ");
        int distributionId = scanner.nextInt();
        System.out.println(distributionManager.removeDistribution(distributionId));
    }

    private void updateDistribution() {
        System.out.print("Enter distribution ID to update: ");
        int distributionId = scanner.nextInt();
        scanner.nextLine(); // Consume newline

        System.out.print("Enter new distribution date: ");
        String newDate = scanner.nextLine();

        System.out.print("Enter new donee ID: ");
        int newDoneeId = scanner.nextInt();
        scanner.nextLine(); // Consume newline

        Donee newDonee = doneeManagement.findDoneeById(newDoneeId);
        if (newDonee == null) {
            System.out.println("Donee not found. Please enter a valid donee ID.");
            return;
        }

        DonationDistribution updatedDistribution = new DonationDistribution(distributionId, newDate, newDonee);

        boolean addMoreItems = true;
        while (addMoreItems) {
            System.out.print("Select item (1: Clothes, 2: Stationeries, 3: Foods): ");
            int itemChoice = scanner.nextInt();
            scanner.nextLine(); // Consume newline

            DonationDistribution.ItemType itemType = null;
            switch (itemChoice) {
                case 1:
                    itemType = DonationDistribution.ItemType.CLOTHES;
                    break;
                case 2:
                    itemType = DonationDistribution.ItemType.STATIONERIES;
                    break;
                case 3:
                    itemType = DonationDistribution.ItemType.FOODS;
                    break;
                default:
                    System.out.println("Invalid choice. Please select a valid item type.");
                    continue;
            }

            System.out.print("Enter quantity for " + itemType + ": ");
            int quantity = scanner.nextInt();
            scanner.nextLine(); // Consume newline

            updatedDistribution.addItem(itemType, quantity);

            System.out.print("Do you want to add more items? (yes/no): ");
            String response = scanner.nextLine().trim().toLowerCase();
            addMoreItems = response.equals("yes");
        }

        System.out.println(distributionManager.updateDistribution(distributionId, updatedDistribution));
    }

    private void displayDistributionList() {
        System.out.println(distributionManager.getDistributionList());
    }

    private void generateSummaryReport() {
        System.out.println(distributionManager.generateSummaryReport());
    }

    public static void main(String[] args) {
        DoneeManagement doneeManagement = new DoneeManagement();
        DonationDistributionManager distributionManager = new DonationDistributionManager();

        // Add a donee first
        Donee donee = new Donee();
        donee.setDoneeId(1);
        donee.setDoneeName("Sample Donee");
        donee.setPhoneNumber("0101234567");
        donee.setEmail("donee@example.com");
        donee.setDoneeType("Individual");
        doneeManagement.addDonee(donee);

        // Then start the distribution boundary interface
        DonationDistributionBoundary distributionBoundary = new DonationDistributionBoundary(distributionManager, doneeManagement);
        distributionBoundary.start(); // Start the boundary interface
    }
}
