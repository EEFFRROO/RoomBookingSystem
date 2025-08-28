package eeffrroo.room_booking_system.service.impl;

import eeffrroo.room_booking_system.entity.Booking;
import eeffrroo.room_booking_system.entity.Room;
import eeffrroo.room_booking_system.entity.User;
import eeffrroo.room_booking_system.exception.RoomNotFoundException;
import eeffrroo.room_booking_system.exception.UserNotFoundException;
import eeffrroo.room_booking_system.repository.BookingRepository;
import eeffrroo.room_booking_system.repository.RoomRepository;
import eeffrroo.room_booking_system.repository.UserRepository;
import eeffrroo.room_booking_system.service.BookingService;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class BookingServiceImpl implements BookingService {
    private final BookingRepository bookingRepository;
    private final RoomRepository roomRepository;
    private final UserRepository userRepository;

    public BookingServiceImpl(BookingRepository bookingRepository, RoomRepository roomRepository, UserRepository userRepository) {
        this.bookingRepository = bookingRepository;
        this.roomRepository = roomRepository;
        this.userRepository = userRepository;
    }

    @Override
    public List<Booking> listByRoomId(String roomId) {
        return bookingRepository.findAllByRoom_IdOrderByStartTimeAsc(roomId);
    }

    @Override
    public Booking create(String roomId, String userId, LocalDateTime startDate, LocalDateTime endDate, List<String> participantsIds) {
        Room room = roomRepository.findById(roomId).orElseThrow(() -> new RoomNotFoundException(roomId));
        User user = userRepository.findById(userId).orElseThrow(() -> new UserNotFoundException(userId));
        List<User> participants = userRepository.findAllById(participantsIds);

        Booking booking = new Booking();
        booking.setRoom(room);
        booking.setUser(user);
        booking.setStartTime(startDate);
        booking.setEndTime(endDate);
        booking.setParticipants(participants);

        bookingRepository.save(booking);

        return booking;
    }

    @Override
    public List<Booking> listBookedByIntervalOfRoom(String roomId, LocalDateTime startDate, LocalDateTime endDate) {
        return bookingRepository.findAllByIntervalAndRoomId(roomId, startDate, endDate);
    }

    @Override
    public void cancel(String bookingId) {
        bookingRepository.deleteById(bookingId);
    }
}
