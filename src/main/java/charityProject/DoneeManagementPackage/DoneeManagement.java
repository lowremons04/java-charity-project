package charityProject.DoneeManagementPackage;
//Author: ABIGAIL CHONG YUNG PING 24WMR09132

import charityProject.ADT.LinkedStack;

public class DoneeManagement {

    private final LinkedStack<Donee> doneeList = new LinkedStack<>();
    private int currentDoneeId = 0;

    //add donee
    public String addDonee(Donee donee) {
        donee.setDoneeId(newDoneeId());
        doneeList.push(donee);
        return "\nDonee added successfully." + doneeList.peek().toString();
    }

    //remove donee
    public String removeDonee(int doneeId) {
        LinkedStack<Donee> tempLinkedStack = new LinkedStack<>();
        String removedDonee = "Donee not found.";

        while (!doneeList.isEmpty()) {
            Donee donee = doneeList.pop();
            if (donee.getDoneeId() == doneeId) {
                removedDonee = donee.getDoneeName();
                break;
            }
            tempLinkedStack.push(donee);
        }
        while (!tempLinkedStack.isEmpty()) {
            doneeList.push(tempLinkedStack.pop());
        }
        return removedDonee;
    }

    //update ye donee
    public String updateDonee(int doneeId, Donee donee) {
        LinkedStack<Donee> tempLinkedStack = new LinkedStack<>();
        String result = "Donee not found.";

        //need to check through if they exist
        while (!doneeList.isEmpty()) {
            Donee existingDonee = doneeList.pop();
            if (existingDonee.getDoneeId() == doneeId) {
                existingDonee.setDoneeName(donee.getDoneeName());
                existingDonee.setPhoneNumber(donee.getPhoneNumber());
                existingDonee.setEmail(donee.getEmail());
                existingDonee.setDoneeType(donee.getDoneeType());
                existingDonee.addDonation(donee.getTotalDonations());
                result = "Donee details of " + existingDonee.getDoneeName() + " have been updated.";
                break;
            }
            tempLinkedStack.push(existingDonee);
        }

        while (!tempLinkedStack.isEmpty()) {
            doneeList.push(tempLinkedStack.pop());
        }

        return result;
    }

    //try to filter through following which they are (individual, organisation or family)
    public Donee findDoneeById(int doneeId) {
        LinkedStack<Donee> tempLinkedStack = new LinkedStack<>();
        Donee foundDonee = null;

        while (!doneeList.isEmpty()) {
            Donee existingDonee = doneeList.pop();
            if (existingDonee.getDoneeId() == doneeId) {
                foundDonee = existingDonee;
            }
            tempLinkedStack.push(existingDonee);
            break;
        }

        while (!tempLinkedStack.isEmpty()) {
            doneeList.push(tempLinkedStack.pop());
        }

        return foundDonee;
    }

    // list donees with all donations made?
    public String getDoneeList() {
        LinkedStack<Donee> tempLinkedStack = new LinkedStack<>();
        StringBuilder doneeListStr = new StringBuilder();

        // Header of the table
        doneeListStr.append(String.format("%-10s %-20s %-20s %-15s %-15s %-30s%n", "Donee ID", "Donee Name", "Donee Type", "Total Donations", "Phone Number", "Email"));
        doneeListStr.append(String.format("%-10s %-20s %-20s %-15s %-15s %-30s%n", "--------", "----------", "----------", "---------------", "------------", "-----"));

        // Process stack and build the string
        while (!doneeList.isEmpty()) {
            Donee donee = doneeList.pop();
            doneeListStr.append(String.format("%-10d %-20s %-20s %-15.2f %-15s %-30s%n",
                    donee.getDoneeId(),
                    donee.getDoneeName(),
                    donee.getDoneeType(),
                    donee.getTotalDonations(),
                    donee.getPhoneNumber(),
                    donee.getEmail()));
            tempLinkedStack.push(donee);
        }

        // Restore the original stack order
        while (!tempLinkedStack.isEmpty()) {
            doneeList.push(tempLinkedStack.pop());
        }

        return doneeListStr.toString();
    }

    private int newDoneeId() {
        currentDoneeId++;
        return currentDoneeId;
    }

    //filter by category/type
    public String getFilteredDoneeList(String type) {

        if (doneeList.isEmpty()) {
            System.out.println("The stack is empty.\n");
        }
        LinkedStack<Donee> tempLinkedStack = new LinkedStack<>();
        StringBuilder doneeListStr = new StringBuilder();

        // Header of the table
        doneeListStr.append(String.format("%-10s %-20s %-20s %-15s %-15s %-30s%n",
                "Donee ID", "Donee Name", "Donee Type", "Donated Amount", "Phone Number", "Email"));
        doneeListStr.append(String.format("%-10s %-20s %-20s %-15s %-15s %-30s%n",
                "--------", "----------", "----------", "--------------", "------------", "-----"));

        // Process stack and build the string
        while (!doneeList.isEmpty()) {
            Donee donee = doneeList.pop();
            // Case-insensitive comparison for donee type
            if (donee.getDoneeType().equalsIgnoreCase(type)) {
                doneeListStr.append(String.format("%-10d %-20s %-20s %-15.2f %-15s %-30s%n",
                        donee.getDoneeId(),
                        donee.getDoneeName(),
                        donee.getDoneeType(),
                        donee.getTotalDonations(),
                        donee.getPhoneNumber(),
                        donee.getEmail()));
            }
            tempLinkedStack.push(donee);
        }

        // Restore the original stack order
        while (!tempLinkedStack.isEmpty()) {
            doneeList.push(tempLinkedStack.pop());
        }

        return doneeListStr.toString();
    }

// Generate summary reports with more statistics
    public String generateSummaryReport() {
        LinkedStack<Donee> tempLinkedStack = new LinkedStack<>();
        StringBuilder report = new StringBuilder();

        double totalDonations = 0;
        int doneeCount = 0;
        int individualCount = 0;
        int organisationCount = 0;
        int familyCount = 0;
        double highestDonation = Double.MIN_VALUE;
        double lowestDonation = Double.MAX_VALUE;

        while (!doneeList.isEmpty()) {
            Donee donee = doneeList.pop();
            double doneeDonation = donee.getTotalDonations();
            totalDonations += doneeDonation;
            doneeCount++;

            // Count donees by category
            switch (donee.getDoneeType().toLowerCase()) {
                case "individual":
                    individualCount++;
                    break;
                case "organisation":
                    organisationCount++;
                    break;
                case "family":
                    familyCount++;
                    break;
            }

            // Track highest and lowest donations
            if (doneeDonation > highestDonation) {
                highestDonation = doneeDonation;
            }
            if (doneeDonation < lowestDonation) {
                lowestDonation = doneeDonation;
            }

            tempLinkedStack.push(donee);
        }

        // Calculate average donation
        double averageDonation = doneeCount == 0 ? 0 : totalDonations / doneeCount;

        // Restore the stack
        while (!tempLinkedStack.isEmpty()) {
            doneeList.push(tempLinkedStack.pop());
        }

        // Build the report
        report.append("\n\nDONEE SUMMARY REPORT\n");
        report.append("Total Donees: ").append(doneeCount).append("\n");
        report.append("Total Donations: RM").append(totalDonations).append("\n");
        report.append("Average Donation: RM").append(averageDonation).append("\n");
        report.append("Highest Donation: RM").append(highestDonation).append("\n");
        report.append("Lowest Donation: RM").append(lowestDonation).append("\n");
        report.append("Donee Type Breakdown:\n");
        report.append("  - Individuals: ").append(individualCount).append("\n");
        report.append("  - Organisations: ").append(organisationCount).append("\n");
        report.append("  - Families: ").append(familyCount).append("\n");

        return report.toString();
    }

}
