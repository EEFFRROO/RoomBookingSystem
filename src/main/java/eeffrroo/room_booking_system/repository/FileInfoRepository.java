package eeffrroo.room_booking_system.repository;

import eeffrroo.room_booking_system.entity.FileInfo;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface FileInfoRepository extends JpaRepository<FileInfo, String> {
    List<FileInfo> findByEntityTypeAndEntityId(String entityType, String entityId);
}
