public class ExceptionHandlingDemo {
    public static void main(String[] args) {
        attemptBooking(3, 2);
        attemptBooking(0, 2);
    }

    private static void attemptBooking(int seatsRequested, int seatsAvailable) {
        try {
            confirmBooking(seatsRequested, seatsAvailable);
        } catch (SeatUnavailableException exception) {
            System.out.println("Booking declined: " + exception.getMessage());
        } catch (IllegalArgumentException exception) {
            System.out.println("Invalid request: " + exception.getMessage());
        } finally {
            System.out.println("Booking attempt finished.");
        }
    }

    private static void confirmBooking(int seatsRequested, int seatsAvailable)
            throws SeatUnavailableException {
        if (seatsRequested <= 0) {
            throw new IllegalArgumentException("At least one seat is required.");
        }
        if (seatsAvailable < 0) {
            throw new IllegalArgumentException("Available seats cannot be negative.");
        }
        if (seatsRequested > seatsAvailable) {
            throw new SeatUnavailableException(seatsRequested, seatsAvailable);
        }
        System.out.println("Confirmed " + seatsRequested + " seat(s).");
    }

    private static final class SeatUnavailableException extends Exception {
        private static final long serialVersionUID = 1L;

        private SeatUnavailableException(int requested, int available) {
            super("requested " + requested + ", only " + available + " available");
        }
    }
}
