package eeffrroo.room_booking_system.controller;

import eeffrroo.room_booking_system.dto.TokenDTO;
import eeffrroo.room_booking_system.dto.request.LoginRequest;
import eeffrroo.room_booking_system.dto.request.RegisterRequest;
import eeffrroo.room_booking_system.dto.response.UserResponse;
import eeffrroo.room_booking_system.entity.User;
import eeffrroo.room_booking_system.service.UserService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.ArraySchema;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.modelmapper.ModelMapper;
import org.springframework.security.access.annotation.Secured;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api")
@Tag(
        name = "Auth",
        description = "Авторизация"
)
public class AuthController {

    private final UserService userService;
    private final ModelMapper modelMapper;

    public AuthController(UserService userService, ModelMapper modelMapper) {
        this.userService = userService;
        this.modelMapper = modelMapper;
    }

    @Operation(
            summary = "Зарегистрироваться",
            description = "Регистрация пользователя"
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "Успешно зарегистрирован пользователь",
                    content = @Content(
                            mediaType = "application/json",
                            schema = @Schema(implementation = UserResponse.class)
                    )
            )
    })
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

    @Operation(
            summary = "Авторизоваться",
            description = "Авторизация пользователя"
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "Успешно сгенерирован токен",
                    content = @Content(
                            mediaType = "application/json",
                            schema = @Schema(implementation = TokenDTO.class)
                    )
            )
    })
    @PostMapping("/auth/signin")
    TokenDTO signin(@RequestBody @Valid LoginRequest loginRequest) {
        return userService.login(
                loginRequest.getUsername(),
                loginRequest.getPassword()
        );
    }

    @Operation(
            summary = "Список пользователей",
            description = "Получить список пользователей"
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "Получен список пользователей",
                    content = @Content(
                            mediaType = "application/json",
                            array = @ArraySchema(schema = @Schema(implementation = UserResponse.class))
                    )
            )
    })
    @GetMapping("/users")
    @Secured({"ROLE_ADMIN"})
    List<UserResponse> users() {
        return userService.getUsers().stream().map(this::toUserResponse).collect(Collectors.toList());
    }

    private UserResponse toUserResponse(User user) {
        return modelMapper.map(user, UserResponse.class);
    }
}
