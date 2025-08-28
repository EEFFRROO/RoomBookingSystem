package eeffrroo.room_booking_system.service.impl;

import eeffrroo.room_booking_system.dto.TokenDTO;
import eeffrroo.room_booking_system.entity.User;
import eeffrroo.room_booking_system.enums.UserRole;
import eeffrroo.room_booking_system.exception.InvalidUserCredentialsException;
import eeffrroo.room_booking_system.exception.UserAlreadyExistsException;
import eeffrroo.room_booking_system.exception.UserNotFoundException;
import eeffrroo.room_booking_system.repository.UserRepository;
import eeffrroo.room_booking_system.service.JwtService;
import eeffrroo.room_booking_system.service.UserService;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserServiceImpl implements UserService {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;

    public UserServiceImpl(UserRepository userRepository, PasswordEncoder passwordEncoder, JwtService jwtService) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtService = jwtService;
    }

    @Override
    public User register(String username, String email, String password) {
        if (userRepository.findOneByUsername(username).isPresent()) {
            throw new UserAlreadyExistsException(username);
        }

        User user = new User();
        user.setUsername(username);
        user.setEmail(email);
        user.setRole(UserRole.ROLE_USER.name());
        user.setPassword(passwordEncoder.encode(password));

        return userRepository.save(user);
    }

    @Override
    public List<User> getUsers() {
        return userRepository.findAll();
    }

    @Override
    public TokenDTO login(String username, String password) {
        User user = userRepository.findOneByUsername(username).orElseThrow(() -> new UserNotFoundException(username));
        if (!passwordEncoder.matches(password, user.getPassword())) {
            throw new InvalidUserCredentialsException();
        }

        return new TokenDTO(jwtService.generateToken(user));
    }
}
