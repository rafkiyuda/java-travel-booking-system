/**
 * Custom exception thrown when a reservation cannot be found
 * by the given confirmation number.
 */
public class ReservationNotFoundException extends Exception {
    public ReservationNotFoundException(String message) {
        super(message);
    }
}
