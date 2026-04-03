import java.util.List;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Scanner;

public class UserService {
    private List<RegisteredUsers> registeredUsersList;
    private Scanner scanner;
    public void addNewUsers(){
    System.out.print("How many users would you like to add? ");
    int numUsers = Integer.parseInt(scanner.nextLine());
    for (int i = 0; i < numUsers; i++) {
        System.out.println("\n--- Adding User " + (i + 1) + " ---");
        System.out.print("Enter full name: ");
        String fullName = scanner.nextLine();

        System.out.print("Enter email address: ");
        String emailAddress = scanner.nextLine();

        System.out.print("Enter date of birth (YYYY-MM-DD): ");
        String dateOfBirth = scanner.nextLine();

        System.out.print("Enter card number: ");
        String cardNumber = scanner.nextLine();

        System.out.print("Enter card provider: ");
        String cardProvider = scanner.nextLine();

        System.out.print("Enter card expiry date: ");
        String cardExpiryDate = scanner.nextLine();

        System.out.print("Enter CVV: ");
        String cvv = scanner.nextLine();

        System.out.print("Enter user type: ");
        String userType = scanner.nextLine();

        
        String[] lastThreeTrips = new String[3];
         Scanner scanner = new Scanner(System.in);
        for (int j = 0; j < 3; j++) {
            System.out.println("\n--- Trip " + (j + 1) + " ---");
            System.out.print("Enter trip date (YYYY-MM-DD): ");
            String tripDate = scanner.nextLine();

            System.out.print("Enter source: ");
            String source = scanner.nextLine();

            System.out.print("Enter destination: ");
            String destination = scanner.nextLine();

            System.out.print("Enter fare (€): ");
            String fare = scanner.nextLine();

            System.out.print("Enter feedback (can be NULL): ");
            String feedback = scanner.nextLine();

            StringBuilder tripBuilder = new StringBuilder();
            tripBuilder.append("Date: ").append(tripDate)
                    .append(", Source: ").append(source)
                    .append(", Destination: ").append(destination)
                    .append(", Fare (€): ").append(fare)
                    .append(", Feedback: ").append(feedback);
            
            lastThreeTrips[j] = tripBuilder.toString();
        }
           RegisteredUsers newUser = new RegisteredUsers(
                fullName, emailAddress, dateOfBirth,
                cardNumber, cardExpiryDate, cardProvider,
                cvv, userType, lastThreeTrips
        );
        registeredUsersList.add(newUser);
        System.out.println("User added successfully!");
    }
}
public UserService(List<RegisteredUsers> registeredUsersList) {
        this.registeredUsersList = registeredUsersList;
         this.scanner = new Scanner(System.in);
    }
public void viewRegisteredUsers() {
    if (registeredUsersList.isEmpty()) {
        System.out.println("No registered users to display");
        return;
    }

    System.out.println("\n--- Registered Users ---");
    for (RegisteredUsers user : registeredUsersList) {
        System.out.println("Full Name: " + user.getFullName());
        System.out.println("Email: " + user.getEmailAddress());
        System.out.println("Date of Birth: " + user.getDateOfBirth());
        System.out.println("Card Number: " + user.getCardNumber());
        System.out.println("Card Provider: " + user.getCardProvider());
        System.out.println("Card Expiry Date: " + user.getCardExpiryDate());
        System.out.println("CVV: " + user.getCvv());
        System.out.println("User Type: " + user.getUserType());
        
      
        System.out.println("Last Three Trips:");
        String[] trips = user.getLastThreeTrips();
        for (int i = 0; i < trips.length; i++) {
            System.out.println("  Trip " + (i + 1) + ": " + trips[i]);
        }
    }
}
public void removeRegisteredUsers(String targetEmail) {
  if (registeredUsersList.isEmpty()) {
        System.out.println("No registered users to remove");
      return;
    }
    System.out.print("Enter email address of user to remove: ");
    targetEmail = scanner.nextLine();
    boolean found = false;
    Iterator<RegisteredUsers> iterator = registeredUsersList.iterator();
    while (iterator.hasNext()) {
        RegisteredUsers user = iterator.next();
        if (user.getEmailAddress().equals(targetEmail)) {
            iterator.remove();
            found = true;
            System.out.println("User removed successfully!");
        }
    }
    if (!found) {
        System.out.println("No user found with this email address");
    }
}
public void updateRegisteredUsers(String targetEmail) {
    if (registeredUsersList.isEmpty()) {
        System.out.println("No registered users to remove");
        return;
    }

    System.out.print("Enter email address of user to update: ");
    targetEmail = scanner.nextLine();
    RegisteredUsers targetUser = null;

  
    for (RegisteredUsers user : registeredUsersList) {
        if (user.getEmailAddress().equals(targetEmail)) {
            targetUser = user;
            break;
        }
    }
  if (targetUser == null) {
        System.out.println("No user found with this email address");
        return;
    }
    Scanner scanner = new Scanner(System.in);
     System.out.println("\n--- Updating User --- (Press ENTER to keep current value, enter '0' for numeric fields to keep current value)");

   
    System.out.print("Type new full name: (Press ENTER for no change) ");
    String fullName = scanner.nextLine();
    if (!fullName.isEmpty()) targetUser.setFullName(fullName);

    System.out.print("Type new email address: (Press ENTER for no change) ");
    String emailAddress = scanner.nextLine();
    if (!emailAddress.isEmpty()) targetUser.setEmailAddress(emailAddress);

    System.out.print("Type new date of birth: (Press ENTER for no change) ");
    String dateOfBirth = scanner.nextLine();
    if (!dateOfBirth.isEmpty()) targetUser.setDateOfBirth(dateOfBirth);

    System.out.print("Type new card number: (Enter '0' for no change) ");
    String cardNumber = scanner.nextLine();
    if (!cardNumber.equals("0")) targetUser.setCardNumber(cardNumber);

    System.out.print("Type new card provider: (Press ENTER for no change) ");
    String cardProvider = scanner.nextLine();
    if (!cardProvider.isEmpty()) targetUser.setCardProvider(cardProvider);

    System.out.print("Type new card expiry date: (Press ENTER for no change) ");
    String cardExpiryDate = scanner.nextLine();
    if (!cardExpiryDate.isEmpty()) targetUser.setCardExpiryDate(cardExpiryDate);

    System.out.print("Type new CVV: (Enter '0' for no change) ");
    String cvv = scanner.nextLine();
    if (!cvv.equals("0")) targetUser.setCvv(cvv);

    System.out.print("Type new user type: (Press ENTER for no change) ");
    String userType = scanner.nextLine();
    if (!userType.isEmpty()) targetUser.setUserType(userType);

    System.out.println("User updated successfully!");
    

} 
public List<RegisteredUsers> getRegisteredUsersList() {
        return new ArrayList<>(registeredUsersList);
    }
}
