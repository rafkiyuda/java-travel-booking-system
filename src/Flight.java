/**
 * Entity class representing a flight service.
 * All fields are private (encapsulation), accessed via getters/setters.
 */
public class Flight {

    private String flightNumber;
    private String origin;
    private String destination;
    private String date;
    private int    availableSeats;
    private double price;

    public Flight(String flightNumber, String origin, String destination,
                  String date, int availableSeats, double price) {
        this.flightNumber   = flightNumber;
        this.origin         = origin;
        this.destination    = destination;
        this.date           = date;
        this.availableSeats = availableSeats;
        this.price          = price;
    }

    public String getFlightNumber()   { return flightNumber; }
    public String getOrigin()         { return origin; }
    public String getDestination()    { return destination; }
    public String getDate()           { return date; }
    public int    getAvailableSeats() { return availableSeats; }
    public double getPrice()          { return price; }

    public void setAvailableSeats(int availableSeats) {
        this.availableSeats = availableSeats;
    }

    @Override
    public String toString() {
        return String.format("[%s] %s -> %s | Date: %s | Seats: %d | Price: Rp%.0f",
                flightNumber, origin, destination, date, availableSeats, price);
    }
}
