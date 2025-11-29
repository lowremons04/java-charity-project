package charityProject.DonationDistributionPackage;
//AUTHOR: ABBEL LEOWANDAY MODUYING 24WMR09131
import java.util.HashMap;
import java.util.Map;

import charityProject.DoneeManagementPackage.Donee;

public class DonationDistribution {

    public enum ItemType {
        CLOTHES, STATIONERIES, FOODS
    }

    private int distributionId;
    private String distributionDate;
    private Donee donee;
    private Map<ItemType, Integer> distributedItems;

    // Constructor
    public DonationDistribution(int distributionId, String distributionDate, Donee donee) {
        this.distributionId = distributionId;
        this.distributionDate = distributionDate;
        this.donee = donee;
        this.distributedItems = new HashMap<>();
    }

    // Getters and Setters
    public int getDistributionId() {
        return distributionId;
    }

    public void setDistributionId(int distributionId) {
        this.distributionId = distributionId;
    }

    public String getDistributionDate() {
        return distributionDate;
    }

    public void setDistributionDate(String distributionDate) {
        this.distributionDate = distributionDate;
    }

    public Donee getDonee() {
        return donee;
    }

    public void setDonee(Donee donee) {
        this.donee = donee;
    }

    public Map<ItemType, Integer> getDistributedItems() {
        return distributedItems;
    }

    // Add a distributed item
    public void addItem(ItemType item, int quantity) {
        distributedItems.put(item, distributedItems.getOrDefault(item, 0) + quantity);
    }

    // Remove a distributed item
    public boolean removeItem(ItemType item) {
        return distributedItems.remove(item) != null;
    }

    @Override
    public String toString() {
        return "Distribution ID: " + distributionId + "\n" +
               "Distribution Date: " + distributionDate + "\n" +
               "Donee: " + donee.getDoneeName() + "\n" +
               "Distributed Items: " + distributedItems.toString();
    }
}
