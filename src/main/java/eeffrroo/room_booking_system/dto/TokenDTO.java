package eeffrroo.room_booking_system.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@Schema(description = "Токен пользователя")
public class TokenDTO {
    @Schema(description = "Строкове значение токена пользователя")
    private String token;
}
