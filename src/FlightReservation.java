/**
 * Concrete reservation for a flight booking.
 * Declared final — cannot be subclassed further (Final Class concept).
 * Extends the sealed abstract class Reservation.
 */
public final class FlightReservation extends Reservation {

    private Flight flight;
    private int passengers;

    public FlightReservation(Flight flight, String guestName, String contactInfo,
            int passengers, int confirmationNumber) {
        super(confirmationNumber, guestName, contactInfo);
        this.flight = flight;
        this.passengers = passengers;
    }

    // Getters — Encapsulation: private fields exposed via public getters
    public Flight getFlight() {
        return flight;
    }

    public int getPassengers() {
        return passengers;
    }

    /**
     * Prints booking confirmation after flight is booked.
     * Polymorphism: overrides book() from Bookable via Reservation.
     */
    @Override
    public void book() {
        System.out.println("  Flight booked successfully!");
        System.out.println("  Flight     : " + flight.getFlightNumber()
                + " | " + flight.getOrigin() + " -> " + flight.getDestination());
        System.out.println("  Date       : " + flight.getDate());
        System.out.println("  Passengers : " + passengers);
        System.out.printf("  Total Price: Rp%.0f%n", flight.getPrice() * passengers);
        System.out.println("  Confirmation Number: #" + confirmationNumber);
    }

    /**
     * Displays booking details.
     * Called polymorphically via Bookable interface in viewAllBookings().
     */
    @Override
    public void display() {
        System.out.println("  [FLIGHT BOOKING] Confirmation #" + confirmationNumber);
        System.out.println("  Guest      : " + guestName);
        System.out.println("  Contact    : " + contactInfo);
        System.out.println("  Flight     : " + flight.getFlightNumber()
                + " | " + flight.getOrigin() + " -> " + flight.getDestination());
        System.out.println("  Date       : " + flight.getDate());
        System.out.println("  Passengers : " + passengers);
        System.out.printf("  Total Price: Rp%.0f%n", flight.getPrice() * passengers);
    }
}
