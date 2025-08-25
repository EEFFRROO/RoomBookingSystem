package eeffrroo.room_booking_system.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class AuthController {

    @PostMapping("/auth/signup")
    void signup() {}

    @PostMapping("/auth/signin")
    void signin() {}

    @GetMapping("/users")
    void users() {}
}
