package charityProject.DonorManagementPackage;
//Author: LOW JIA YUAN 24WMR09234
public class Donor {

    private int donorId;
    private String donorName;
    private DonorContacts donorContacts;
    private DonorType donorType = DonorType.PUBLIC;
    private double donatedAmount;

    // No-argument constructor
    public Donor() {
        this.donorId = 0; // or some default value
        this.donorName = "";
        this.donorContacts = new DonorContacts("", ""); // Default to empty values
        this.donorType = DonorType.PUBLIC; // Default value or use a placeholder
        this.donatedAmount = 0.0; // Default value
    }
    

    // Constructor
    public Donor(int donorId, String donorName, String phoneNumber, String email, double donatedAmount) {
        this.donorId = donorId;
        this.donorName = donorName;
        this.donorContacts = new DonorContacts(phoneNumber, email);
        this.donatedAmount = donatedAmount;
    }

    // Getter and Setter for donorId
    public int getDonorId() {
        return donorId;
    }

    public void setDonorId(int donorId) {
        this.donorId = donorId;
    }

    // Getter and Setter for donorName
    public String getDonorName() {
        return donorName;
    }

    public void setDonorName(String donorName) {
        this.donorName = donorName;
    }

    // Getter and Setter for donorContacts
    public DonorContacts getDonorContacts() {
        return donorContacts;
    }

    // Setter for PhoneNumber
    public boolean setPhoneNumber(String phoneNumber) {

        // Check if the phone number is valid
        if (phoneNumber.matches("^01[0-9]{8,9}$")) {
            donorContacts.setPhoneNumber(phoneNumber);
            return true;
        } else {
            // Invalid phone number format
            return false;
        }
    }

    public String getPhoneNumber() {
        return donorContacts.getPhoneNumber();
    }

    // Setter for Email
    public boolean setEmail(String email) {
        String emailRegex = "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$";

        // Check if the email matches the regex pattern
        if (email.matches(emailRegex)) {
            donorContacts.setEmail(email);
            return true;
        } else {
            // Invalid email format
            return false;
        }
    }

    public String getEmail() {
        return donorContacts.getEmail();
    }

    public String getDonorType() {
        return "" + donorType + "";
    }

    public boolean setDonorType(String donorType) {

        try {
            DonorType type = DonorType.valueOf(donorType.toUpperCase());
            this.donorType = type;
            return true;
        } catch (IllegalArgumentException e) {
            return false;
        }

    }

    public boolean setDonatedAmount(double donatedAmount) {
        if (donatedAmount <= 0) {
            return false;
        }
        this.donatedAmount = donatedAmount;
        return true;
    }

    public double getDonatedAmount() {
        return donatedAmount;
    }

    @Override
    public String toString() {
        return "\nDonor ID: " + getDonorId()
                + "\nDonor Name: " + getDonorName()
                + "\nDonor Type: " + getDonorType()
                + "\n Donated Amount: RM" + getDonatedAmount()
                + "\nDonor Phone Number: " + getDonorContacts().getPhoneNumber()
                + "\nDonor Email: " + getDonorContacts().getEmail() + "";
    }

    // Inner class DonorContacts with Getter and Setter methods
    private class DonorContacts {

        private String phoneNumber;
        private String email;

        DonorContacts(String phoneNumber, String email) {
            this.phoneNumber = phoneNumber;
            this.email = email;
        }

        public String getPhoneNumber() {
            if (phoneNumber == null) {
                return "Phone Number not set";
            }
            return "" + phoneNumber + "";
        }

        public void setPhoneNumber(String phoneNumber) {
            this.phoneNumber = phoneNumber;
        }

        public String getEmail() {
            if (email == null) {
                return "Email not set";
            }
            return email;
        }

        public void setEmail(String email) {
            this.email = email;
        }
    }

    public enum DonorType {
        GOVERNMENT,
        PRIVATE,
        PUBLIC
    }
}
