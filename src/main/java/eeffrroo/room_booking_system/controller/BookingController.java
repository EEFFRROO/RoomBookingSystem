package eeffrroo.room_booking_system.controller;

import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/bookings")
public class BookingController {

    @PostMapping
    void create() {}

    @PatchMapping("/$id/cancel")
    void cancel() {}
}
