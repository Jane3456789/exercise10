public class ERyder {
    private String bikeID;
    private int batteryLevel;
    public boolean isAvailable;
    public double kmDriven;
    public static final String COMPANY_NAME = "ERyder";
    public static final double BASE_FARE = 1.0;
    public static final double PER_MINUTE_FARE = 0.5;
    private final String LINKED_ACCOUNT;
    private final String LINKED_PHONE_NUMBER;
    private int totalUsageInMinutes;
    private double totalFare;


    public ERyder(String bikeID, int batteryLevel, boolean isAvailable, double kmDriven , String linkedAccount , String linkedPhoneNumber){
        this.bikeID = bikeID;
        this.batteryLevel = batteryLevel;
        this.isAvailable = isAvailable;
        this.kmDriven = kmDriven;
        this.totalUsageInMinutes = 0;
        this.totalFare = 0.0;
        this.LINKED_ACCOUNT = linkedAccount;
        this.LINKED_PHONE_NUMBER = linkedPhoneNumber;

}
public ERyder(String bikeID, int batteryLevel, boolean isAvailable, double kmDriven,int totalUsageInMinutes, double totalFare,String linkedAccount, String linkedPhoneNumber){
        this.bikeID = bikeID;
        this.batteryLevel = batteryLevel;
        this.isAvailable = isAvailable;
        this.kmDriven = kmDriven;
        this.totalUsageInMinutes = totalUsageInMinutes;
        this.totalFare = totalFare;
        this.LINKED_ACCOUNT = linkedAccount;
        this.LINKED_PHONE_NUMBER = linkedPhoneNumber;
}
public void ride(){
    if (isAvailable && batteryLevel > 0) {
        System.out.println("The bike is available.");
    }else{
        System.out.println("The bike is not available.");
    }
}
public void printRideDetails(int usageInMinutes){
    double fare = calculateFare(usageInMinutes);
    System.out.println("Bike ID: " + bikeID);
    System.out.println("Battery Level: " + batteryLevel + "%");
    System.out.println("Is Available: " + isAvailable);
    System.out.println("KM Driven: " + kmDriven +"km");
    System.out.println("Linked Account: " + LINKED_ACCOUNT);
    System.out.println("Linked Phone Number: " + LINKED_PHONE_NUMBER);
    System.out.println("Usage in Minutes: " + usageInMinutes);
    System.out.println("Total Fare: " + fare);
}
private double calculateFare(int usageInMinutes){
    return BASE_FARE + (PER_MINUTE_FARE * usageInMinutes);
}

public void setBatteryLevel(int batteryLevel){
  if (batteryLevel >= 0 && batteryLevel <= 100){
    this.batteryLevel = batteryLevel;
  }
}
    public String getBikeID(){
        return bikeID;
    }
    public void setBikeID(String bikeID){
        this.bikeID = bikeID;
    }
    public int getBatteryLevel(){
        return batteryLevel;
    }



    
}
