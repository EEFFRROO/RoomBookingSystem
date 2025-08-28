package eeffrroo.room_booking_system.controller;

import eeffrroo.room_booking_system.dto.request.CreateBookingRequest;
import eeffrroo.room_booking_system.dto.response.BookingResponse;
import eeffrroo.room_booking_system.entity.Booking;
import eeffrroo.room_booking_system.service.BookingService;
import jakarta.validation.Valid;
import org.modelmapper.ModelMapper;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/bookings")
public class BookingController {
    private final BookingService bookingService;
    private final ModelMapper modelMapper;

    public BookingController(BookingService bookingService, ModelMapper modelMapper) {
        this.bookingService = bookingService;
        this.modelMapper = modelMapper;
    }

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

    @PatchMapping("/{id}/cancel")
    void cancel(@PathVariable String id) {
        bookingService.cancel(id);
    }

    private BookingResponse toBookingResponse(Booking booking) {
        return modelMapper.map(booking, BookingResponse.class);
    }
}
