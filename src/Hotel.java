/**
 * Entity class representing a hotel service.
 * All fields are private (encapsulation), accessed via getters/setters.
 */
public class Hotel {

    private String hotelId;
    private String name;
    private String location;
    private int    availableRooms;
    private double pricePerNight;

    public Hotel(String hotelId, String name, String location,
                 int availableRooms, double pricePerNight) {
        this.hotelId        = hotelId;
        this.name           = name;
        this.location       = location;
        this.availableRooms = availableRooms;
        this.pricePerNight  = pricePerNight;
    }

    public String getHotelId()        { return hotelId; }
    public String getName()           { return name; }
    public String getLocation()       { return location; }
    public int    getAvailableRooms() { return availableRooms; }
    public double getPricePerNight()  { return pricePerNight; }

    public void setAvailableRooms(int availableRooms) {
        this.availableRooms = availableRooms;
    }

    @Override
    public String toString() {
        return String.format("[%s] %s | Location: %s | Rooms: %d | Price: Rp%.0f/night",
                hotelId, name, location, availableRooms, pricePerNight);
    }
}
