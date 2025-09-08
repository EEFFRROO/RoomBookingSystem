package eeffrroo.room_booking_system.service;

import eeffrroo.room_booking_system.entity.Booking;
import org.springframework.web.multipart.MultipartFile;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

public interface BookingService {
    List<Booking> listByRoomId(String roomId);

    Booking create(
            String roomId,
            String userId,
            LocalDateTime startDate,
            LocalDateTime endDate,
            List<String> participantsIds
    );

    List<Booking> listBookedByIntervalOfRoom(String roomId, LocalDateTime startDate, LocalDateTime endDate);

    void cancel(String bookingId);

    Booking addDescriptionAndFiles(String id, String description, List<MultipartFile> files);

    Optional<Booking> findById(String bookingId);
}
