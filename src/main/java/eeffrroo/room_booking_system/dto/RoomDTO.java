package eeffrroo.room_booking_system.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.validator.constraints.Length;

@Getter
@Setter
public class RoomDTO {
    private String id;

    @Length(min = 1, max = 50)
    @NotBlank
    private String name;

    @Min(value = 1)
    @NotBlank
    private int capacity;

    @Length(min = 1, max = 50)
    @NotBlank
    private String location;
}
