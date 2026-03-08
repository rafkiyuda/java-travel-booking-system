import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

/**
 * Concrete reservation for a hotel booking.
 * Declared final — cannot be subclassed further (Final Class concept).
 * Extends the sealed abstract class Reservation.
 */
public final class HotelReservation extends Reservation {

    private Hotel hotel;
    private String checkIn;
    private String checkOut;
    private int guests;

    public HotelReservation(Hotel hotel, String guestName, String contactInfo,
            String checkIn, String checkOut, int guests,
            int confirmationNumber) {
        super(confirmationNumber, guestName, contactInfo);
        this.hotel = hotel;
        this.checkIn = checkIn;
        this.checkOut = checkOut;
        this.guests = guests;
    }

    // Getters — Encapsulation: private fields exposed via public getters
    public Hotel getHotel() {
        return hotel;
    }

    public String getCheckIn() {
        return checkIn;
    }

    public String getCheckOut() {
        return checkOut;
    }

    public int getGuests() {
        return guests;
    }

    /**
     * Calculates the number of nights between check-in and check-out.
     * Uses java.time.LocalDate and ChronoUnit for date arithmetic.
     * Returns 1 as minimum if dates are invalid or same-day.
     */
    public long calculateNights() {
        try {
            LocalDate in = LocalDate.parse(checkIn);
            LocalDate out = LocalDate.parse(checkOut);
            long nights = ChronoUnit.DAYS.between(in, out);
            return nights > 0 ? nights : 1; // minimum 1 night
        } catch (Exception e) {
            return 1; // fallback if date parse fails
        }
    }

    /**
     * Prints booking confirmation after hotel is booked.
     * Polymorphism: overrides book() from Bookable via Reservation.
     * Shows total price = nights × price/night.
     */
    @Override
    public void book() {
        long nights = calculateNights();
        double totalPrice = nights * hotel.getPricePerNight();

        System.out.println("  Hotel booked successfully!");
        System.out.println("  Hotel      : " + hotel.getName() + " | " + hotel.getLocation());
        System.out.println("  Check-in   : " + checkIn);
        System.out.println("  Check-out  : " + checkOut);
        System.out.println("  Nights     : " + nights);
        System.out.println("  Guests     : " + guests);
        System.out.printf("  Price/night: Rp%.0f%n", hotel.getPricePerNight());
        System.out.printf("  Total Price: Rp%.0f%n", totalPrice);
        System.out.println("  Confirmation Number: #" + confirmationNumber);
    }

    /**
     * Displays booking details.
     * Called polymorphically via Bookable interface in viewAllBookings().
     */
    @Override
    public void display() {
        long nights = calculateNights();
        double totalPrice = nights * hotel.getPricePerNight();

        System.out.println("  [HOTEL BOOKING] Confirmation #" + confirmationNumber);
        System.out.println("  Guest      : " + guestName);
        System.out.println("  Contact    : " + contactInfo);
        System.out.println("  Hotel      : " + hotel.getName() + " | " + hotel.getLocation());
        System.out.println("  Check-in   : " + checkIn);
        System.out.println("  Check-out  : " + checkOut);
        System.out.println("  Nights     : " + nights);
        System.out.println("  Guests     : " + guests);
        System.out.printf("  Price/night: Rp%.0f%n", hotel.getPricePerNight());
        System.out.printf("  Total Price: Rp%.0f%n", totalPrice);
    }
}
