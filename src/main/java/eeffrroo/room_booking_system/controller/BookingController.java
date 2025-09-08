package eeffrroo.room_booking_system.controller;

import eeffrroo.room_booking_system.dto.request.CreateBookingRequest;
import eeffrroo.room_booking_system.dto.response.BookingResponse;
import eeffrroo.room_booking_system.entity.Booking;
import eeffrroo.room_booking_system.exception.BookingNotFoundException;
import eeffrroo.room_booking_system.service.BookingService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.modelmapper.ModelMapper;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@RestController
@RequestMapping("/api/bookings")
@Tag(
        name = "Booking",
        description = "Операции с бронями"
)
public class BookingController {
    private final BookingService bookingService;
    private final ModelMapper modelMapper;

    public BookingController(BookingService bookingService, ModelMapper modelMapper) {
        this.bookingService = bookingService;
        this.modelMapper = modelMapper;
    }

    @Operation(
            summary = "Создать бронь",
            description = "Создание брони комнаты"
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "Успешная бронь комнаты",
                    content = @Content(
                            mediaType = "application/json",
                            schema = @Schema(implementation = BookingResponse.class)
                    )
            )
    })
    @PostMapping
    BookingResponse create(@RequestBody @Valid CreateBookingRequest request) {
        return toBookingResponse(
                bookingService.create(
                    request.getRoomId(),
                    request.getUserId(),
                    request.getStartDate(),
                    request.getEndDate(),
                    request.getParticipantsIds()
                )
        );
    }

    @Operation(
            summary = "Отменить бронь",
            description = "Отмена брони"
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "Успешно отменена бронь",
                    content = @Content(
                            mediaType = "application/json",
                            schema = @Schema(implementation = BookingResponse.class)
                    )
            )
    })
    @PreAuthorize("hasRole('ROLE_ADMIN')")
    @PatchMapping("/{id}/cancel")
    void cancel(@PathVariable String id) {
        Booking booking = bookingService.findById(id).orElseThrow(() -> new BookingNotFoundException(id));
        bookingService.cancel(booking.getId());
    }

    @Operation(
            summary = "Добавить описание и файлы",
            description = "Добавление описания и файлов"
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "Бронь успешно обновлена",
                    content = @Content(
                            mediaType = "application/json",
                            schema = @Schema(implementation = BookingResponse.class)
                    )
            )
    })
    @PostMapping("/{id}/addDescription")
    BookingResponse addDescription(
            @PathVariable String id,
            @RequestParam("description") String description,
            @RequestPart(value = "files", required = false) List<MultipartFile> files) {
        return toBookingResponse(bookingService.addDescriptionAndFiles(
                id,
                description,
                files
        ));
    }

    private BookingResponse toBookingResponse(Booking booking) {
        return modelMapper.map(booking, BookingResponse.class);
    }
}
