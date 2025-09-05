package eeffrroo.room_booking_system.controller;

import eeffrroo.room_booking_system.dto.request.BookingDescriptionRequest;
import eeffrroo.room_booking_system.dto.request.CreateBookingRequest;
import eeffrroo.room_booking_system.dto.response.BookingResponse;
import eeffrroo.room_booking_system.entity.Booking;
import eeffrroo.room_booking_system.service.BookingService;
import jakarta.validation.Valid;
import org.modelmapper.ModelMapper;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.awt.print.Book;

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

    @PreAuthorize("hasRole('ROLE_ADMIN') or #booking.user.id == authentication.principal.id")
    @PatchMapping("/{booking}/cancel")
    void cancel(@PathVariable Booking booking) {
        bookingService.cancel(booking.getId());
    }

    @PostMapping("/{booking}/addDescription")
    BookingResponse addDescription(@PathVariable Booking booking, @RequestBody BookingDescriptionRequest bookingDescriptionRequest) {
        return toBookingResponse(bookingService.addDescriptionAndFiles(
                booking,
                bookingDescriptionRequest.getDescription(),
                bookingDescriptionRequest.getFiles()
        ));
    }

    private BookingResponse toBookingResponse(Booking booking) {
        return modelMapper.map(booking, BookingResponse.class);
    }
}
