package charityProject;

import java.util.Scanner;
import charityProject.DonorManagementPackage.DonorManagement;
import charityProject.DonorManagementPackage.DonorManagementBoundary;

import charityProject.DoneeManagementPackage.DoneeManagement;
import charityProject.DoneeManagementPackage.DoneeManagementBoundary;

import charityProject.EventManagementPackage.EventManagement;
import charityProject.EventManagementPackage.EventManagementBoundary;

import charityProject.DonationDistributionPackage.DonationDistributionManager;
import charityProject.DonationDistributionPackage.DonationDistributionBoundary;
import charityProject.DoneeManagementPackage.Donee;

import charityProject.VolunteerManagementPackage.VolunteerManagement;
import charityProject.VolunteerManagementPackage.VolunteerManagementBoundary;

public class Main {

    public static void main(String args[]) {
        Scanner scanner = new Scanner(System.in);
        int choice = 0;

        DonorManagement donorManagement = new DonorManagement();
        DonorManagementBoundary donorBoundary = new DonorManagementBoundary(donorManagement);

        DoneeManagement doneeManagement = new DoneeManagement();
        DoneeManagementBoundary doneeBoundary = new DoneeManagementBoundary(doneeManagement);

        EventManagement eventManagement = new EventManagement();
        EventManagementBoundary eventManagementBoundary = new EventManagementBoundary(eventManagement);

        DonationDistributionManager distributionManager = new DonationDistributionManager();

        // Then start the distribution boundary interface
        DonationDistributionBoundary distributionBoundary = new DonationDistributionBoundary(distributionManager, doneeManagement);

        VolunteerManagement volunteerManagement = new VolunteerManagement();
        VolunteerManagementBoundary volunteerBoundary = new VolunteerManagementBoundary(volunteerManagement);

        // Add a donee first
        Donee donee = new Donee();
        donee.setDoneeId(1);
        donee.setDoneeName("Sample Donee");
        donee.setPhoneNumber("0101234567");
        donee.setEmail("donee@example.com");
        donee.setDoneeType("Individual");
        doneeManagement.addDonee(donee);

        while (choice != 6) {
            System.out.println("\nCharity Management System");
            System.out.println("1. Access donor management subsystem");
            System.out.println("2. Access donee management subsystem");
            System.out.println("3. Access event management subsystem");
            System.out.println("4. Access donation distribution subsystem");
            System.out.println("5. Access volunteer management subsystem");
            System.out.println("6. Exit system.");
            System.out.print("\nEnter your choice (1-6): ");
            choice = scanner.nextInt();

            switch (choice) {
                case 1:
                    donorBoundary.start(); // Start the donor management interface
                    break;

                case 2:
                    doneeBoundary.start(); // Start the donee management interface
                    break;

                case 3:

                    eventManagementBoundary.start(); // Start the donation management interface
                    break;

                case 4:
                    distributionBoundary.start(); // Start the boundary interface
                    break;

                case 5:

                    volunteerBoundary.selection(); // Start the volunteer management interface
                    break;

                case 6:
                    System.out.println("Exiting the system...");
                    break;

                default:
                    System.out.println("Invalid choice. Please enter a number between 1 and 6.");
            }
        }

        scanner.close();
    }
}
