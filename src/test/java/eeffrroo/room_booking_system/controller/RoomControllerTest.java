package eeffrroo.room_booking_system.controller;

import eeffrroo.room_booking_system.config.SecurityConfig;
import eeffrroo.room_booking_system.dto.BookingDTO;
import eeffrroo.room_booking_system.entity.Booking;
import eeffrroo.room_booking_system.entity.Room;
import eeffrroo.room_booking_system.entity.User;
import eeffrroo.room_booking_system.enums.UserRole;
import eeffrroo.room_booking_system.service.BookingService;
import eeffrroo.room_booking_system.service.JwtService;
import eeffrroo.room_booking_system.service.RoomService;
import org.junit.jupiter.api.Test;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.web.servlet.MockMvc;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

import static org.mockito.ArgumentMatchers.*;
import static org.mockito.BDDMockito.given;
import static org.mockito.Mockito.verify;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(RoomController.class)
class RoomControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private RoomService roomService;

    @MockitoBean
    private BookingService bookingService;

    @MockitoBean
    private ModelMapper modelMapper;

    @MockitoBean
    private JwtService jwtService;

    @MockitoBean
    private SecurityConfig securityConfig;

    @Test
    @WithMockUser
    void getRoomHistory_ShouldReturnListOfBookings_WhenValidRequest() throws Exception {
        String roomId = "room-1";
        List<Booking> bookings = List.of(createTestBooking(), createTestBooking2());

        given(bookingService.listByRoomId(roomId)).willReturn(bookings);
        given(modelMapper.map(any(Booking.class), eq(BookingDTO.class)))
                .willReturn(createTestBookingDTO())
                .willReturn(createTestBookingDTO2());

        mockMvc.perform(get("/api/rooms/{id}/bookings", roomId))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$").isArray())
                .andExpect(jsonPath("$.length()").value(2))
                .andExpect(jsonPath("$[0].id").value("booking-1"))
                .andExpect(jsonPath("$[1].id").value("booking-2"));

        verify(bookingService).listByRoomId(roomId);
    }

    @Test
    @WithMockUser
    void getRoomCalendar_ShouldReturnListOfBookings_WhenValidRequest() throws Exception {
        String roomId = "room-1";
        LocalDate date = LocalDate.now();
        List<Booking> bookings = List.of(createTestBooking());

        given(bookingService.listBookedByIntervalOfRoom(eq(roomId), any(LocalDateTime.class), any(LocalDateTime.class)))
                .willReturn(bookings);
        given(modelMapper.map(any(Booking.class), eq(BookingDTO.class)))
                .willReturn(createTestBookingDTO());

        mockMvc.perform(get("/api/rooms/{id}/calendar", roomId)
                        .param("date", date.toString()))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$").isArray())
                .andExpect(jsonPath("$.length()").value(1))
                .andExpect(jsonPath("$[0].id").value("booking-1"));

        verify(bookingService).listBookedByIntervalOfRoom(eq(roomId), any(LocalDateTime.class), any(LocalDateTime.class));
    }

    private Room createTestRoom() {
        Room room = new Room();
        room.setName("Test Room");
        room.setCapacity(4);
        room.setLocation("Test Location");
        return room;
    }

    private Room createTestRoom2() {
        Room room = new Room();
        room.setName("Test Room 2");
        room.setCapacity(6);
        room.setLocation("Test Location 2");
        return room;
    }

    private Booking createTestBooking() {
        Booking booking = new Booking();
        booking.setStartTime(LocalDateTime.now().plusHours(1));
        booking.setEndTime(LocalDateTime.now().plusHours(2));
        booking.setDescription("Test booking");

        Room room = createTestRoom();
        booking.setRoom(room);

        User user = new User();
        user.setUsername("testuser");
        user.setEmail("test@example.com");
        user.setRole(UserRole.ROLE_USER.name());
        booking.setUser(user);

        return booking;
    }

    private Booking createTestBooking2() {
        Booking booking = new Booking();
        booking.setStartTime(LocalDateTime.now().plusHours(3));
        booking.setEndTime(LocalDateTime.now().plusHours(4));
        booking.setDescription("Test booking 2");

        Room room = createTestRoom2();
        booking.setRoom(room);

        User user = new User();
        user.setUsername("testuser2");
        user.setEmail("test2@example.com");
        user.setRole(UserRole.ROLE_USER.name());
        booking.setUser(user);

        return booking;
    }

    private BookingDTO createTestBookingDTO() {
        BookingDTO dto = new BookingDTO();
        dto.setId("booking-1");
        dto.setStartDate(LocalDateTime.now().plusHours(1));
        dto.setEndDate(LocalDateTime.now().plusHours(2));
        return dto;
    }

    private BookingDTO createTestBookingDTO2() {
        BookingDTO dto = new BookingDTO();
        dto.setId("booking-2");
        dto.setStartDate(LocalDateTime.now().plusHours(3));
        dto.setEndDate(LocalDateTime.now().plusHours(4));
        return dto;
    }
}