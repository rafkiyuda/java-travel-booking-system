import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.stream.Collectors;

/**
 * Main controller class for Safarika Travel Booking System.
 * Manages all flights, hotels, and reservations.
 * Demonstrates: ArrayList, Stream API, lambda, pattern matching, exception handling.
 */
public class TravelApp {

    private ArrayList<Flight>      flights;
    private ArrayList<Hotel>       hotels;
    private ArrayList<Reservation> reservations;
    private Scanner                scanner;

    public TravelApp() {
        flights      = new ArrayList<>();
        hotels       = new ArrayList<>();
        reservations = new ArrayList<>();
        scanner      = new Scanner(System.in);
        loadSampleData();
    }

    // ================================================================
    //  SAMPLE DATA
    // ================================================================

    private void loadSampleData() {
        flights.add(new Flight("GA-101", "Jakarta",   "Bali",      "2025-06-01", 50,  850000));
        flights.add(new Flight("GA-202", "Jakarta",   "Surabaya",  "2025-06-01", 30,  450000));
        flights.add(new Flight("QG-303", "Bali",      "Jakarta",   "2025-06-02", 40,  820000));
        flights.add(new Flight("JT-404", "Surabaya",  "Bali",      "2025-06-03", 25,  600000));
        flights.add(new Flight("GA-505", "Jakarta",   "Lombok",    "2025-06-01", 20,  950000));
        flights.add(new Flight("ID-606", "Bali",      "Surabaya",  "2025-06-02", 35,  480000));
        flights.add(new Flight("SJ-707", "Lombok",    "Jakarta",   "2025-06-04", 18,  910000));

        hotels.add(new Hotel("H001", "The Ritz Bali",         "Bali",      10, 1500000));
        hotels.add(new Hotel("H002", "Garden Inn",            "Surabaya",  15,  750000));
        hotels.add(new Hotel("H003", "Aloft Jakarta",         "Jakarta",   20, 1200000));
        hotels.add(new Hotel("H004", "Lombok Beach Resort",   "Lombok",     8, 2000000));
        hotels.add(new Hotel("H005", "Seminyak Villa",        "Bali",       5, 3000000));
        hotels.add(new Hotel("H006", "Grand Mercure Jakarta", "Jakarta",   12, 1800000));
    }

    // ================================================================
    //  MAIN LOOP
    // ================================================================

    public void run() {
        printBanner();
        boolean running = true;
        while (running) {
            printMenu();
            int choice = readInt("  Your choice: ");
            switch (choice) {
                case 1:
                    viewAllFlights();
                    break;
                case 2:
                    viewAllHotels();
                    break;
                case 3:
                    handleFlightSearch();
                    break;
                case 4:
                    handleHotelSearch();
                    break;
                case 5:
                    handleCancelReservation();
                    break;
                case 6:
                    viewAllBookings();
                    break;
                case 0:
                    System.out.println();
                    System.out.println("  Terima kasih telah menggunakan Safarika!");
                    System.out.println("  Safe travels & see you next trip!");
                    System.out.println();
                    running = false;
                    break;
                default:
                    System.out.println("\n  [!] Invalid choice. Please select 0-6.\n");
            }
        }
    }

    // ================================================================
    //  UI HELPERS
    // ================================================================

    private void printBanner() {
        System.out.println();
        System.out.println("  ============================================================");
        System.out.println("                                                              ");
        System.out.println("         *    S A F A R I K A    *                           ");
        System.out.println("              Your Trusted Travel Companion                   ");
        System.out.println("              Flight & Hotel Booking System v1.0              ");
        System.out.println("                                                              ");
        System.out.println("  ============================================================");
        System.out.println();
    }

    private void printMenu() {
        System.out.println("  +------------------------------------+");
        System.out.println("  |           MAIN MENU               |");
        System.out.println("  |------------------------------------|");
        System.out.println("  |  1. View All Flights              |");
        System.out.println("  |  2. View All Hotels               |");
        System.out.println("  |  3. Search & Book Flight          |");
        System.out.println("  |  4. Search & Book Hotel           |");
        System.out.println("  |  5. Cancel Reservation            |");
        System.out.println("  |  6. View All My Bookings          |");
        System.out.println("  |  0. Exit                          |");
        System.out.println("  +------------------------------------+");
    }

    private void printLine() {
        System.out.println("  ----------------------------------------------------");
    }

    // ================================================================
    //  VIEW ALL FLIGHTS & HOTELS
    // ================================================================

    public void viewAllFlights() {
        System.out.println("\n  --- ALL AVAILABLE FLIGHTS ---");
        if (flights.isEmpty()) {
            System.out.println("  No flights available.\n");
            return;
        }
        printLine();
        for (int i = 0; i < flights.size(); i++) {
            System.out.println("  " + (i + 1) + ". " + flights.get(i));
        }
        printLine();
        System.out.println();
    }

    public void viewAllHotels() {
        System.out.println("\n  --- ALL AVAILABLE HOTELS ---");
        if (hotels.isEmpty()) {
            System.out.println("  No hotels available.\n");
            return;
        }
        printLine();
        for (int i = 0; i < hotels.size(); i++) {
            System.out.println("  " + (i + 1) + ". " + hotels.get(i));
        }
        printLine();
        System.out.println();
    }

    // ================================================================
    //  FLIGHT: SEARCH & BOOK
    // ================================================================

    private void handleFlightSearch() {
        System.out.println("\n  --- SEARCH FLIGHT ---");

        System.out.print("  Origin city              : ");
        String origin = scanner.nextLine().trim();

        System.out.print("  Destination city         : ");
        String destination = scanner.nextLine().trim();

        System.out.print("  Travel date (YYYY-MM-DD) : ");
        String date = scanner.nextLine().trim();

        int passengers = readInt("  Number of passengers     : ");

        // Uses Stream API + lambda to filter flights
        List<Flight> results = searchFlights(origin, destination, date, passengers);

        if (results.isEmpty()) {
            System.out.println("\n  [!] Tidak ada penerbangan tersedia untuk rute dan tanggal tersebut.\n");
            return;
        }

        System.out.println("\n  Found " + results.size() + " available flight(s):");
        printLine();
        for (int i = 0; i < results.size(); i++) {
            System.out.println("  " + (i + 1) + ". " + results.get(i));
        }
        printLine();

        int sel = readInt("  Select flight (1-" + results.size() + ") or 0 to go back: ");
        if (sel == 0) return;
        if (sel < 1 || sel > results.size()) {
            System.out.println("\n  [!] Invalid selection.\n");
            return;
        }

        bookFlight(results.get(sel - 1), passengers);
    }

    /**
     * Searches flights using Stream + lambda expressions.
     */
    public List<Flight> searchFlights(String origin, String destination, String date, int passengers) {
        return flights.stream()
                .filter(f -> f.getOrigin().equalsIgnoreCase(origin))
                .filter(f -> f.getDestination().equalsIgnoreCase(destination))
                .filter(f -> f.getDate().equals(date))
                .filter(f -> f.getAvailableSeats() >= passengers)
                .collect(Collectors.toList());
    }

    private void bookFlight(Flight flight, int passengers) {
        System.out.println("\n  --- PASSENGER DETAILS ---");

        System.out.print("  Passenger name        : ");
        String name = scanner.nextLine().trim();

        System.out.print("  Contact (phone/email) : ");
        String contact = scanner.nextLine().trim();

        int confirmNum = ConfirmationGenerator.generate();
        FlightReservation res = new FlightReservation(flight, name, contact, passengers, confirmNum);

        flight.setAvailableSeats(flight.getAvailableSeats() - passengers);
        reservations.add(res);

        System.out.println();
        printLine();
        res.book();
        printLine();
        System.out.println();
    }

    // ================================================================
    //  HOTEL: SEARCH & BOOK
    // ================================================================

    private void handleHotelSearch() {
        System.out.println("\n  --- SEARCH HOTEL ---");

        System.out.print("  Location (city)               : ");
        String location = scanner.nextLine().trim();

        System.out.print("  Check-in  date (YYYY-MM-DD)   : ");
        String checkIn = scanner.nextLine().trim();

        System.out.print("  Check-out date (YYYY-MM-DD)   : ");
        String checkOut = scanner.nextLine().trim();

        int guests = readInt("  Number of guests              : ");

        // Uses Stream API + lambda to filter hotels
        List<Hotel> results = searchHotels(location);

        if (results.isEmpty()) {
            System.out.println("\n  [!] Tidak ada hotel tersedia di lokasi tersebut.\n");
            return;
        }

        System.out.println("\n  Found " + results.size() + " available hotel(s):");
        printLine();
        for (int i = 0; i < results.size(); i++) {
            System.out.println("  " + (i + 1) + ". " + results.get(i));
        }
        printLine();

        int sel = readInt("  Select hotel (1-" + results.size() + ") or 0 to go back: ");
        if (sel == 0) return;
        if (sel < 1 || sel > results.size()) {
            System.out.println("\n  [!] Invalid selection.\n");
            return;
        }

        bookHotel(results.get(sel - 1), checkIn, checkOut, guests);
    }

    /**
     * Searches hotels using Stream + lambda expressions.
     */
    public List<Hotel> searchHotels(String location) {
        return hotels.stream()
                .filter(h -> h.getLocation().equalsIgnoreCase(location))
                .filter(h -> h.getAvailableRooms() > 0)
                .collect(Collectors.toList());
    }

    private void bookHotel(Hotel hotel, String checkIn, String checkOut, int guests) {
        System.out.println("\n  --- GUEST DETAILS ---");

        System.out.print("  Guest name            : ");
        String name = scanner.nextLine().trim();

        System.out.print("  Contact (phone/email) : ");
        String contact = scanner.nextLine().trim();

        int confirmNum = ConfirmationGenerator.generate();
        HotelReservation res = new HotelReservation(hotel, name, contact, checkIn, checkOut, guests, confirmNum);

        hotel.setAvailableRooms(hotel.getAvailableRooms() - 1);
        reservations.add(res);

        System.out.println();
        printLine();
        res.book();
        printLine();
        System.out.println();
    }

    // ================================================================
    //  CANCEL RESERVATION
    // ================================================================

    private void handleCancelReservation() {
        System.out.println("\n  --- CANCEL RESERVATION ---");
        int confirmNum = readInt("  Enter confirmation number: #");
        try {
            cancelReservation(confirmNum);
        } catch (ReservationNotFoundException e) {
            System.out.println("\n  [!] " + e.getMessage() + "\n");
        }
    }

    /**
     * Cancels a reservation by confirmation number.
     * Uses pattern matching instanceof (Java 17) to restore seats/rooms.
     * Throws ReservationNotFoundException if not found.
     */
    public void cancelReservation(int confirmNum) throws ReservationNotFoundException {
        for (Reservation res : reservations) {
            if (res.getConfirmationNumber() == confirmNum) {

                // Pattern matching with instanceof — no manual cast needed
                if (res instanceof FlightReservation fr) {
                    fr.getFlight().setAvailableSeats(fr.getFlight().getAvailableSeats() + 1);
                } else if (res instanceof HotelReservation hr) {
                    hr.getHotel().setAvailableRooms(hr.getHotel().getAvailableRooms() + 1);
                }

                reservations.remove(res);
                System.out.println();
                res.cancel();
                System.out.println();
                return;
            }
        }
        throw new ReservationNotFoundException(
                "No reservation found with confirmation number: #" + confirmNum);
    }

    // ================================================================
    //  VIEW ALL BOOKINGS
    // ================================================================

    /**
     * Displays all active bookings.
     * Iterates as Bookable — demonstrates interface polymorphism.
     */
    public void viewAllBookings() {
        System.out.println("\n  --- MY BOOKINGS ---");
        if (reservations.isEmpty()) {
            System.out.println("  You have no active bookings.\n");
            return;
        }
        System.out.println("  Total bookings: " + reservations.size());
        for (Bookable b : reservations) {
            printLine();
            b.display();
        }
        printLine();
        System.out.println();
    }

    // ================================================================
    //  INPUT UTILITY
    // ================================================================

    /**
     * Reads integer input. Catches NumberFormatException and re-prompts.
     */
    private int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                return Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("  [!] Invalid input. Please enter a number.");
            }
        }
    }
}
