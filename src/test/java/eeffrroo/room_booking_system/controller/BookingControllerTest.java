package eeffrroo.room_booking_system.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import eeffrroo.room_booking_system.config.BookingConfig;
import eeffrroo.room_booking_system.config.SecurityConfig;
import eeffrroo.room_booking_system.dto.request.CreateBookingRequest;
import eeffrroo.room_booking_system.dto.response.BookingResponse;
import eeffrroo.room_booking_system.entity.Booking;
import eeffrroo.room_booking_system.entity.Room;
import eeffrroo.room_booking_system.entity.User;
import eeffrroo.room_booking_system.enums.UserRole;
import eeffrroo.room_booking_system.exception.BookingNotFoundException;
import eeffrroo.room_booking_system.repository.RoomRepository;
import eeffrroo.room_booking_system.repository.UserRepository;
import eeffrroo.room_booking_system.service.BookingService;
import eeffrroo.room_booking_system.service.JwtService;
import eeffrroo.room_booking_system.service.RoomService;
import org.junit.jupiter.api.Test;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.context.annotation.Import;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.http.MediaType;
import org.springframework.mock.web.MockMultipartFile;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.web.servlet.MockMvc;

import java.time.Duration;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.Arrays;
import java.util.Optional;

import static org.mockito.ArgumentMatchers.*;
import static org.mockito.BDDMockito.given;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(BookingController.class)
@Import(SecurityConfig.class)
class BookingControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private BookingService bookingService;

    @MockitoBean
    private ModelMapper modelMapper;

    @MockitoBean
    private JwtService jwtService;

    @MockitoBean
    private RoomService roomService;

    @MockitoBean
    private RoomRepository roomRepository;

    @MockitoBean
    private UserRepository userRepository;

    @Autowired
    private ObjectMapper objectMapper;

    @MockitoBean
    private BookingConfig bookingConfig;

    @Test
    @WithMockUser
    void createBooking_ShouldReturnBookingResponse_WhenValidRequest() throws Exception {
        given(roomRepository.existsById(anyString())).willReturn(true);
        given(userRepository.existsById(anyString())).willReturn(true);
        when(bookingConfig.getMaxDuration()).thenReturn(Duration.ofHours(4));
        when(bookingConfig.getWorkStart()).thenReturn(LocalTime.of(8, 0));
        when(bookingConfig.getWorkEnd()).thenReturn(LocalTime.of(20, 0));

        CreateBookingRequest request = new CreateBookingRequest();
        request.setRoomId("room-1");
        request.setUserId("user-1");
        request.setStartDate(LocalDateTime.now().plusHours(1));
        request.setEndDate(LocalDateTime.now().plusHours(2));
        request.setParticipantsIds(Arrays.asList("user-2", "user-3"));

        Booking booking = createTestBooking();
        BookingResponse response = createTestBookingResponse();

        given(bookingService.create(anyString(), anyString(), any(LocalDateTime.class),
                any(LocalDateTime.class), anyList())).willReturn(booking);
        given(modelMapper.map(booking, BookingResponse.class)).willReturn(response);

        mockMvc.perform(post("/api/bookings")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value("booking-1"))
                .andExpect(jsonPath("$.startDate").exists())
                .andExpect(jsonPath("$.endDate").exists());

        verify(bookingService).create(eq("room-1"), eq("user-1"),
                any(LocalDateTime.class), any(LocalDateTime.class), anyList());
    }

    @Test
    @WithMockUser
    void createBooking_ShouldReturnBadRequest_WhenInvalidRequest() throws Exception {
        CreateBookingRequest request = new CreateBookingRequest();

        mockMvc.perform(post("/api/bookings")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isBadRequest());
    }

    @Test
    @WithMockUser(roles = "ADMIN")
    void cancelBooking_ShouldReturnOk_WhenAdminUser() throws Exception {
        Booking booking = createTestBooking();
        String bookingId = booking.getId();
        given(bookingService.findById(bookingId)).willReturn(Optional.of(booking));

        mockMvc.perform(patch("/api/bookings/{booking}/cancel", bookingId))
                .andExpect(status().isOk());

        verify(bookingService).cancel(bookingId);
    }

    @Test
    @WithMockUser
    void cancelBooking_ShouldReturnForbidden_WhenNotAdmin() throws Exception {
        String bookingId = "booking-1";

        mockMvc.perform(patch("/api/bookings/{booking}/cancel", bookingId))
                .andExpect(status().isForbidden());
    }

    @Test
    @WithMockUser
    void addDescription_ShouldReturnBookingResponse_WhenValidRequest() throws Exception {
        String bookingId = "booking-1";
        String description = "Test description";

        MockMultipartFile file1 = new MockMultipartFile(
                "files", "test1.txt", "text/plain", "Test content 1".getBytes());
        MockMultipartFile file2 = new MockMultipartFile(
                "files", "test2.txt", "text/plain", "Test content 2".getBytes());

        Booking booking = createTestBooking();
        BookingResponse response = createTestBookingResponse();

        given(bookingService.addDescriptionAndFiles(eq(bookingId), eq(description), any()))
                .willReturn(booking);
        given(modelMapper.map(booking, BookingResponse.class)).willReturn(response);

        mockMvc.perform(multipart("/api/bookings/{id}/addDescription", bookingId)
                        .file(file1)
                        .file(file2)
                        .param("description", description))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value("booking-1"));

        verify(bookingService).addDescriptionAndFiles(eq(bookingId), eq(description), any());
    }

    @Test
    @WithMockUser
    void addDescription_ShouldReturnOk_WhenNoFiles() throws Exception {
        String bookingId = "booking-1";
        String description = "Test description without files";

        Booking booking = createTestBooking();
        BookingResponse response = createTestBookingResponse();

        given(bookingService.addDescriptionAndFiles(eq(bookingId), eq(description), any()))
                .willReturn(booking);
        given(modelMapper.map(booking, BookingResponse.class)).willReturn(response);

        mockMvc.perform(multipart("/api/bookings/{id}/addDescription", bookingId)
                        .param("description", description))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value("booking-1"));

        verify(bookingService).addDescriptionAndFiles(eq(bookingId), eq(description), any());
    }

    @Test
    @WithMockUser
    void addDescription_ShouldReturnNotFound_WhenBookingNotFound() throws Exception {
        String bookingId = "non-existent-booking";
        String description = "Test description";

        given(bookingService.addDescriptionAndFiles(anyString(), anyString(), any()))
                .willThrow(new BookingNotFoundException(bookingId));

        mockMvc.perform(multipart("/api/bookings/{id}/addDescription", bookingId)
                        .param("description", description))
                .andExpect(status().isNotFound());
    }

    private Booking createTestBooking() {
        Booking booking = new Booking();
        booking.setStartTime(LocalDateTime.now().plusHours(1));
        booking.setEndTime(LocalDateTime.now().plusHours(2));
        booking.setDescription("Test booking");

        Room room = new Room();
        room.setName("Test Room");
        room.setCapacity(4);
        room.setLocation("Test Location");
        booking.setRoom(room);

        User user = new User();
        user.setUsername("testuser");
        user.setEmail("test@example.com");
        user.setRole(UserRole.ROLE_USER.name());
        booking.setUser(user);

        return booking;
    }

    private BookingResponse createTestBookingResponse() {
        BookingResponse response = new BookingResponse();
        response.setId("booking-1");
        response.setStartDate(LocalDateTime.now().plusHours(1));
        response.setEndDate(LocalDateTime.now().plusHours(2));
        return response;
    }
}
