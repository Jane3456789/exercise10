import java.util.List;
import java.util.Scanner;
import java.util.Queue;
import java.util.ArrayList;
import java.util.Iterator;
public class AdminPanel {
    private List<RegisteredUsers> registeredUsersList = new ArrayList<>();
    private Scanner scanner = new Scanner(System.in);
    private UserService userService;
    private RentalService rentalService;
    private BikeService bikeService;
public AdminPanel(UserService userService, RentalService rentalService, BikeService bikeService) {
    this.userService = userService;
    this.rentalService = rentalService;
    this.bikeService = bikeService; 
}

    public void userManagementOptions() {
        while (true) {
            int choice;
            try{
            System.out.println("\nWelcome to E-Ryder Administrator Panel.");
            System.out.println("What do you want to do?");
            System.out.println("1. Add New Users");
            System.out.println("2. View Registered Users");
            System.out.println("3. Remove Registered Users");
            System.out.println("4. Update Registered Users");
            System.out.println("5. Demo the Bike Rental System");
            System.out.println("6. EXIT");
            System.out.println("7. View System Logs"); 
            System.out.println("8. Manage Pending Bike Requests"); 
            System.out.print("Enter your choice: ");

                choice = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Invalid choice. Please try again");
                continue;
            }

     switch (choice) {
                case 1:
                    userService.addNewUsers();
                    break;
                case 2:
                    userService.viewRegisteredUsers();
                    break;
                case 3:
                    System.out.print("Enter email address of user to remove: ");
                    String removeEmail = scanner.nextLine();
                    userService.removeRegisteredUsers(removeEmail);
                    break;
                case 4:
                    System.out.print("Enter email address of user to update: ");
                    String updateEmail = scanner.nextLine();
                    userService.updateRegisteredUsers(updateEmail);
                    break;
                case 5:
                    rentalService.simulateApplicationInput();
                    break;
                case 6:
                    System.out.println("Exiting program...");
                    scanner.close();
                    return;
                default:
                    System.out.println("Invalid choice. Please try again");
            }
        }
    }
public void showAdminMenu() {
        Scanner scanner = new Scanner(System.in);
        
        while (true) {
            System.out.println("\n=== Admin Panel ===");
            System.out.println("1. View System Logs");
            System.out.println("2. Manage Pending Bike Requests");
            System.out.println("0. Exit");
            System.out.print("Enter your choice: ");

            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1:
                    bikeService.viewSystemLogs();
                    break;
                case 2:
                    managePendingRequests(scanner);
                    break;
                case 0:
                    System.out.println("Exiting admin panel...");
                    scanner.close();
                    return;
                default:
                    System.out.println("Invalid choice. Try again.");
            }
        }
    }

    private void managePendingRequests(Scanner scanner) {
        while (true) {
            System.out.println("\n Manage Pending Bike Requests ");
            System.out.println("1. View Queue");
            System.out.println("2. Update Queue (Remove first)");
            System.out.println("3. Exit");
            System.out.print("Enter choice: ");

            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1:
                    System.out.println("\n--- Pending Bike Requests ---");
                    Queue<BikeRequest> queue = bikeService.getBikeRequestQueue();
                    if (queue.isEmpty()) {
                        System.out.println("No pending requests.");
                    } else {
                        Iterator<BikeRequest> it = queue.iterator();
                        while (it.hasNext()) {
                            System.out.println(it.next());
                        }
                    }
                    break;
                case 2:
                    Queue<BikeRequest> q = bikeService.getBikeRequestQueue();
                    if (q.isEmpty()) {
                        System.out.println("Queue is empty.");
                    } else {
                        BikeRequest removed = q.poll();
                        System.out.println("Removed: " + removed);
                    }
                    break;
                case 3:
                    return;
                default:
                    System.out.println("Invalid choice.");
            }
        }
    }
}