package eeffrroo.room_booking_system.service;

import eeffrroo.room_booking_system.entity.Booking;
import eeffrroo.room_booking_system.entity.Room;
import eeffrroo.room_booking_system.entity.User;
import eeffrroo.room_booking_system.exception.RoomCapacityException;
import eeffrroo.room_booking_system.exception.RoomNotFoundException;
import eeffrroo.room_booking_system.exception.UserNotFoundException;
import eeffrroo.room_booking_system.repository.BookingRepository;
import eeffrroo.room_booking_system.repository.RoomRepository;
import eeffrroo.room_booking_system.repository.UserRepository;
import eeffrroo.room_booking_system.service.impl.BookingServiceImpl;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyList;
import static org.mockito.Mockito.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@ExtendWith(MockitoExtension.class)
public class BookingServiceTest {

    @Mock
    BookingRepository bookingRepository;

    @Mock
    RoomRepository roomRepository;

    @Mock
    UserRepository userRepository;

    @InjectMocks
    BookingServiceImpl service;

    private User firstUser;
    private User secondUser;
    private Room room;

    @BeforeEach
    void setUp() {
        firstUser = new User();
        secondUser = new User();
        room = new Room();
        room.setCapacity(1);
    }

    @Test
    void create_return_booking() {
        when(userRepository.findById(firstUser.getId())).thenReturn(Optional.of(firstUser));
        when(roomRepository.findById(room.getId())).thenReturn(Optional.of(room));
        when(userRepository.findAllById(anyList())).thenReturn(List.of(secondUser));
        when(bookingRepository.save(any())).thenAnswer(inv -> inv.getArgument(0));
        assertDoesNotThrow(() -> {
            Booking booking = service.create(
                    room.getId(),
                    firstUser.getId(),
                    LocalDateTime.now(),
                    LocalDateTime.now(),
                    List.of(secondUser.getId())
            );
            assertInstanceOf(Booking.class, booking);
        });
    }

    @Test
    void create_throwsRoomNotFound_whenRoomIdInvalid() {
        when(roomRepository.findById("invalid-room")).thenReturn(Optional.empty());
        assertThrows(RoomNotFoundException.class, () ->
            service.create(
                    "invalid-room",
                    firstUser.getId(),
                    LocalDateTime.now(),
                    LocalDateTime.now(),
                    List.of(secondUser.getId())
            )
        );
    }

    @Test
    void create_throwsUserNotFound_whenUserIdInvalid() {
        when(roomRepository.findById(room.getId())).thenReturn(Optional.of(room));
        when(userRepository.findById("invalid-user")).thenReturn(Optional.empty());
        assertThrows(UserNotFoundException.class, () ->
            service.create(
                    room.getId(),
                    "invalid-user",
                    LocalDateTime.now(),
                    LocalDateTime.now(),
                    List.of(secondUser.getId())
            )
        );
    }

    @Test
    void create_throwsRoomCapacity_whenCapacityGreaterThanParticipants() {
        room.setCapacity(1);
        when(roomRepository.findById(room.getId())).thenReturn(Optional.of(room));
        when(userRepository.findById(firstUser.getId())).thenReturn(Optional.of(firstUser));
        when(userRepository.findAllById(anyList())).thenReturn(List.of(firstUser, secondUser));
        assertThrows(RoomCapacityException.class, () ->
            service.create(
                    room.getId(),
                    firstUser.getId(),
                    LocalDateTime.now(),
                    LocalDateTime.now(),
                    List.of(secondUser.getId())
            )
        );
    }

    @Test
    void test_listByRoomId() {
        service.listByRoomId(room.getId());
        verify(bookingRepository, times(1)).findAllByRoom_IdOrderByStartTimeAsc(room.getId());
    }

    @Test
    void test_listBookedByIntervalOfRoom() {
        service.listBookedByIntervalOfRoom(room.getId(), LocalDateTime.now(), LocalDateTime.now());
        verify(bookingRepository, times(1)).findAllByIntervalAndRoomId(any(), any(), any());
    }

    @Test
    void test_cancel() {
        service.cancel("1");
        verify(bookingRepository, times(1)).deleteById("1");
    }
}
