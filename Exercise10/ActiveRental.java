import java.time.LocalDateTime;

public class ActiveRental {
    private Bike bike;
    private String bikeID;
    private String userEmail;
    private  LocalDateTime tripStartTime;
    private String location;
    private String rentalID;
   
    public ActiveRental(String bikeID, String userEmail, LocalDateTime  tripStartTime, String rentalID, Bike bike){
        this.bikeID = bikeID;
        this.userEmail = userEmail;
        this.tripStartTime = tripStartTime;
         this.rentalID = rentalID;
         this.bike = bike;
    }

public ActiveRental(){
}
public Bike getBike(){
    return bike;
}

public String getbikeID(){
    return bikeID;

}
 public String getLocation() {
        return location;
    }
    public String getRentalID() {
        return rentalID;
    }

public String getuserEmail(){
    return userEmail;
}
public LocalDateTime gettripStartTime(){
    return tripStartTime;
}

 @Override
    public String toString() {
        return "ActiveRental{" +
                "bikeID='" + bikeID + '\'' +
                ", userEmail='" + userEmail + '\'' +
                ", tripStartTime=" + tripStartTime +
                '}';
    }
}