package eeffrroo.room_booking_system.service;

import eeffrroo.room_booking_system.config.SecurityConfig;
import eeffrroo.room_booking_system.entity.User;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.annotation.Import;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.testcontainers.containers.PostgreSQLContainer;
import org.testcontainers.junit.jupiter.Container;
import org.testcontainers.junit.jupiter.Testcontainers;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@Testcontainers
@SpringBootTest
@Import(SecurityConfig.class)
public class UserServiceIntegrationTest {

    @Container
    PostgreSQLContainer<?> postgres = new PostgreSQLContainer<>("postgres:16");
    @Autowired
    private UserService userService;
    @MockitoBean
    private JwtService jwtService;

    @Test
    void createBooking_success() {
        User user1 = userService.register("firstUser", "user1@example.com", "pass1234");
        User user2 = userService.register("secondUser", "user2@example.com", "pass1234");
        List<String> userIds = userService.getUsers().stream().map(User::getId).toList();
        assertTrue(userIds.contains(user1.getId()));
        assertTrue(userIds.contains(user2.getId()));
    }

}
