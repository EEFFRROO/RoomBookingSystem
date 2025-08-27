package eeffrroo.room_booking_system.dto.response;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.List;

@Getter
@Setter
public class BookingResponse {
    private String id;
    private LocalDateTime startDate;
    private LocalDateTime endDate;
    private RoomResponse room;
    private UserResponse user;
    private List<UserResponse> participants;
}
