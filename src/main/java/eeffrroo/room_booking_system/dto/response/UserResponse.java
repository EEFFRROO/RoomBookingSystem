package eeffrroo.room_booking_system.dto.response;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Schema(description = "Информация о пользователе")
public class UserResponse {
    @Schema(description = "Идентификатор пользователя")
    private String id;
    @Schema(description = "Имя пользователя", example = "Ivan")
    private String username;
    @Schema(description = "Почта пользователя", example = "user@example.com")
    private String email;
    @Schema(description = "Роль пользователя", example = "[\"ROLE_USER\", \"ROLE_ADMIN\"]")
    private String role;
}
