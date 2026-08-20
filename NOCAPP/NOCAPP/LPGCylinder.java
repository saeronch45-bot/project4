// This is the abstract or parent class for information about LPG cylinder data. The reason it is so that LPG cylinder data objects can be saved and then loaded when they are needed.

public abstract class LPGCylinder {
    //cylinder informations
    private String cylinderId;
    private String bookingId;
    private String cylinderType; //Domestic or commercial where customers can choose
    private double basePrice;
    private double weight; //kg value like 14.2 or 19.0 Where customers can select
    private String month;
    
    //constructor for common cylinder data
    public LPGCylinder(String cylinderId, String bookingId, String cylinderType, double basePrice, double weight, String month) {
        setCylinderId(cylinderId); // uses a setter to validate the data
        setBookingId(bookingId);
        setCylinderType(cylinderType);
        setBasePrice(basePrice);
        setWeight(weight);
        setMonth(month);
    }
    
    //getter and setter methods
    public String getCylinderId(){
        return cylinderId;
    }
    
    public void setCylinderId(String cylinderId){
        this.cylinderId = cylinderId;
    }
    
    public String  getBookingId(){
        return bookingId;
    }
    
    public void setBookingId(String bookingId){
        this.bookingId = bookingId;
    }
    
    public String getCylinderType(){
        return cylinderType;
    }
    
    public void setCylinderType(String cylinderType){
        this.cylinderType = cylinderType;
    }
    
    public double getBasePrice(){
        return basePrice;
    }
    
    public void setBasePrice(double basePrice){
        this.basePrice = basePrice;
    }
    
    public double getWeight(){
        return weight;
    }
    
    public void setWeight(double weight){
        this.weight = weight;
    }
    
    public String getMonth() {
        return month;
    }
    
    public void setMonth(String month){
        this.month = month;
    }
    
    public String getBookingMonth() {
        return month;
    }
    
    //calculations 
    public abstract double calculateFinalPrice();
    public abstract String display();
    
}