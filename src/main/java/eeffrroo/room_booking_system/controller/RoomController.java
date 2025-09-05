package eeffrroo.room_booking_system.controller;

import eeffrroo.room_booking_system.dto.BookingDTO;
import eeffrroo.room_booking_system.dto.RoomDTO;
import eeffrroo.room_booking_system.entity.Booking;
import eeffrroo.room_booking_system.entity.Room;
import eeffrroo.room_booking_system.service.BookingService;
import eeffrroo.room_booking_system.service.RoomService;
import org.modelmapper.ModelMapper;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/rooms")
public class RoomController {
    private final ModelMapper modelMapper;
    private final RoomService roomService;
    private final BookingService bookingService;

    public RoomController(RoomService roomService, ModelMapper modelMapper, BookingService bookingService) {
        this.roomService = roomService;
        this.modelMapper = modelMapper;
        this.bookingService = bookingService;
    }

    @GetMapping("/available")
    List<RoomDTO> available() {
        return roomService.listAvailable().stream().map(this::roomToDTO).collect(Collectors.toList());
    }

    @GetMapping("/{id}/bookings")
    List<BookingDTO> history(@PathVariable String id) {
        return bookingService.listByRoomId(id).stream().map(this::bookingToDTO).collect(Collectors.toList());
    }

    // GET /rooms/{id}/calendar?date=2023-12-01
    @GetMapping("/{id}/calendar?date={date}")
    List<BookingDTO> calendar(@PathVariable String id, @PathVariable LocalDate date) {
        return bookingService.listBookedByIntervalOfRoom(id, date.atStartOfDay(), date.atStartOfDay().plusDays(1))
                .stream()
                .map(this::bookingToDTO)
                .collect(Collectors.toList());
    }

//    @PostMapping
    // TODO: admin only
//    RoomDTO create() {
//        return roomService;
//    }

    private RoomDTO roomToDTO(Room room) {
        return this.modelMapper.map(room, RoomDTO.class);
    }

    private BookingDTO bookingToDTO(Booking booking) {
        return this.modelMapper.map(booking, BookingDTO.class);
    }
}
