/**
 * Interface that defines the contract for any bookable service.
 * Both FlightReservation and HotelReservation implement this,
 * allowing polymorphic handling in TravelApp.
 */
public interface Bookable {
    void book();
    void cancel();
    void display();
    int getConfirmationNumber();
}
