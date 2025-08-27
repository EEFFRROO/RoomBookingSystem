package eeffrroo.room_booking_system.dto.request;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import eeffrroo.room_booking_system.repository.RoomRepository;
import eeffrroo.room_booking_system.repository.UserRepository;
import eeffrroo.room_booking_system.validation.ExistedEntityId;
import eeffrroo.room_booking_system.validation.ValidBookingTime;
import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.List;

@Getter
@Setter
@ValidBookingTime(
        startDateField = "startDate",
        endDateField = "endDate",
        roomIdField = "roomId"
)
@JsonIgnoreProperties(ignoreUnknown = false)
public class CreateBookingRequest {
    @NotBlank
    @ExistedEntityId(repositoryClass = RoomRepository.class)
    private String roomId;
    @ExistedEntityId(repositoryClass = UserRepository.class)
    private String userId; // TODO: На текущего пользователя
    @Future
    @NotNull
    private LocalDateTime startDate;
    @Future
    @NotNull
    private LocalDateTime endDate;
    private List<String> participantsIds = List.of();
}
