package eeffrroo.room_booking_system.exception;

import org.springframework.http.HttpStatus;

public class UserAlreadyExistsException extends ApiException {
    public static String CODE = "USER_ALREADY_EXISTS";

    public UserAlreadyExistsException(String username) {
        super(
                CODE,
                "User with username '" + username + "' already exists",
                HttpStatus.CONFLICT
        );
    }
}
