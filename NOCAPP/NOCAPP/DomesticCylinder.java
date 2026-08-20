// This is a DomesticCylinder is for home LPG bookings and checks subsidy and citizenship informations. It is child class of LPGCylinder.
public class DomesticCylinder extends LPGCylinder {
    // An extra data information for domestic cylinders
    private double subsidyAmount;
    private String citizenshipNumber;
    
    // constructors to set values and checks subsidy and citizenship
    public DomesticCylinder(String cylinderId, String bookingId, double basePrice, double weight, String month, double subsidyAmount, String citizenshipNumber){
        super(cylinderId, bookingId, "Domestic", basePrice, weight, month);
        setSubsidyAmount(subsidyAmount);
        setCitizenshipNumber(citizenshipNumber);
        
        // Checks whether the subsidy amount falls within the acceptable pricing range.
        if (subsidyAmount > basePrice){
            System.out.println("Government subsidy amount (Rs. " + subsidyAmount + 
             ") cannot exceed the base price of the cylinder (Rs. " + basePrice + ").");
        }
}
// getter for subsidyAmount
public double getSubsidyAmount(){
    return subsidyAmount;
}
//setter for subsidyAmount
public void setSubsidyAmount(double subsidyAmount){
    if (subsidyAmount < 0){
        System.out.println("Subsidy amount must be 0 or a positive number.");
    }
    this.subsidyAmount = subsidyAmount;
}
//getter for citizenshipNumber
public String getCitizenshipNumber(){
    return citizenshipNumber;
}
//setter for citizenshipNumber
public void setCitizenshipNumber(String citizenshipNumber){
    if (!validateCitizenship(citizenshipNumber)){
        System.out.println("Citizenship number must be exactly 12 numeric characters.");
    }
    this.citizenshipNumber = citizenshipNumber;
}
// Check if citizenship number is 12 digits
public boolean validateCitizenship(String cid) {

    if (cid == null) {
        return false;
    }

    if (cid.length() != 12) {
        return false;
    }

    for (int i = 0; i < cid.length(); i++) {
        char ch = cid.charAt(i);

        if (!Character.isDigit(ch)) {
            return false;
        }
    }
    return true;
}
//Final price after applying subsidy
@Override
public double calculateFinalPrice() {
    double basePrice = getBasePrice();
    double finalPrice = basePrice - subsidyAmount;

    return finalPrice;
}
//print all the domestic cylinder details to display
@Override
public String display() {
    String details = "Cylinder ID: " + getCylinderId() + "\n" +
                     "Booking ID: " + getBookingId() + "\n" +
                     "Month: " + getMonth() + "\n" +
                     "Weight: " + getWeight() + " kg\n" +
                     "Base Price: Rs. " + getBasePrice() + "\n" +
                     "Subsidy: Rs. " + subsidyAmount + "\n" +
                     "Citizenship Number: " + citizenshipNumber + "\n" +
                     "Final Price: Rs. " + calculateFinalPrice();
    return details;
}
}

