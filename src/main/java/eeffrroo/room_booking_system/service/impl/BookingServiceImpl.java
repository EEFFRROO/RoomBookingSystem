package eeffrroo.room_booking_system.service.impl;

import eeffrroo.room_booking_system.entity.Booking;
import eeffrroo.room_booking_system.entity.FileInfo;
import eeffrroo.room_booking_system.entity.Room;
import eeffrroo.room_booking_system.entity.User;
import eeffrroo.room_booking_system.event.BookingCreatedEvent;
import eeffrroo.room_booking_system.exception.BookingNotFoundException;
import eeffrroo.room_booking_system.exception.RoomCapacityException;
import eeffrroo.room_booking_system.exception.RoomNotFoundException;
import eeffrroo.room_booking_system.exception.UserNotFoundException;
import eeffrroo.room_booking_system.repository.BookingRepository;
import eeffrroo.room_booking_system.repository.RoomRepository;
import eeffrroo.room_booking_system.repository.UserRepository;
import eeffrroo.room_booking_system.service.BookingService;
import eeffrroo.room_booking_system.service.FileInfoService;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class BookingServiceImpl implements BookingService {
    private final BookingRepository bookingRepository;
    private final RoomRepository roomRepository;
    private final UserRepository userRepository;
    private final ApplicationEventPublisher eventPublisher;
    private final FileInfoService fileInfoService;

    public BookingServiceImpl(
            BookingRepository bookingRepository,
            RoomRepository roomRepository,
            UserRepository userRepository,
            ApplicationEventPublisher eventPublisher,
            FileInfoService fileInfoService
    ) {
        this.bookingRepository = bookingRepository;
        this.roomRepository = roomRepository;
        this.userRepository = userRepository;
        this.eventPublisher = eventPublisher;
        this.fileInfoService = fileInfoService;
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

        if (room.getCapacity() < participants.size()) {
            throw new RoomCapacityException(room.getCapacity());
        }

        Booking booking = new Booking();
        booking.setRoom(room);
        booking.setUser(user);
        booking.setStartTime(startDate);
        booking.setEndTime(endDate);
        booking.setParticipants(participants);

        bookingRepository.save(booking);
        eventPublisher.publishEvent(new BookingCreatedEvent(this, booking));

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

    @Override
    public Booking addDescriptionAndFiles(String id, String description, List<MultipartFile> files) {
        Booking booking = bookingRepository.findById(id).orElseThrow(() -> new BookingNotFoundException(id));
        booking.setDescription(description);
        List<FileInfo> fileInfos = files.stream().map(file ->
            fileInfoService.save(file, booking)
        ).collect(Collectors.toList());
        booking.setFiles(fileInfos);

        return bookingRepository.save(booking);
    }

    @Override
    public Optional<Booking> findById(String bookingId) {
        return bookingRepository.findById(bookingId);
    }
}
