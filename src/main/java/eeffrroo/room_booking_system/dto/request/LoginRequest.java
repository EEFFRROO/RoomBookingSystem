package eeffrroo.room_booking_system.dto.request;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotEmpty;
import lombok.Getter;
import lombok.Setter;

@JsonIgnoreProperties(ignoreUnknown = false)
@Getter
@Setter
@Schema(description = "Запрос на авторизацию")
public class LoginRequest {
    @NotEmpty
    @Schema(description = "Имя пользователя")
    private String username;

    @NotEmpty
    @Schema(description = "Пароль пользователя")
    private String password;
}