/**
 * Concrete reservation for a flight booking.
 * Declared final — cannot be subclassed further.
 */
public final class FlightReservation extends Reservation {

    private Flight flight;
    private int    passengers;

    public FlightReservation(Flight flight, String guestName, String contactInfo,
                             int passengers, int confirmationNumber) {
        super(confirmationNumber, guestName, contactInfo);
        this.flight     = flight;
        this.passengers = passengers;
    }

    public Flight getFlight() { return flight; }

    @Override
    public void book() {
        System.out.println("  Flight booked successfully!");
        System.out.println("  Flight     : " + flight.getFlightNumber()
                + " | " + flight.getOrigin() + " -> " + flight.getDestination());
        System.out.println("  Date       : " + flight.getDate());
        System.out.println("  Passengers : " + passengers);
        System.out.printf( "  Total Price: Rp%.0f%n", flight.getPrice() * passengers);
        System.out.println("  Confirmation Number: #" + confirmationNumber);
    }

    @Override
    public void display() {
        System.out.println("  [FLIGHT BOOKING] Confirmation #" + confirmationNumber);
        System.out.println("  Guest      : " + guestName);
        System.out.println("  Contact    : " + contactInfo);
        System.out.println("  Flight     : " + flight.getFlightNumber()
                + " | " + flight.getOrigin() + " -> " + flight.getDestination());
        System.out.println("  Date       : " + flight.getDate());
        System.out.println("  Passengers : " + passengers);
        System.out.printf( "  Total Price: Rp%.0f%n", flight.getPrice() * passengers);
    }
}
