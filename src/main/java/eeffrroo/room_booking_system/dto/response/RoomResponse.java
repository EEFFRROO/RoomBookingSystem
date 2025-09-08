package eeffrroo.room_booking_system.dto.response;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Schema(description = "Информация о комнате")
public class RoomResponse {
    @Schema(description = "Идентификатор комнаты")
    private String id;
    @Schema(description = "Наименование комнаты", example = "Главная переговорная комната")
    private String name;
    @Schema(description = "Вместимость комнаты", example = "4")
    private int capacity;
    @Schema(description = "Расположение комнаты", example = "Первый этаж московского офиса")
    private String location;
}
