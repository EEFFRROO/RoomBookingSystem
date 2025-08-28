package eeffrroo.room_booking_system.service;

import eeffrroo.room_booking_system.dto.TokenDTO;
import eeffrroo.room_booking_system.dto.response.UserResponse;
import eeffrroo.room_booking_system.entity.User;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotEmpty;
import org.hibernate.validator.constraints.Length;

import java.util.List;

public interface UserService {
    User register(String username, String email, String password);
    List<User> getUsers();
    TokenDTO login(String username, String password);
}
