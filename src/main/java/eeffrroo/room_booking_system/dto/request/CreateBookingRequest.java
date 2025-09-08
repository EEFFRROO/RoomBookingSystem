package eeffrroo.room_booking_system.dto.request;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import eeffrroo.room_booking_system.repository.RoomRepository;
import eeffrroo.room_booking_system.repository.UserRepository;
import eeffrroo.room_booking_system.validation.ExistedEntityId;
import eeffrroo.room_booking_system.validation.ValidBookingTime;
import io.swagger.v3.oas.annotations.media.Schema;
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
@Schema(description = "Запрос на бронирование комнаты")
public class CreateBookingRequest {
    @NotBlank
    @ExistedEntityId(repositoryClass = RoomRepository.class)
    @Schema(description = "Идентификатор комнаты")
    private String roomId;
    @ExistedEntityId(repositoryClass = UserRepository.class)
    @Schema(description = "Идентификатор пользователя")
    private String userId; // TODO: На текущего пользователя
    @Future
    @NotNull
    @Schema(description = "Дата начала бронирования")
    private LocalDateTime startDate;
    @Future
    @NotNull
    @Schema(description = "Дата окончания бронирования")
    private LocalDateTime endDate;
    @Schema(description = "Список участников")
    private List<String> participantsIds = List.of();
}
