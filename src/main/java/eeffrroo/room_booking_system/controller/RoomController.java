package eeffrroo.room_booking_system.controller;

import eeffrroo.room_booking_system.dto.BookingDTO;
import eeffrroo.room_booking_system.dto.RoomDTO;
import eeffrroo.room_booking_system.dto.request.CreateRoomRequest;
import eeffrroo.room_booking_system.dto.response.UserResponse;
import eeffrroo.room_booking_system.entity.Booking;
import eeffrroo.room_booking_system.entity.Room;
import eeffrroo.room_booking_system.service.BookingService;
import eeffrroo.room_booking_system.service.RoomService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.ArraySchema;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.modelmapper.ModelMapper;
import org.springframework.security.access.annotation.Secured;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/rooms")
@Tag(
        name = "Room",
        description = "Операции с комнатами"
)
public class RoomController {
    private final ModelMapper modelMapper;
    private final RoomService roomService;
    private final BookingService bookingService;

    public RoomController(RoomService roomService, ModelMapper modelMapper, BookingService bookingService) {
        this.roomService = roomService;
        this.modelMapper = modelMapper;
        this.bookingService = bookingService;
    }

    @Operation(
            summary = "Список доступных комнат",
            description = "Получить список доступных комнат для бронирования"
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "Получен список комнат",
                    content = @Content(
                            mediaType = "application/json",
                            array = @ArraySchema(schema = @Schema(implementation = RoomDTO.class))
                    )
            )
    })
    @GetMapping("/available")
    List<RoomDTO> available() {
        return roomService.listAvailable().stream().map(this::roomToDTO).collect(Collectors.toList());
    }

    @Operation(
            summary = "История бронирования",
            description = "Получить история бронирования комнаты"
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "Получена история бронирования",
                    content = @Content(
                            mediaType = "application/json",
                            array = @ArraySchema(schema = @Schema(implementation = BookingDTO.class))
                    )
            )
    })
    @GetMapping("/{id}/bookings")
    List<BookingDTO> history(@PathVariable String id) {
        return bookingService.listByRoomId(id).stream().map(this::bookingToDTO).collect(Collectors.toList());
    }

    @Operation(
            summary = "Все брони комнаты по дате",
            description = "Получить все брони комнаты по дате"
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "Получен список всех броней по дате",
                    content = @Content(
                            mediaType = "application/json",
                            array = @ArraySchema(schema = @Schema(implementation = BookingDTO.class))
                    )
            )
    })
    @PostMapping("/{id}/calendar")
    List<BookingDTO> calendar(@PathVariable String id, @RequestParam LocalDate date) {
        return bookingService.listBookedByIntervalOfRoom(id, date.atStartOfDay(), date.atStartOfDay().plusDays(1))
                .stream()
                .map(this::bookingToDTO)
                .collect(Collectors.toList());
    }

    @Operation(
            summary = "Создание комнаты",
            description = "Создание комнаты (только администратор)"
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "Комната успешно создана",
                    content = @Content(
                            mediaType = "application/json",
                            schema = @Schema(implementation = RoomDTO.class)
                    )
            )
    })
    @PostMapping
    @Secured({"ROLE_ADMIN"})
    RoomDTO create(@RequestBody CreateRoomRequest request) {
        return roomToDTO(roomService.create(
            request.getName(),
            request.getCapacity(),
            request.getLocation()
        ));
    }

    private RoomDTO roomToDTO(Room room) {
        return this.modelMapper.map(room, RoomDTO.class);
    }

    private BookingDTO bookingToDTO(Booking booking) {
        return this.modelMapper.map(booking, BookingDTO.class);
    }
}
