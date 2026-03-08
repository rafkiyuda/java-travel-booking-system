/**
 * Abstract base class for all reservation types.
 * Sealed to only permit FlightReservation and HotelReservation as subclasses.
 * Implements Bookable to enable polymorphic handling.
 */
public sealed abstract class Reservation implements Bookable
        permits FlightReservation, HotelReservation {

    protected int    confirmationNumber;
    protected String guestName;
    protected String contactInfo;

    public Reservation(int confirmationNumber, String guestName, String contactInfo) {
        this.confirmationNumber = confirmationNumber;
        this.guestName          = guestName;
        this.contactInfo        = contactInfo;
    }

    @Override
    public int getConfirmationNumber() { return confirmationNumber; }

    public String getGuestName()   { return guestName; }
    public String getContactInfo() { return contactInfo; }

    // Subclasses define how to display their specific details
    @Override
    public abstract void display();

    @Override
    public void cancel() {
        System.out.println("  Reservation #" + confirmationNumber + " cancelled successfully.");
    }
}
