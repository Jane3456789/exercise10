import java.util.Queue;
import java.util.ArrayDeque;
import java.util.Stack;
import java.util.LinkedList;
import java.util.List;
import java.time.LocalDateTime;

public class BikeService {

    private List<Bike> bikeList;
    private LinkedList<ActiveRental> activeRentalsList;
    private Queue<BikeRequest> bikeRequestQueue;
    private Stack<ERyderLog> systemLogs;

    public BikeService(List<Bike> bikeList) {
        this.bikeList = bikeList;
        this.activeRentalsList = new LinkedList<>();
        this.bikeRequestQueue = new ArrayDeque<>();
        this.systemLogs = new Stack<>();
    }

    public BikeService(LinkedList<ActiveRental> activeRentalsList) {
        this.activeRentalsList = activeRentalsList;
        this.bikeList = new LinkedList<>();
        this.bikeRequestQueue = new ArrayDeque<>();
        this.systemLogs = new Stack<>();
    }

    public String validateLocation(String location) {
        if ("Campus".equals(location)) return "B001";
        if ("Downtown".equals(location)) return "B002";
        return null;
    }

    public boolean isLocationValid() {
        return true;
    }

    public void reserveBike(String bikeID, String emailAddress, String location, String user, Bike bike, ActiveRental activeRental) {
        boolean bikeAvailable = bike.isAvailable();

        if (bikeAvailable) {
            bike.setAvailable(false);
            activeRentalsList.add(activeRental);
            String logId = "BR" + bike.getBikeID();
            String eventDesc = "Bike with ID " + bike.getBikeID() + " was rented from " + activeRental.getLocation();
            addLog(logId, eventDesc);
        } else {
            BikeRequest request = new BikeRequest(user, location, LocalDateTime.now());
            bikeRequestQueue.offer(request);
            System.out.println("No bikes available. Request added to queue.");
        }
    }

    public void reserveBike(String bikeID, String emailAddress) {
        String rentalID = "R" + bikeID;
        String location = "Campus";
        Bike bike = findBikeByID(bikeID);
        ActiveRental activeRental = new ActiveRental();

        reserveBike(bikeID, emailAddress, location, emailAddress, bike, activeRental);
    }

    public void removeTrip(String bikeID, String emailAddress, String rentalID) {
        boolean tripRemoved = false;

        for (ActiveRental rental : activeRentalsList) {
            if (rental.getbikeID().equals(bikeID) &&
                rental.getuserEmail().equals(emailAddress) &&
                rental.getRentalID().equals(rentalID)) {

                rental.getBike().setAvailable(true);
                activeRentalsList.remove(rental);
                tripRemoved = true;
                break;
            }
        }

        if (!tripRemoved) {
            System.out.println("Trip not found.");
            return;
        }

        if (!bikeRequestQueue.isEmpty()) {
            BikeRequest nextRequest = bikeRequestQueue.poll();
            String newRentalID = "R" + bikeID;
            Bike returnedBike = findBikeByID(bikeID);
            ActiveRental newRental = new ActiveRental();

            reserveBike(bikeID, nextRequest.getUserEmail(), nextRequest.getLocation(), nextRequest.getUserEmail(), returnedBike, newRental);
        }
    }

    public void removeTrip(String bikeID) {
        for (ActiveRental rental : activeRentalsList) {
            if (rental.getbikeID().equals(bikeID)) {
                removeTrip(bikeID, rental.getuserEmail(), rental.getRentalID());
                return;
            }
        }
        System.out.println("No rental found for bike ID: " + bikeID);
    }

    public void viewActiveRentals() {
        System.out.println("\n=== Active Bike Rentals ===");
        if (activeRentalsList.isEmpty()) {
            System.out.println("No active rentals.");
            return;
        }
        for (ActiveRental rental : activeRentalsList) {
            System.out.println("Rental ID: " + rental.getRentalID() +
                               " | User: " + rental.getuserEmail() +
                               " | Bike ID: " + rental.getBike().getBikeID());
        }
    }

    public void viewSystemLogs() {
        System.out.println("\n=== System Logs ===");
        for (ERyderLog log : systemLogs) {
            System.out.println(log);
        }
    }

    public void addLog(String logId, String eventDesc) {
        ERyderLog log = new ERyderLog(logId, eventDesc, LocalDateTime.now());
        systemLogs.push(log);
    }

    public Queue<BikeRequest> getBikeRequestQueue() {
        return bikeRequestQueue;
    }

    public Stack<ERyderLog> getSystemLogs() {
        return systemLogs;
    }

    private Bike findBikeByID(String bikeID) {
        for (Bike bike : bikeList) {
            if (bike.getBikeID().equals(bikeID)) {
                return bike;
            }
        }
        return new Bike();
    }
}