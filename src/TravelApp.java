import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Scanner;
import java.util.stream.Collectors;

/**
 * Main controller class for Safarika Travel Booking System.
 * Manages all flights, hotels, and reservations.
 *
 * Java features demonstrated:
 * - ArrayList & Stream API with lambda expressions
 * - Switch expression (modern Java)
 * - Pattern matching instanceof (Java 17+)
 * - Custom exception handling (try-catch-throw)
 * - Polymorphism via Bookable interface
 */
public class TravelApp {

    private ArrayList<Flight> flights;
    private ArrayList<Hotel> hotels;
    private ArrayList<Reservation> reservations;
    private Scanner scanner;

    public TravelApp() {
        flights = new ArrayList<>();
        hotels = new ArrayList<>();
        reservations = new ArrayList<>();
        scanner = new Scanner(System.in);
        loadSampleData();
    }

    // ================================================================
    // SAMPLE DATA
    // ================================================================

    private void loadSampleData() {
        // Pre-loaded flights: flightNumber, origin, destination, date, seats, price
        flights.add(new Flight("GA-101", "Jakarta", "Bali", "2025-06-01", 50, 850000));
        flights.add(new Flight("GA-202", "Jakarta", "Surabaya", "2025-06-01", 30, 450000));
        flights.add(new Flight("QG-303", "Bali", "Jakarta", "2025-06-02", 40, 820000));
        flights.add(new Flight("JT-404", "Surabaya", "Bali", "2025-06-03", 25, 600000));
        flights.add(new Flight("GA-505", "Jakarta", "Lombok", "2025-06-01", 20, 950000));
        flights.add(new Flight("ID-606", "Bali", "Surabaya", "2025-06-02", 35, 480000));
        flights.add(new Flight("SJ-707", "Lombok", "Jakarta", "2025-06-04", 18, 910000));

        // Pre-loaded hotels: hotelId, name, location, availableRooms, pricePerNight
        hotels.add(new Hotel("H001", "The Ritz Bali", "Bali", 10, 1500000));
        hotels.add(new Hotel("H002", "Garden Inn", "Surabaya", 15, 750000));
        hotels.add(new Hotel("H003", "Aloft Jakarta", "Jakarta", 20, 1200000));
        hotels.add(new Hotel("H004", "Lombok Beach Resort", "Lombok", 8, 2000000));
        hotels.add(new Hotel("H005", "Seminyak Villa", "Bali", 5, 3000000));
        hotels.add(new Hotel("H006", "Grand Mercure Jakarta", "Jakarta", 12, 1800000));
    }

    // ================================================================
    // MAIN LOOP
    // ================================================================

    public void run() {
        printBanner();
        boolean running = true;

        while (running) {
            printMenu();
            int choice = readInt("  Your choice: ", 0);

            // Switch expression (modern Java) — more concise than traditional switch
            running = switch (choice) {
                case 1 -> {
                    viewAllFlights();
                    yield true;
                }
                case 2 -> {
                    viewAllHotels();
                    yield true;
                }
                case 3 -> {
                    handleFlightSearch();
                    yield true;
                }
                case 4 -> {
                    handleHotelSearch();
                    yield true;
                }
                case 5 -> {
                    handleCancelReservation();
                    yield true;
                }
                case 6 -> {
                    viewAllBookings();
                    yield true;
                }
                case 0 -> {
                    System.out.println();
                    System.out.println("  Terima kasih telah menggunakan Safarika!");
                    System.out.println("  Safe travels & see you next trip!");
                    System.out.println();
                    yield false; // exit the loop
                }
                default -> {
                    System.out.println("\n  [!] Invalid choice. Please select 0-6.\n");
                    yield true;
                }
            };
        }
    }

    // ================================================================
    // UI HELPERS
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
    // VIEW ALL FLIGHTS & HOTELS
    // ================================================================

    public void viewAllFlights() {
        System.out.println("\n  --- ALL AVAILABLE FLIGHTS ---");
        if (flights.isEmpty()) {
            System.out.println("  No flights available.\n");
            return;
        }
        printLine();
        // Simple for-loop iteration over ArrayList<Flight>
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
    // FLIGHT: SEARCH & BOOK
    // ================================================================

    private void handleFlightSearch() {
        System.out.println("\n  --- SEARCH FLIGHT ---");

        // readNonEmptyString validates that input is not blank before continuing
        String origin = readNonEmptyString("  Origin city              : ");
        String destination = readNonEmptyString("  Destination city         : ");
        String date = readNonEmptyString("  Travel date (YYYY-MM-DD) : ");
        int passengers = readInt("  Number of passengers     : ", 1);

        // Stream + lambda: filter flights matching criteria, then sort by price
        // ascending
        List<Flight> results = searchFlights(origin, destination, date, passengers);

        if (results.isEmpty()) {
            System.out.println("\n  [!] Tidak ada penerbangan tersedia untuk rute dan tanggal tersebut.\n");
            return;
        }

        System.out.println("\n  Found " + results.size() + " available flight(s) — sorted by price:");
        printLine();
        for (int i = 0; i < results.size(); i++) {
            System.out.println("  " + (i + 1) + ". " + results.get(i));
        }
        printLine();

        int sel = readInt("  Select flight (1-" + results.size() + ") or 0 to go back: ", 0);
        if (sel == 0)
            return;
        if (sel < 1 || sel > results.size()) {
            System.out.println("\n  [!] Invalid selection.\n");
            return;
        }

        bookFlight(results.get(sel - 1), passengers);
    }

    /**
     * Searches flights using Stream API + lambda expressions.
     * Filters by origin, destination, date, and available seats.
     * Results are sorted by price ascending using Comparator lambda.
     */
    public List<Flight> searchFlights(String origin, String destination, String date, int passengers) {
        return flights.stream()
                .filter(f -> f.getOrigin().equalsIgnoreCase(origin))
                .filter(f -> f.getDestination().equalsIgnoreCase(destination))
                .filter(f -> f.getDate().equals(date))
                .filter(f -> f.getAvailableSeats() >= passengers)
                // Sort results by price ascending — lambda with Comparator
                .sorted(Comparator.comparingDouble(Flight::getPrice))
                .collect(Collectors.toList());
    }

    private void bookFlight(Flight flight, int passengers) {
        System.out.println("\n  --- PASSENGER DETAILS ---");

        String name = readNonEmptyString("  Passenger name        : ");
        String contact = readNonEmptyString("  Contact (phone/email) : ");

        // Generate a unique 6-digit confirmation number (final utility class)
        int confirmNum = ConfirmationGenerator.generate();
        FlightReservation res = new FlightReservation(flight, name, contact, passengers, confirmNum);

        // Reduce available seats by exact number of passengers booked
        flight.setAvailableSeats(flight.getAvailableSeats() - passengers);
        reservations.add(res);

        System.out.println();
        printLine();
        res.book();
        printLine();
        System.out.println();
    }

    // ================================================================
    // HOTEL: SEARCH & BOOK
    // ================================================================

    private void handleHotelSearch() {
        System.out.println("\n  --- SEARCH HOTEL ---");

        String location = readNonEmptyString("  Location (city)               : ");
        String checkIn = readNonEmptyString("  Check-in  date (YYYY-MM-DD)   : ");
        String checkOut = readNonEmptyString("  Check-out date (YYYY-MM-DD)   : ");
        int guests = readInt("  Number of guests              : ", 1);

        // Stream + lambda: filter hotels by location and enough available rooms for
        // guests
        List<Hotel> results = searchHotels(location, guests);

        if (results.isEmpty()) {
            System.out.println("\n  [!] Tidak ada hotel tersedia di lokasi tersebut.\n");
            return;
        }

        System.out.println("\n  Found " + results.size() + " available hotel(s) — sorted by price:");
        printLine();
        for (int i = 0; i < results.size(); i++) {
            System.out.println("  " + (i + 1) + ". " + results.get(i));
        }
        printLine();

        int sel = readInt("  Select hotel (1-" + results.size() + ") or 0 to go back: ", 0);
        if (sel == 0)
            return;
        if (sel < 1 || sel > results.size()) {
            System.out.println("\n  [!] Invalid selection.\n");
            return;
        }

        bookHotel(results.get(sel - 1), checkIn, checkOut, guests);
    }

    /**
     * Searches hotels using Stream API + lambda expressions.
     * Filters by location and ensures available rooms >= guests requested.
     * Results are sorted by price per night ascending.
     */
    public List<Hotel> searchHotels(String location, int guests) {
        return hotels.stream()
                .filter(h -> h.getLocation().equalsIgnoreCase(location))
                .filter(h -> h.getAvailableRooms() >= guests) // must have enough rooms for guests
                // Sort results by price per night ascending — lambda with Comparator
                .sorted(Comparator.comparingDouble(Hotel::getPricePerNight))
                .collect(Collectors.toList());
    }

    private void bookHotel(Hotel hotel, String checkIn, String checkOut, int guests) {
        System.out.println("\n  --- GUEST DETAILS ---");

        String name = readNonEmptyString("  Guest name            : ");
        String contact = readNonEmptyString("  Contact (phone/email) : ");

        // Generate a unique 6-digit confirmation number (final utility class)
        int confirmNum = ConfirmationGenerator.generate();
        HotelReservation res = new HotelReservation(hotel, name, contact, checkIn, checkOut, guests, confirmNum);

        // Deduct one room from the hotel's availability
        hotel.setAvailableRooms(hotel.getAvailableRooms() - 1);
        reservations.add(res);

        System.out.println();
        printLine();
        res.book();
        printLine();
        System.out.println();
    }

    // ================================================================
    // CANCEL RESERVATION
    // ================================================================

    private void handleCancelReservation() {
        System.out.println("\n  --- CANCEL RESERVATION ---");
        int confirmNum = readInt("  Enter confirmation number: #", 0);
        try {
            cancelReservation(confirmNum);
        } catch (ReservationNotFoundException e) {
            // Custom exception caught — inform user gracefully
            System.out.println("\n  [!] " + e.getMessage() + "\n");
        }
    }

    /**
     * Cancels a reservation by confirmation number.
     *
     * Uses pattern matching instanceof (Java 17) to identify the reservation type
     * without manual casting, then restores the correct inventory count:
     * - FlightReservation: restores actual number of passengers booked (not just 1)
     * - HotelReservation: restores 1 room to the hotel
     *
     * Throws ReservationNotFoundException if no match is found.
     */
    public void cancelReservation(int confirmNum) throws ReservationNotFoundException {
        for (Reservation res : reservations) {
            if (res.getConfirmationNumber() == confirmNum) {

                // Pattern matching instanceof (Java 17) — binds to typed variable directly
                if (res instanceof FlightReservation fr) {
                    // BUG FIX: restore the exact number of passengers, not just +1
                    fr.getFlight().setAvailableSeats(fr.getFlight().getAvailableSeats() + fr.getPassengers());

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
        // Throw custom checked exception — caller must handle it
        throw new ReservationNotFoundException(
                "No reservation found with confirmation number: #" + confirmNum);
    }

    // ================================================================
    // VIEW ALL BOOKINGS
    // ================================================================

    /**
     * Displays all active bookings.
     * Iterates reservations as Bookable — demonstrates interface polymorphism:
     * b.display() calls the correct override (FlightReservation or
     * HotelReservation)
     * without knowing the concrete type at compile time.
     */
    public void viewAllBookings() {
        System.out.println("\n  --- MY BOOKINGS ---");
        if (reservations.isEmpty()) {
            System.out.println("  You have no active bookings.\n");
            return;
        }
        System.out.println("  Total bookings: " + reservations.size());

        // Polymorphic iteration via Bookable interface
        for (Bookable b : reservations) {
            printLine();
            b.display();
        }
        printLine();
        System.out.println();
    }

    // ================================================================
    // INPUT UTILITIES
    // ================================================================

    /**
     * Reads an integer from the user. Re-prompts on invalid (non-numeric) input.
     * Validates that the value is >= minValue.
     *
     * Exception handling: catches NumberFormatException when non-integer is typed.
     *
     * @param prompt   the message to display before reading
     * @param minValue minimum acceptable value (use 0 to allow zero)
     */
    private int readInt(String prompt, int minValue) {
        while (true) {
            System.out.print(prompt);
            try {
                int value = Integer.parseInt(scanner.nextLine().trim());
                if (value < minValue) {
                    System.out.println("  [!] Value must be at least " + minValue + ".");
                } else {
                    return value;
                }
            } catch (NumberFormatException e) {
                System.out.println("  [!] Invalid input. Please enter a number.");
            }
        }
    }

    /**
     * Reads a non-empty string from the user. Re-prompts if the input is blank.
     * Ensures no field like name, city, or contact is left empty.
     *
     * @param prompt the message to display before reading
     */
    private String readNonEmptyString(String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();
            if (!input.isEmpty()) {
                return input;
            }
            System.out.println("  [!] This field cannot be empty. Please try again.");
        }
    }
}
