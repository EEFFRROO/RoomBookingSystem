package eeffrroo.room_booking_system.dto.response;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class RoomResponse {
    private String id;
    private String name;
    private int capacity;
    private String location;
}
