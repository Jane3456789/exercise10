import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Scanner;
public class Main {
   public static void main(String[] args) {
     List<RegisteredUsers> userList = new ArrayList<>();
        BikeDatabase bikeDatabase = new BikeDatabase();
        LinkedList<ActiveRental> activeRentalsList = new LinkedList<>();

    ERyder bike1 = new ERyder("B729",60, true,5.2 , "user_jane","10000000000");
    bike1.printRideDetails(10);
    ERyder bike2 = new ERyder("B824",85,true,100.0f , 20 , 11.0 , "user_jerry" , "3000000000");
    bike2.ride();
    bike2.printRideDetails(20);
        UserRegistration reg = new UserRegistration();
        reg.registration(); 
        System.out.println(reg); 
        BikeService bikeService = new BikeService(activeRentalsList);
        RentalService rentalService = new RentalService(bikeService, activeRentalsList);
        UserService userService = new UserService(userList);
       AdminPanel adminPanel = new AdminPanel(userService, rentalService, bikeService);
        adminPanel.userManagementOptions();
        rentalService.simulateApplicationInput();

     
     System.out.println(" ERyder Bike Rental System ");
     Scanner scanner = new Scanner(System.in);
     while (true) {
            System.out.println("\n1. Admin Panel");
            System.out.println("2. Exit");
            System.out.print("Enter your choice: ");
            int choice = scanner.nextInt();
            scanner.nextLine();

            if (choice == 1) {
                adminPanel.showAdminMenu();
            } else if (choice == 2) {
                System.out.println("System exiting...");
                break;
            } else {
                System.out.println("Invalid choice!");
            }
        }
       scanner.close();
    }
    }







