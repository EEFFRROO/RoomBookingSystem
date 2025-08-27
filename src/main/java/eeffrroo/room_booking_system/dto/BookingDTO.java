package eeffrroo.room_booking_system.dto;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
public class BookingDTO {
    private String id;
    private LocalDateTime startDate;
    private LocalDateTime endDate;
}
