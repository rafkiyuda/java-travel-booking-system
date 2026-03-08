/**
 * Concrete reservation for a hotel booking.
 * Declared final — cannot be subclassed further.
 */
public final class HotelReservation extends Reservation {

    private Hotel  hotel;
    private String checkIn;
    private String checkOut;
    private int    guests;

    public HotelReservation(Hotel hotel, String guestName, String contactInfo,
                            String checkIn, String checkOut, int guests,
                            int confirmationNumber) {
        super(confirmationNumber, guestName, contactInfo);
        this.hotel    = hotel;
        this.checkIn  = checkIn;
        this.checkOut = checkOut;
        this.guests   = guests;
    }

    public Hotel getHotel() { return hotel; }

    @Override
    public void book() {
        System.out.println("  Hotel booked successfully!");
        System.out.println("  Hotel      : " + hotel.getName() + " | " + hotel.getLocation());
        System.out.println("  Check-in   : " + checkIn);
        System.out.println("  Check-out  : " + checkOut);
        System.out.println("  Guests     : " + guests);
        System.out.printf( "  Price/night: Rp%.0f%n", hotel.getPricePerNight());
        System.out.println("  Confirmation Number: #" + confirmationNumber);
    }

    @Override
    public void display() {
        System.out.println("  [HOTEL BOOKING] Confirmation #" + confirmationNumber);
        System.out.println("  Guest      : " + guestName);
        System.out.println("  Contact    : " + contactInfo);
        System.out.println("  Hotel      : " + hotel.getName() + " | " + hotel.getLocation());
        System.out.println("  Check-in   : " + checkIn);
        System.out.println("  Check-out  : " + checkOut);
        System.out.println("  Guests     : " + guests);
        System.out.printf( "  Price/night: Rp%.0f%n", hotel.getPricePerNight());
    }
}
