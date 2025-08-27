package eeffrroo.room_booking_system.exception;

import org.springframework.http.HttpStatus;

public class UserNotFoundException extends ApiException {
    public static String CODE = "USER_NOT_FOUND";

    public UserNotFoundException(String roomId) {
        super(
                CODE,
                "User with id '" + roomId + "' not found",
                HttpStatus.NOT_FOUND
        );
    }
}
