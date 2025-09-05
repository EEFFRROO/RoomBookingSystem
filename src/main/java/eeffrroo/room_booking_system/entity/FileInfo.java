package eeffrroo.room_booking_system.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Getter
public class FileInfo {
    @Id
    private String id = UUID.randomUUID().toString();
    @Setter
    private String name;
    @Setter
    private String path;
    @Setter
    private Long size;
    @Setter
    private String type;
    @Setter
    private String entityId;
    @Setter
    private String entityType;
    @Setter
    private LocalDateTime created = LocalDateTime.now();

    public FileInfo() {}
    public FileInfo(String name, String path, Long size, String type, String entityId, String entityType) {
        this.name = name;
        this.path = path;
        this.size = size;
        this.type = type;
        this.entityId = entityId;
        this.entityType = entityType;
    }
}