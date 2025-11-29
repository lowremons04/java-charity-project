package charityProject.DonationDistributionPackage;
//AUTHOR: ABBEL LEOWANDAY MODUYING 24WMR09131
import java.util.Map;
import charityProject.ADT.LinkedStack;


public class DonationDistributionManager {
    private final LinkedStack<DonationDistribution> distributionList = new LinkedStack<>();
    private int currentDistributionId = 0;

    // Add a new donation distribution
    public String addDistribution(DonationDistribution distribution) {
        distribution.setDistributionId(newDistributionId());
        distributionList.push(distribution);
        return "Distribution added successfully.\n" + distributionList.peek().toString();
    }

    // Remove a distribution by ID
    public String removeDistribution(int distributionId) {
        LinkedStack<DonationDistribution> tempStack = new LinkedStack<>();
        String removedDistribution = "Distribution not found.";

        while (!distributionList.isEmpty()) {
            DonationDistribution distribution = distributionList.pop();
            if (distribution.getDistributionId() == distributionId) {
                removedDistribution = "Distribution with ID " + distributionId + " removed.";
                break;
            }
            tempStack.push(distribution);
        }

        while (!tempStack.isEmpty()) {
            distributionList.push(tempStack.pop());
        }

        return removedDistribution;
    }

    // Update a distribution by ID
public String updateDistribution(int distributionId, DonationDistribution updatedDistribution) {
    LinkedStack<DonationDistribution> tempStack = new LinkedStack<>();
    String result = "Distribution not found.";

    while (!distributionList.isEmpty()) {
        DonationDistribution distribution = distributionList.pop();
        if (distribution.getDistributionId() == distributionId) {
            // Update the donee and date
            distribution.setDonee(updatedDistribution.getDonee());
            distribution.setDistributionDate(updatedDistribution.getDistributionDate());

            // Merge the distributed items
            for (Map.Entry<DonationDistribution.ItemType, Integer> entry : updatedDistribution.getDistributedItems().entrySet()) {
                distribution.addItem(entry.getKey(), entry.getValue()); // This will add or update the quantity
            }

            result = "Distribution with ID " + distributionId + " updated.";
            break;
        }
        tempStack.push(distribution);
    }

    while (!tempStack.isEmpty()) {
        distributionList.push(tempStack.pop());
    }

    return result;
}

    public String getDistributionList() {
    LinkedStack<DonationDistribution> tempStack = new LinkedStack<>();
    StringBuilder distributionListStr = new StringBuilder();

    // Header of the table
    distributionListStr.append(String.format("%-15s %-10s %-15s %-20s %-10s %-15s%n", 
        "Distribution ID", "Donee ID", "Donee Name", "Distributed Items", "Quantity", "Date"));
    distributionListStr.append(String.format("%-15s %-10s %-15s %-20s %-10s %-15s%n", 
        "---------------", "--------", "------------", "----------------", "--------", "------------"));

    while (!distributionList.isEmpty()) {
        DonationDistribution distribution = distributionList.pop();
        // Get the donee ID
        int doneeId = distribution.getDonee().getDoneeId();
        String doneeName = distribution.getDonee().getDoneeName();
        String distributionDate = distribution.getDistributionDate();

        for (Map.Entry<DonationDistribution.ItemType, Integer> entry : distribution.getDistributedItems().entrySet()) {
            distributionListStr.append(String.format("%-15d %-10d %-15s %-20s %-10d %-15s%n",
                    distribution.getDistributionId(),
                    doneeId,
                    doneeName,
                    entry.getKey(),
                    entry.getValue(),
                    distributionDate));
        }
        tempStack.push(distribution);
    }

    while (!tempStack.isEmpty()) {
        distributionList.push(tempStack.pop());
    }

    return distributionListStr.toString();
}
    public String generateSummaryReport() {
    LinkedStack<DonationDistribution> tempStack = new LinkedStack<>();
    StringBuilder report = new StringBuilder();

    int totalDistributions = 0;
    int totalItemsDistributed = 0;

    // Header for the summary report
    report.append("\n\nDISTRIBUTION SUMMARY REPORT\n");
    report.append(String.format("%-15s %-10s %-15s %-10s %-14s %-8s %-10s %-15s%n", 
        "Distribution ID", "Donee ID", "Donee Name", "Clothes", "Stationeries", "Food", "Total", "Date"));
    report.append(String.format("%-15s %-10s %-15s %-10s %-10s %-8s %-10s %-15s%n", 
        "---------------", "--------", "------------", "--------", "--------------", "-----", "-----", "------------"));

    while (!distributionList.isEmpty()) {
        DonationDistribution distribution = distributionList.pop();
        totalDistributions++;

        // Extract item quantities
        int clothesQty = distribution.getDistributedItems().getOrDefault(DonationDistribution.ItemType.CLOTHES, 0);
        int stationeriesQty = distribution.getDistributedItems().getOrDefault(DonationDistribution.ItemType.STATIONERIES, 0);
        int foodQty = distribution.getDistributedItems().getOrDefault(DonationDistribution.ItemType.FOODS, 0);
        int totalQty = clothesQty + stationeriesQty + foodQty;
        String distributionDate = distribution.getDistributionDate();

        // Append distribution details to the report
        report.append(String.format("%-15d %-10d %-15s %-10d %-15d %-8d %-10d %-15s%n",
                distribution.getDistributionId(),
                distribution.getDonee().getDoneeId(),
                distribution.getDonee().getDoneeName(),
                clothesQty,
                stationeriesQty,
                foodQty,
                totalQty,
                distributionDate));
        
        totalItemsDistributed += totalQty; // Sum the quantities
        tempStack.push(distribution);
    }

    while (!tempStack.isEmpty()) {
        distributionList.push(tempStack.pop());
    }

    // Append totals to the report
    report.append("\nTotal Distributions: ").append(totalDistributions).append("\n");
    report.append("Total Items Distributed: ").append(totalItemsDistributed).append("\n");

    return report.toString();
}

    private int newDistributionId() {
        currentDistributionId++;
        return currentDistributionId;
    }
}
