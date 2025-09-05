package eeffrroo.room_booking_system.exception;

import org.springframework.http.HttpStatus;

public class RoomCapacityException extends ApiException {
    public static String CODE = "ROOM_CAPACITY_EXCEPTION";

    public RoomCapacityException(int maxCapacity) {
        super(
                CODE,
                "Количество участников не может превышать " + maxCapacity,
                HttpStatus.BAD_REQUEST
        );
    }
}
