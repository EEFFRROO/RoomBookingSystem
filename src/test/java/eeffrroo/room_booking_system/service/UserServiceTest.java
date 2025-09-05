package eeffrroo.room_booking_system.service;

import eeffrroo.room_booking_system.dto.TokenDTO;
import eeffrroo.room_booking_system.entity.User;
import eeffrroo.room_booking_system.exception.InvalidUserCredentialsException;
import eeffrroo.room_booking_system.exception.UserAlreadyExistsException;
import eeffrroo.room_booking_system.exception.UserNotFoundException;
import eeffrroo.room_booking_system.repository.UserRepository;
import eeffrroo.room_booking_system.service.impl.UserServiceImpl;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.List;
import java.util.Optional;

@ExtendWith(MockitoExtension.class)
public class UserServiceTest {

    @Mock
    private UserRepository userRepository;

    @Mock
    private PasswordEncoder passwordEncoder;

    @Mock
    private JwtService jwtService;

    @InjectMocks
    private UserServiceImpl userService;

    private User existingUser;

    @BeforeEach
    void setUp() {
        existingUser = new User();
        existingUser.setUsername("Ivan");
        existingUser.setEmail("Ivan@test.com");
        existingUser.setPassword("encPassword");
    }

    @Test
    void register_creates_user_when_username_free() {
        when(userRepository.findOneByUsername("Oleg")).thenReturn(Optional.empty());
        when(passwordEncoder.encode("password")).thenReturn("encPassword");
        when(userRepository.save(any(User.class))).thenAnswer(inv -> inv.getArgument(0));

        User created = userService.register("Oleg", "oleg@test.com", "password");

        assertNotNull(created);
        assertEquals("Oleg", created.getUsername());
        assertEquals("oleg@test.com", created.getEmail());
        assertEquals("encPassword", created.getPassword());
        verify(userRepository, times(1)).save(any(User.class));
    }

    @Test
    void register_throws_when_username_taken() {
        when(userRepository.findOneByUsername("Ivan")).thenReturn(Optional.of(existingUser));
        assertThrows(UserAlreadyExistsException.class, () -> userService.register("Ivan", "vanya@test.com", "parolVani"));
        verify(userRepository, never()).save(any());
    }

    @Test
    void getUsers_returns_all() {
        when(userRepository.findAll()).thenReturn(List.of(existingUser));
        List<User> users = userService.getUsers();
        assertEquals(1, users.size());
        assertEquals("Ivan", users.get(0).getUsername());
        verify(userRepository, times(1)).findAll();
    }

    @Test
    void login_returns_token_on_valid_credentials() {
        when(userRepository.findOneByUsername("Ivan")).thenReturn(Optional.of(existingUser));
        when(passwordEncoder.matches("parolVani", "encPassword")).thenReturn(true);
        when(jwtService.generateToken(existingUser)).thenReturn("generated-jwt-token");

        TokenDTO token = userService.login("Ivan", "parolVani");
        assertNotNull(token);
        assertEquals("generated-jwt-token", token.getToken());
    }

    @Test
    void login_throws_when_user_not_found() {
        when(userRepository.findOneByUsername("Olya")).thenReturn(Optional.empty());
        assertThrows(UserNotFoundException.class, () -> userService.login("Olya", "randomPassword"));
    }

    @Test
    void login_throws_when_password_invalid() {
        when(userRepository.findOneByUsername("Ivan")).thenReturn(Optional.of(existingUser));
        when(passwordEncoder.matches("wrong", "encPassword")).thenReturn(false);
        assertThrows(InvalidUserCredentialsException.class, () -> userService.login("Ivan", "wrong"));
    }
}
