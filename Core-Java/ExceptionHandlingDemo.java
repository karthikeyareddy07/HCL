public class ExceptionHandlingDemo {
    public static void main(String[] args) {
        try {
            confirmBooking(3, 2);
            confirmBooking(0, 2);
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
        if (seatsRequested > seatsAvailable) {
            throw new SeatUnavailableException(seatsRequested, seatsAvailable);
        }
        System.out.println("Confirmed " + seatsRequested + " seat(s).");
    }

    private static final class SeatUnavailableException extends Exception {
        private SeatUnavailableException(int requested, int available) {
            super("requested " + requested + ", only " + available + " available");
        }
    }
}
