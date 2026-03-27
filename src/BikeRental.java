import java.time.LocalDateTime;
import java.util.LinkedList;
import java.util.List;
import java.util.Scanner;

public class BikeRental {
private boolean isRegisteredUser;
private String emailAddress;
private String location;
private LocalDateTime tripStartTime;
private String bikeID;
private boolean locationValid;
Scanner scanner = new Scanner(System.in);
 UserRegistration userRegistration = new UserRegistration();

BikeRental(){
    UserRegistration userRegistration = new UserRegistration();
}
private ActiveRental activeRental;
List<ActiveRental> activeRentalsList = new LinkedList<>();
public void simulateApplicationInput(){
    System.out.println(" This is the simulation of the e-bike rental process.");
    isRegisteredUser = scanner.nextBoolean();
    emailAddress = scanner.nextLine();
    location = scanner.nextLine();
    System.out.println(" Simulating the analysis of the rental request.");
    bikeID=analyseRequest(isRegisteredUser, emailAddress, location);
    if(locationValid !=true){
        return;
    }
    System.out.println(" Displaying the active rentals");
    viewActiveRentals();
    System.out.println(" Simulating the end of the trip…");
    removeTrip(bikeID);
    System.out.println("Displaying the active rentals after trip end…");
    viewActiveRentals();
}
private String analyseRequest(boolean isRegistered, String emailAddress, String location) {
if (isRegistered==true) {
    System.out.println("Welcome back, " + emailAddress + "!");

    
}else {
    System.out.println("You are not a registered user. Please consider registering.");
    String bikeID = userRegistration.registration().validate(location);
    return bikeID;


}
}