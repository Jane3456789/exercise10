import java.time.LocalDateTime;
import java.util.LinkedList;


public class BikeRental {
    private boolean isRegisteredUser;
    private String emailAddress;
    private String location;
    private LocalDateTime tripStartTime;
    private String bikeID;
    private boolean locationValid;
    private UserRegistration userReg;
    private ActiveRental activeRental;
    private LinkedList<ActiveRental> activeRentalsList;

    private BikeService bikeService;

    public BikeRental() {
        this.userReg = new UserRegistration();
        this.activeRentalsList = new LinkedList<>();
        this.bikeService = new BikeService(activeRentalsList);
    }
    public String validateLocation(String location) {
    String bikeId = bikeService.validateLocation(location);
    this.locationValid = bikeService.isLocationValid();
       return bikeId;
   }
public void reserveBike(String bikeID, String emailAddress) {
        bikeService.reserveBike(bikeID, emailAddress);
    }

    public void removeTrip(String bikeID) {
        bikeService.removeTrip(bikeID);
    }

    public void viewActiveRentals() {
        bikeService.viewActiveRentals();
    }


    public BikeRental(String bikeID, String emailAddress, LocalDateTime tripStartTime) {
        this.bikeID = bikeID;
        this.emailAddress = emailAddress;
        this.tripStartTime = tripStartTime;
    }

    public String getBikeID() {
        return bikeID;
    }
     public String getemailAddress() {
        return emailAddress;
    }

    public LocalDateTime getTripStartTime() {
        return tripStartTime;
    }

    public void simulateApplicationInput() {
        System.out.println("Simulating e-bike reservation...");
        reserveBike(this.bikeID, this.emailAddress);

        System.out.println("Displaying the active rentals...");
        viewActiveRentals();

        System.out.println("Simulating the end of the trip...");
        removeTrip(this.bikeID);

        System.out.println("Displaying the active rentals after trip end...");
        viewActiveRentals();

    }

    private String analyseRequest(boolean isRegisteredUser, String emailAddress, String location) {
        if (isRegisteredUser) {
            System.out.println("Welcome back, " + emailAddress + "!");
        } else {
            System.out.println("You're not our registered user. Please consider registering.");
            userReg.registration();
        }
        String bikeID = validateLocation(location);
        this.locationValid = (bikeID != null);
        return bikeID;
    }


   public static void main(String[] args) {
        BikeRental bikeRental = new BikeRental();
        bikeRental.simulateApplicationInput();
    }
}