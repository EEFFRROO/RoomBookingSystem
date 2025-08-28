package eeffrroo.room_booking_system.dto.request;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotEmpty;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.validator.constraints.Length;

@JsonIgnoreProperties(ignoreUnknown = false)
@Getter
@Setter
public class RegisterRequest {
    @NotEmpty
    @Length(min = 5, max = 20, message = "Имя пользователя должно быть длиной от 8 до 20 символов")
    private String username;

    @NotEmpty
    @Length(min = 8, max = 20, message = "Пароль должен быть длиной от 8 до 20 символов")
    private String password;

    @NotEmpty
    @Email
    private String email;
}
