package eeffrroo.room_booking_system.exception;

import org.springframework.http.HttpStatus;

public class InvalidUserCredentialsException extends ApiException {
    public static String CODE = "INVALID_USER_CREDENTIALS";

    public InvalidUserCredentialsException() {
        super(
                CODE,
                "Неверный логин или пароль",
                HttpStatus.BAD_REQUEST
        );
    }
}
