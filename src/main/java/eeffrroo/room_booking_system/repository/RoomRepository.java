package eeffrroo.room_booking_system.repository;

import eeffrroo.room_booking_system.entity.Room;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface RoomRepository extends JpaRepository<Room, String> {
    @Query("""
        SELECT r FROM Room r
        WHERE r.id not in (
            SELECT DISTINCT b.room.id FROM Booking b 
            WHERE (:time BETWEEN b.startTime AND b.endTime)
        )
    """)
    List<Room> listAvailableByTime(@Param("time") LocalDateTime time);
}
