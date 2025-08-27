package eeffrroo.room_booking_system.exception;

import org.springframework.http.HttpStatus;

public class RoomNotFoundException extends ApiException {
    public static String CODE = "ROOM_NOT_FOUND";

    public RoomNotFoundException(String roomId) {
        super(
                CODE,
                "Room with id '" + roomId + "' not found",
                HttpStatus.NOT_FOUND
        );
    }
}
