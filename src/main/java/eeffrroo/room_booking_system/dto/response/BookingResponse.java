package eeffrroo.room_booking_system.dto.response;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.List;

@Getter
@Setter
@Schema(description = "Информация о бронировании")
public class BookingResponse {
    @Schema(description = "Идентификатор бронирования")
    private String id;
    @Schema(description = "Дата начала бронирования")
    private LocalDateTime startDate;
    @Schema(description = "Дата окончания бронирования")
    private LocalDateTime endDate;
    @Schema(description = "Забронированная комната")
    private RoomResponse room;
    @Schema(description = "Владелец брони")
    private UserResponse user;
    @Schema(description = "Участники")
    private List<UserResponse> participants;
}
