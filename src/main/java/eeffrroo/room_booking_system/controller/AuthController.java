package eeffrroo.room_booking_system.controller;

import eeffrroo.room_booking_system.dto.TokenDTO;
import eeffrroo.room_booking_system.dto.request.LoginRequest;
import eeffrroo.room_booking_system.dto.request.RegisterRequest;
import eeffrroo.room_booking_system.dto.response.UserResponse;
import eeffrroo.room_booking_system.entity.User;
import eeffrroo.room_booking_system.service.UserService;
import jakarta.validation.Valid;
import org.modelmapper.ModelMapper;
import org.springframework.security.access.annotation.Secured;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api")
public class AuthController {

    private final UserService userService;
    private final ModelMapper modelMapper;

    public AuthController(UserService userService, ModelMapper modelMapper) {
        this.userService = userService;
        this.modelMapper = modelMapper;
    }

    @PostMapping("/auth/signup")
    UserResponse signup(@RequestBody @Valid RegisterRequest registerRequest) {
        return toUserResponse(
                userService.register(
                    registerRequest.getUsername(),
                    registerRequest.getEmail(),
                    registerRequest.getPassword()
                )
        );
    }

    @PostMapping("/auth/signin")
    TokenDTO signin(@RequestBody @Valid LoginRequest loginRequest) {
        return userService.login(
                loginRequest.getUsername(),
                loginRequest.getPassword()
        );
    }

    @GetMapping("/users")
    @Secured({"ROLE_ADMIN"})
    List<UserResponse> users() {
        return userService.getUsers().stream().map(this::toUserResponse).collect(Collectors.toList());
    }

    private UserResponse toUserResponse(User user) {
        return modelMapper.map(user, UserResponse.class);
    }
}
