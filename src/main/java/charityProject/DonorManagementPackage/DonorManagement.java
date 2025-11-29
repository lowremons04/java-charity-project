package charityProject.DonorManagementPackage;
//Author: LOW JIA YUAN 24WMR09234
import charityProject.DonorManagementPackage.Donor;
import charityProject.ADT.LinkedStack;

/**
 *
 * @author 60113
 */
public class DonorManagement {

    private final LinkedStack<Donor> donorList = new LinkedStack<>();
    private int currentDonorId = 0;

    public String addDonor(Donor donor) {
        donor.setDonorId(newDonorId());
        donorList.push(donor);
        return "\nDonor added successfully." + donorList.peek().toString();
    }

    public String removeDonor(int donorId) {
        LinkedStack<Donor> tempLinkedStack = new LinkedStack<>();
        String removedDonor = "Donor not found."; //default message if donor not found

        while (!donorList.isEmpty()) {
            Donor donor = donorList.pop();
            if (donor.getDonorId() == donorId) {
                removedDonor = donor.getDonorName();
                break; // Exit loop once the donor is found and removed
            }
            tempLinkedStack.push(donor); // Move other donors to temp stack
        }

        while (!tempLinkedStack.isEmpty()) {
            donorList.push(tempLinkedStack.pop());
        }

        return removedDonor;
    }

    public String updateDonor(int donorId, Donor donor) {
        LinkedStack<Donor> tempLinkedStack = new LinkedStack<>();
        String result = "Donor not found."; // Default message

        while (!donorList.isEmpty()) {
            Donor existingDonor = donorList.pop();
            if (existingDonor.getDonorId() == donorId) {
                existingDonor.setDonorName(donor.getDonorName());
                existingDonor.setPhoneNumber(donor.getPhoneNumber());
                existingDonor.setEmail(donor.getEmail());
                existingDonor.setDonorType(donor.getDonorType());
                existingDonor.setDonatedAmount(donor.getDonatedAmount());
                result = "Donor details of " + existingDonor.getDonorName() + " have been updated.";
                tempLinkedStack.push(existingDonor); // Move other donors to temp stack
                break; // Exit loop once the donor is found and updated
            }
            tempLinkedStack.push(existingDonor); // Move other donors to temp stack
        }

        // Restore the original stack order
        while (!tempLinkedStack.isEmpty()) {
            donorList.push(tempLinkedStack.pop());
        }

        return result;
    }

    public String getDonorList() {
        LinkedStack<Donor> tempLinkedStack = new LinkedStack<>();
        StringBuilder donorListStr = new StringBuilder();

        // Header of the table
        donorListStr.append(String.format("%-10s %-20s %-20s %-15s %-15s %-30s%n", "\nDonor ID", "Donor Name", "Donor Type", "Donated Amount", "Phone Number", "Email"));
        donorListStr.append(String.format("%-10s %-20s %-20s %-15s %-15s %-30s%n", "--------", "----------", "----------", "--------------", "------------", "-----"));

        // Process stack and build the string
        while (!donorList.isEmpty()) {
            Donor donor = donorList.pop();
            donorListStr.append(String.format("%-10d %-20s %-20s %-15.2f %-15s %-30s%n",
                    donor.getDonorId(),
                    donor.getDonorName(),
                    donor.getDonorType(),
                    donor.getDonatedAmount(),
                    donor.getPhoneNumber(),
                    donor.getEmail()));
            tempLinkedStack.push(donor);
        }

        // Restore the original stack order
        while (!tempLinkedStack.isEmpty()) {
            donorList.push(tempLinkedStack.pop());
        }

        return donorListStr.toString();
    }

    private int newDonorId() {
        currentDonorId++;
        return currentDonorId;
    }

    public Donor findDonorById(int donorId) {
        LinkedStack<Donor> tempLinkedStack = new LinkedStack<>();
        Donor foundDonor = null;

        while (!donorList.isEmpty()) {
            Donor existingDonor = donorList.pop();
            if (existingDonor.getDonorId() == donorId) {
                foundDonor = existingDonor;
            }
            tempLinkedStack.push(existingDonor);
        }

        // Restore the original stack order
        while (!tempLinkedStack.isEmpty()) {
            donorList.push(tempLinkedStack.pop());
        }

        return foundDonor;
    }

    public String getFilteredDonorList(String donorName) {

        if (donorList.isEmpty()) {
            System.out.println("The stack is empty.\n");
        }
        LinkedStack<Donor> tempLinkedStack = new LinkedStack<>();
        StringBuilder donorListStr = new StringBuilder();

        // Header of the table
        donorListStr.append(String.format("%-10s %-20s %-20s %-15s %-15s %-30s%n",
                "\nDonor ID", "Donor Name", "Donor Type", "Donated Amount", "Phone Number", "Email"));
        donorListStr.append(String.format("%-10s %-20s %-20s %-15s %-15s %-30s%n",
                "--------", "----------", "----------", "--------------", "------------", "-----"));

        // Process stack and build the string
        while (!donorList.isEmpty()) {
            Donor donor = donorList.pop();
            // Case-insensitive comparison for donor type
            if (donor.getDonorName().equalsIgnoreCase(donorName)) {
                donorListStr.append(String.format("%-10d %-20s %-20s %-15.2f %-15s %-30s%n",
                        donor.getDonorId(),
                        donor.getDonorName(),
                        donor.getDonorType(),
                        donor.getDonatedAmount(),
                        donor.getPhoneNumber(),
                        donor.getEmail()));
            }
            tempLinkedStack.push(donor);
        }

        // Restore the original stack order
        while (!tempLinkedStack.isEmpty()) {
            donorList.push(tempLinkedStack.pop());
        }

        return donorListStr.toString();
    }

    public String generateSummaryReport() {
        if (donorList.isEmpty()) {
            return "No donors available for the summary report.";
        }

        LinkedStack<Donor> tempLinkedStack = new LinkedStack<>();
        int totalDonors = 0;
        double totalDonatedAmount = 0.0;
        int governmentDonors = 0;
        int privateDonors = 0;
        int publicDonors = 0;

        // Process stack and calculate summary statistics
        while (!donorList.isEmpty()) {
            Donor donor = donorList.pop();
            totalDonors++;
            totalDonatedAmount += donor.getDonatedAmount();

            // Count donors by type
            switch (donor.getDonorType().toLowerCase()) {
                case "government":
                    governmentDonors++;
                    break;
                case "private":
                    privateDonors++;
                    break;
                case "public":
                    publicDonors++;
                    break;
            }

            tempLinkedStack.push(donor);
        }

        // Restore the original stack order
        while (!tempLinkedStack.isEmpty()) {
            donorList.push(tempLinkedStack.pop());
        }

        // Calculate average donation amount
        double averageDonation = totalDonatedAmount / totalDonors;

        // Build the summary report
        StringBuilder summaryReport = new StringBuilder();
        summaryReport.append("\nDonor Summary Report\n");
        summaryReport.append("=====================\n");
        summaryReport.append("Total Donors: ").append(totalDonors).append("\n");
        summaryReport.append("Total Donated Amount: RM").append(String.format("%.2f", totalDonatedAmount)).append("\n");
        summaryReport.append("Average Donation Amount: RM").append(String.format("%.2f", averageDonation)).append("\n");
        summaryReport.append("\nDonor Type Breakdown:\n");
        summaryReport.append("Government Donors: ").append(governmentDonors).append("\n");
        summaryReport.append("Private Donors: ").append(privateDonors).append("\n");
        summaryReport.append("Public Donors: ").append(publicDonors).append("\n");

        return summaryReport.toString();
    }
}
