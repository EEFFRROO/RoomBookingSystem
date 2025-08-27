package eeffrroo.room_booking_system.repository;

import eeffrroo.room_booking_system.entity.Booking;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface BookingRepository extends JpaRepository<Booking, String> {
    List<Booking> findAllByRoom_IdOrderByStartTimeAsc(String roomId);

    @Query("""
        SELECT b FROM Booking b 
        WHERE b.room.id = :roomId 
        AND (:start BETWEEN b.startTime AND b.endTime
             OR b.startTime BETWEEN :start AND :end)
    """)
    List<Booking> findAllByIntervalAndRoomId(
            @Param("roomId") String roomId,
            @Param("start") LocalDateTime start,
            @Param("end") LocalDateTime end
    );
}
