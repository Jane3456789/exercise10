import java.time.LocalDate;
import java.time.Period;
import java.util.Scanner;

public class UserRegistration{
    private static final double VIP_DISCOUNT_UNDER_18_BIRTHDAY = 25.0;
    private static final double VIP_DISCOUNT_UNDER_18 = 20.0;
    private static final double VIP_BASE_FEE = 100.0;

    private String fullName;
    private String emailAddress;
    private String dateOfBirth;
    private Long cardNumber;
    private String cardProvider;
    private String cardExpiryDate;
    private double  feeToCharge;
    private int cvv;
    private String userType;
    private  boolean emailValid;
    private boolean minorAndBirthday ;
    private boolean minor;
    private boolean ageValid ;
    private boolean cardNumberValid;
    private boolean  cardStillValid;
    private boolean validCVV;

public void registration(){
  Scanner sc = new Scanner(System.in);
  System.out.println("Welcome to the ERyder RegistrationValid.");
  System.out.println("Here are your two options:");
  System.out.println("1. Register as a Regular User");
  System.out.println("2. Register as a VIP User");
  System.out.println("Please enter your choice (1 or 2):");
  int choice = sc.nextInt();

  if (choice==1){
    userType = "Regular User";
  }else if(choice == 2){
    userType = "VIP User";
 }else{
  System.out.println("Invaild choice. Please restart the registration process.");
  return;
 }

 System.out.println("Let's proceed with the registration... \n");
 System.out.println("Please enter your Full name: ");
 fullName = sc.nextLine();

 System.out.println("Please enter your Email Address: ");
 emailAddress = sc.nextLine();
 System.out.println("Checking your email address's vaildity...");
 boolean emailValid = analyseEmail(emailAddress);


 System.out.println("Please enter your date of birth as YYYY-MM-DD: ");
 dateOfBirth = sc.nextLine();
 System.out.println("Checking your age validity...");
 LocalDate dob = LocalDate.parse(dateOfBirth);
 ageValid = analyseAge(dob);

System.out.println("Please enter your card number: ");
cardNumber = sc.nextLong();
sc.nextLine();
System.out.println("Checking your card number's validity...");
cardNumberValid = analyseCardNumber(cardNumber);

System.out.println("Please enter the card expiry date (MM/YY): ");
cardExpiryDate = sc.nextLine();
System.out.println("Checking if your card is still vaild...");
cardStillValid = analyseCardExpiryDate(cardExpiryDate);

System.out.println("Please enter your CVV: ");
cvv = sc.nextInt();
sc.nextLine();
System.out.println("Checking your CVV's validity...");
validCVV = analyseCVV(cvv);

finalCheckpoint();


sc.close();
}


   private boolean analyseEmail(String email){
     if(email.contains("@") && email.contains(".")){
      System.out.println("Email address is valid.");
    
     }
     else{
      System.out.println("Invalid email address. Please try again.");
      System.out.println(" Going back to the start of the registration.");
      registration();
     }
     return true;
    }


     private boolean analyseAge(LocalDate dob) {
        LocalDate today = LocalDate.now();
        Period agePeriod = Period.between(dob, today);
        int age = agePeriod.getYears();

    
        boolean isBirthday = (dob.getMonth() == today.getMonth()) && (dob.getDayOfMonth() == today.getDayOfMonth());
        if ("VIP User".equals(userType)) {
            if (isBirthday && age > 12 && age <= 18) {
                System.out.println("Happy Birthday!");
                System.out.println("You get 25% discount on the VIP subscription fee for being born today and being under 18!");
                minorAndBirthday = true;
            }
            else if (!isBirthday && age > 12 && age <= 18) {
                System.out.println("You get 20% discount on the VIP subscription fee for being under 18!");
                System.out.println("VIP Discount: " + VIP_DISCOUNT_UNDER_18);
                minor = true;
            }
           System.out.println("Email valid: " + emailValid);

 }

       
        if (age <= 12 || age >= 120) {
            System.out.println("Looks like you are either too young or already dead. Sorry, you can't be our user. Have a nice day");
            System.exit(0); 
    }
      return age > 12 && age < 120;
}

private boolean analyseCardNumber(long cardNumber) {
        String cardNumStr = Long.toString(cardNumber);
        int firstTwoDigits = Integer.parseInt(cardNumStr.substring(0, 2));
        int firstFourDigits = Integer.parseInt(cardNumStr.substring(0, 4));

        if ((cardNumStr.length() == 13 || cardNumStr.length() == 15) && cardNumStr.startsWith("4")) {
            cardProvider = "VISA";
            return true;
        } else if (cardNumStr.length() == 16 && ((firstTwoDigits >= 51 && firstTwoDigits <= 55) || (firstFourDigits >= 2221 && firstFourDigits <= 2720))) {
            cardProvider = "MasterCard";
            return true;
        } else if (cardNumStr.length() == 15 && (cardNumStr.startsWith("34") || cardNumStr.startsWith("37"))) {
            cardProvider = "American Express";
            return true;
        } else {
            System.out.println("Sorry, but we accept only VISA, MasterCard, or American Express cards. Please try again with a valid card.");
            System.out.println("Going back to the start of the registration.");
            registration();
            return false;
        }
    }

    private boolean analyseCardExpiryDate(String cardExpiryDate) {
        int month = Integer.parseInt(cardExpiryDate.substring(0, 2));
        int year = Integer.parseInt(cardExpiryDate.substring(3, 5)) + 2000;

        LocalDate currentDate = LocalDate.now();
        int currentYear = currentDate.getYear();
        int currentMonth = currentDate.getMonthValue();

        if (year > currentYear || (year == currentYear && month >= currentMonth)) {
            System.out.println("The card is still valid");
            return true;
        } else {
            System.out.println("Sorry, your card has expired. Please use a different card.");
            System.out.println("Going back to the start of the registration process...");
            registration();
            return false;
        }
    }

    private boolean analyseCVV(int cvv) {
        String cvvStr = Integer.toString(cvv);
        if ((cardProvider.equals("American Express") && cvvStr.length() == 4) ||
            ((cardProvider.equals("VISA") || cardProvider.equals("MasterCard")) && cvvStr.length() == 3)) {
            System.out.println("Card CVV is valid.");
            return true;
        } else {
            System.out.println("Invalid CVV for the given card.");
            System.out.println("Going back to the start of the registration process.");
            registration();
            return false;
        }
    }

  
    private void finalCheckpoint() {
        if (emailValid && ageValid && cardNumberValid && cardStillValid && validCVV) {
            chargeFees();
        } else {
            System.out.println("Sorry, your registration was unsuccessful due to the following reason(s)");
            if (!emailValid) System.out.println("Invalid email address");
            if (!ageValid) System.out.println("Invalid age");
            if (!cardNumberValid) System.out.println("Invalid card number");
            if (!cardStillValid) System.out.println("Card has expired");
            if (!validCVV) System.out.println("Invalid CVV");
            System.out.println("Going back to the start of the registration process.");
            registration();
        }
    }

    private void chargeFees() {
        if (minorAndBirthday) {
            feeToCharge = VIP_BASE_FEE * 0.75;
        } else if (minor) {
            feeToCharge = VIP_BASE_FEE * 0.8;
        } else {
            feeToCharge = VIP_BASE_FEE;
        }

        String cardNumStr = Long.toString(cardNumber);
        String lastFourDigits = cardNumStr.substring(cardNumStr.length() - 4);
        System.out.println("Thank you for your payment.");
        System.out.println("A fee of " + feeToCharge + " has been charged to your card ending with " + lastFourDigits);
    }

    @Override
    public String toString() {
        String cardNumStr = Long.toString(cardNumber);
        String censoredPart = cardNumStr.substring(0, cardNumStr.length() - 4).replaceAll(".", "*");
        String lastFourDigits = cardNumStr.substring(cardNumStr.length() - 4);
        String censoredNumber = censoredPart + lastFourDigits;

        return "Registration successful! Here are your details:\n" +
               "User Type: " + userType + "\n" +
               "Full Name: " + fullName + "\n" +
               "Email Address: " + emailAddress + "\n" +
               "Date of Birth: " + dateOfBirth + "\n" +
               "Card Number: " + censoredNumber + "\n" +
               "Card Provider: " + cardProvider + "\n" +
               "Card Expiry Date: " + cardExpiryDate;
    }


    }



    

