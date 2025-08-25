package eeffrroo.room_booking_system.controller;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/rooms")
public class RoomController {

    @GetMapping("/available")
    void available() {}

    @GetMapping("/{id}/bookings")
    String history(@PathVariable String id) {
        return "History bookings of room " + id;
    }
}
