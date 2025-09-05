package eeffrroo.room_booking_system.dto.request;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.Getter;
import lombok.Setter;

import java.io.File;
import java.util.List;

@JsonIgnoreProperties(ignoreUnknown = false)
@Getter
@Setter
public class BookingDescriptionRequest {
    private String description;
    private List<File> files;
}
