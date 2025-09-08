package eeffrroo.room_booking_system.service;

import eeffrroo.room_booking_system.entity.EntityContract;
import eeffrroo.room_booking_system.entity.FileInfo;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;
import java.util.Optional;

public interface FileInfoService {
    Optional<FileInfo> findById(String id);
    FileInfo save(MultipartFile file, EntityContract entity);
    List<FileInfo> listByEntity(EntityContract entity);
}
