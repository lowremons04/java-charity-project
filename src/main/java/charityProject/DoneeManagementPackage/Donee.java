package charityProject.DoneeManagementPackage;
//Author: ABIGAIL CHONG YUNG PING 24WMR09132
public class Donee {
    private int doneeId;
    private String doneeName;
    private DoneeContacts doneeContacts;
    private DoneeType doneeType = DoneeType.INDIVIDUAL;
    private double totalDonations;
    
    //default contructor
    public Donee(){
        this.doneeId = 0; 
        this.doneeName = "";
        this.doneeContacts = new DoneeContacts("",""); //both phone number & email
        this.totalDonations = 0.0;
    }
    
    //contructor
    public Donee(int doneeId, String doneeName, String phoneNumber, String email, double totalDonations) {
        this.doneeId = 0;
        this.doneeName = doneeName;
        this.doneeContacts = new DoneeContacts(phoneNumber, email);
        this.doneeType = DoneeType.INDIVIDUAL; //default val
        this.totalDonations = totalDonations;
    }
    
    //get&set for id
    public int getDoneeId() {
        return doneeId;
    }

    public void setDoneeId(int doneeId) {
        this.doneeId = doneeId;
    }
    
    //get&set for name
    public String getDoneeName() {
        return doneeName;
    }

    public void setDoneeName(String doneeName) {
        this.doneeName = doneeName;
    }
    
    //get&set for contacts
    public DoneeContacts getDoneeContacts() {
        return doneeContacts;
    }
    
    //set phone num
    public boolean setPhoneNumber(String phoneNumber) {
        if (phoneNumber.matches("^01[0-9]{8,9}$")) {
            doneeContacts.setPhoneNumber(phoneNumber);
            return true;
        } else {
            return false;
        }
    }
    
    //get phone num
    public String getPhoneNumber() {
        return doneeContacts.getPhoneNumber();
    }
    
    //set&get email
    public boolean setEmail(String email) {
        String emailRegex = "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$";
        if (email.matches(emailRegex)) {
            doneeContacts.setEmail(email);
            return true;
        } else {
            return false;
        }
    }

    public String getEmail() {
        return doneeContacts.getEmail();
    }

    //set & get the type
    public String getDoneeType() {
        return "" + doneeType + "";
    }

    public boolean setDoneeType(String doneeType) {
        try {
            DoneeType type = DoneeType.valueOf(doneeType.toUpperCase());
            this.doneeType = type;
            return true;
        } catch (IllegalArgumentException e) {
            return false;
        }
    }
    
    //set received amount
    public boolean addDonation(double donation) {
        if (donation > 0) {
            this.totalDonations += donation;
            return true; // Donation successfully added
        } else {
            System.out.println("Donation amount must be positive.");
            return false; // Donation failed
        }
    }
    
    //get received amount
    public double getTotalDonations() {
        return totalDonations;
    }
    
    //tostringg
    @Override
    public String toString() {
        return "\nDonee ID: " + getDoneeId()
                + "\nDonee Name: " + getDoneeName()
                + "\nDonee Type: " + getDoneeType()
                + "\nTotal Donations: RM" + getTotalDonations()
                + "\nDonee Phone Number: " + getPhoneNumber()
                + "\nDonee Email: " + getEmail() + "";
    }
    
    //class DoneeContacts
    private class DoneeContacts {
        private String phoneNumber;
        private String email;

        DoneeContacts(String phoneNumber, String email) {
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
    
    // enumoorator for DoneeType
    public enum DoneeType {
        INDIVIDUAL,
        ORGANISATION,
        FAMILY
    }
}


