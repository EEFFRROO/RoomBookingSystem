package eeffrroo.room_booking_system.exception;

import org.springframework.http.HttpStatus;

public class BookingNotFoundException extends ApiException {
    public static String CODE = "BOOKING_NOT_FOUND";

    public BookingNotFoundException(String bookingId) {
        super(
                CODE,
                "Booking with id '" + bookingId + "' not found",
                HttpStatus.NOT_FOUND
        );
    }
}
