package eeffrroo.room_booking_system.exception;

import org.springframework.http.HttpStatus;

public class UserNotFoundException extends ApiException {
    public static String CODE = "USER_NOT_FOUND";

    public UserNotFoundException(String userId) {
        super(
                CODE,
                "User with id '" + userId + "' not found",
                HttpStatus.NOT_FOUND
        );
    }
}
