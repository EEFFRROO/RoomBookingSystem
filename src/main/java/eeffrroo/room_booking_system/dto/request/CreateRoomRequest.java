package eeffrroo.room_booking_system.dto.request;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Schema(description = "Запрос на создание комнаты")
public class CreateRoomRequest {
    @Schema(description = "Название комнаты")
    String name;
    @Schema(description = "Вместимость комнаты")
    int capacity;
    @Schema(description = "Расположение комнаты")
    String location;
}
