package eeffrroo.room_booking_system.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import eeffrroo.room_booking_system.config.SecurityConfig;
import eeffrroo.room_booking_system.dto.TokenDTO;
import eeffrroo.room_booking_system.dto.request.LoginRequest;
import eeffrroo.room_booking_system.dto.request.RegisterRequest;
import eeffrroo.room_booking_system.entity.User;
import eeffrroo.room_booking_system.enums.UserRole;
import eeffrroo.room_booking_system.exception.InvalidUserCredentialsException;
import eeffrroo.room_booking_system.exception.UserAlreadyExistsException;
import eeffrroo.room_booking_system.service.JwtService;
import eeffrroo.room_booking_system.service.UserService;
import org.junit.jupiter.api.Test;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.autoconfigure.security.servlet.SecurityAutoConfiguration;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;


import static org.mockito.ArgumentMatchers.*;
import static org.mockito.BDDMockito.given;
import static org.mockito.Mockito.verify;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(value = AuthController.class, excludeAutoConfiguration = SecurityAutoConfiguration.class)
class AuthControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private UserService userService;

    @MockitoBean
    private ModelMapper modelMapper;

    @MockitoBean
    private JwtService jwtService;

    @MockitoBean
    private SecurityConfig securityConfig;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    void register_ShouldReturnUserResponse_WhenValidRequest() throws Exception {
        RegisterRequest request = new RegisterRequest();
        request.setUsername("testuser");
        request.setEmail("test@example.com");
        request.setPassword("pass1234");

        User user = createTestUser();

        given(userService.register(anyString(), anyString(), anyString())).willReturn(user);

        mockMvc.perform(post("/api/auth/signup")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isOk());

        verify(userService).register("testuser", "test@example.com", "pass1234");
    }

    @Test
    void register_ShouldReturnBadRequest_WhenInvalidRequest() throws Exception {
        RegisterRequest request = new RegisterRequest();

        mockMvc.perform(post("/api/auth/signup")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isBadRequest());
    }

    @Test
    void register_ShouldReturnBadRequest_WhenUserAlreadyExists() throws Exception {
        RegisterRequest request = new RegisterRequest();
        request.setUsername("existinguser");
        request.setEmail("existing@example.com");
        request.setPassword("pass1234");

        given(userService.register(anyString(), anyString(), anyString()))
                .willThrow(new UserAlreadyExistsException("existinguser"));

        mockMvc.perform(post("/api/auth/signup")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isConflict());
    }

    @Test
    void login_ShouldReturnTokenDTO_WhenValidCredentials() throws Exception {
        LoginRequest request = new LoginRequest();
        request.setUsername("testuser");
        request.setPassword("pass1234");

        TokenDTO tokenDTO = new TokenDTO("JwT-tOkEn");

        given(userService.login(anyString(), anyString())).willReturn(tokenDTO);

        mockMvc.perform(post("/api/auth/signin")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.token").value("JwT-tOkEn"));

        verify(userService).login("testuser", "pass1234");
    }

    @Test
    void login_ShouldReturnBadRequest_WhenInvalidCredentials() throws Exception {
        LoginRequest request = new LoginRequest();
        request.setUsername("testuser");
        request.setPassword("wrongpassword");

        given(userService.login(anyString(), anyString()))
                .willThrow(new InvalidUserCredentialsException());

        mockMvc.perform(post("/api/auth/signin")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isBadRequest());
    }

    @Test
    void login_ShouldReturnBadRequest_WhenInvalidRequest() throws Exception {
        LoginRequest request = new LoginRequest();

        mockMvc.perform(post("/api/auth/signin")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isBadRequest());
    }

    private User createTestUser() {
        User user = new User();
        user.setUsername("testuser");
        user.setEmail("test@example.com");
        user.setRole(UserRole.ROLE_USER.name());
        return user;
    }

}
