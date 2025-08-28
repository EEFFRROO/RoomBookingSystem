package eeffrroo.room_booking_system.dto.request;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.validation.constraints.NotEmpty;
import lombok.Getter;
import lombok.Setter;

@JsonIgnoreProperties(ignoreUnknown = false)
@Getter
@Setter
public class LoginRequest {
    @NotEmpty
    private String username;

    @NotEmpty
    private String password;
}