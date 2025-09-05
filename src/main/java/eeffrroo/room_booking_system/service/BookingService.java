package eeffrroo.room_booking_system.service;

import eeffrroo.room_booking_system.entity.Booking;

import java.io.File;
import java.time.LocalDateTime;
import java.util.List;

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

    Booking addDescriptionAndFiles(Booking booking, String description, List<File> files);
}
