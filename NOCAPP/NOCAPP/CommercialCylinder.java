//This is a Commercial Cylinder Class. It Stores commercial LPG booking information.
//It is a child class of LPG Cylinder.
public class CommercialCylinder extends LPGCylinder{
    private String businessLicense;
    private int quantity;
    
    //constructor
    public CommercialCylinder(String cylinderId, String bookingId, double basePrice, double weight, String month, String businessLicense, int quantity){
        super(cylinderId, bookingId, "Commercial", basePrice, weight, month);
        setBusinessLicense(businessLicense);
        setQuantity(quantity);
    }
    // Getter for business license
    public String getBusinessLicense() {
        return businessLicense;
    }

    // Setter for business license
    public void setBusinessLicense(String businessLicense) {
        if (businessLicense != null && !businessLicense.trim().equals("")) {
            this.businessLicense = businessLicense;
        } else {
            System.out.println("Invalid Business License.");
        }
    }

    // Getter for quantity
    public int getQuantity() {
        return quantity;
    }

    // Setter for quantity
    public void setQuantity(int quantity) {
        if (quantity > 0) {
            this.quantity = quantity;
        } else {
            System.out.println("Quantity must be greater than zero.");
        }
    }
    
    // Calculate final price after discount
    @Override
    public double calculateFinalPrice() {

        double totalAmount = getBasePrice() * quantity;
        double discount = 0;

        if (quantity >= 10) {
            discount = totalAmount * 0.05;
        }
        else if (quantity >= 5) {
            discount = totalAmount * 0.03;
        }

        return totalAmount - discount;
    }

    // Display commercial cylinder details
    @Override
    public String display() {
        double totalAmount = getBasePrice() * quantity;
        String details = "Cylinder ID: " + getCylinderId() + "\n" +
                        "Booking ID: " + getBookingId() + "\n" +
                        "Month: " + getMonth() + "\n" +
                        "Weight: " + getWeight() + " kg\n" +
                        "Price per Unit: Rs. " + getBasePrice() + "\n" +
                        "Quantity: " + quantity + "\n" +
                        "Business License: " + businessLicense + "\n" +
                        "Total Amount: Rs. " + totalAmount + "\n" +
                        "Final Amount: Rs. " + calculateFinalPrice();
        return details;
    }
}
