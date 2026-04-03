     import java.time.LocalDateTime;
     import java.util.LinkedList;
     import java.util.Scanner;

public class RentalService {
    private UserRegistration userReg;
    private LinkedList<ActiveRental> activeRentalsList;
    private boolean isRegisteredUser;
    private String emailAddress;
    private String location;
    private String bikeID;
    private boolean locationValid;
    private BikeService bikeService;
    public RentalService(BikeService bikeService, LinkedList<ActiveRental> activeRentalsList) {
        this.bikeService = bikeService;
        this.activeRentalsList = activeRentalsList;
        this.userReg = new UserRegistration();
    }

    public void simulateApplicationInput() {
        System.out.println("This is the simulation of the e-bike rental process.");
        Scanner scanner = new Scanner(System.in);
        System.out.print("Is user registered? (true/false): ");
        this.isRegisteredUser = scanner.nextBoolean();
        scanner.nextLine();
        System.out.print("Enter email address: ");
        this.emailAddress = scanner.nextLine();
        System.out.print("Enter rental location: ");
        this.location = scanner.nextLine();

        System.out.println("Simulating the analysis of the rental request.");

         this.bikeID = bikeService.validateLocation(location);
         this.locationValid = bikeService.isLocationValid();
        if (!this.locationValid) {
            System.out.println("Location invalid, exiting simulation.");
            scanner.close();
            return;
        }


        System.out.println("Simulating e-bike reservation...");
        bikeService.reserveBike(this.bikeID, this.emailAddress);

        System.out.println("Displaying the active rentals...");
        bikeService.viewActiveRentals();

        System.out.println("Simulating the end of the trip...");
        bikeService.removeTrip(this.bikeID);

        System.out.println("Displaying the active rentals after trip end...");
        bikeService.viewActiveRentals();

        scanner.close();
    }

    private void analyseRequest(boolean isRegisteredUser, String emailAddress, String location) {
        if (isRegisteredUser) {
            System.out.println("Welcome back, " + emailAddress + "!");
        } else {
            System.out.println("You're not our registered user. Please consider registering.");
            userReg.registration();
        }
    }
    public void startRental(String bikeID, String emailAddress) {
        bikeService.reserveBike(bikeID, emailAddress);
    }
    public void endRental(String bikeID) {
        bikeService.removeTrip(bikeID);
    }
     public void cancelRental(String bikeID) {
        bikeService.removeTrip(bikeID);
        System.out.println("Your rental has been cancelled successfully.");
    }
     public void trackActiveRentals() {
        bikeService.viewActiveRentals();
    }

}
