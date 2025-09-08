package eeffrroo.room_booking_system.service.impl;

import eeffrroo.room_booking_system.entity.EntityContract;
import eeffrroo.room_booking_system.entity.FileInfo;
import eeffrroo.room_booking_system.exception.FileSavingException;
import eeffrroo.room_booking_system.repository.FileInfoRepository;
import eeffrroo.room_booking_system.service.FileInfoService;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class SimpleFileInfoService implements FileInfoService {

    private final String filesDir = "/files/";
    private final FileInfoRepository fileInfoRepository;

    public SimpleFileInfoService(FileInfoRepository fileInfoRepository) {
        this.fileInfoRepository = fileInfoRepository;
    }

    @Override
    public Optional<FileInfo> findById(String id) {
        return fileInfoRepository.findById(id);
    }

    @Override
    public FileInfo save(MultipartFile file, EntityContract entity) {
        try {
            Files.createDirectories(Path.of(filesDir));
            String filename = file.getName();
            String filepath = filesDir + UUID.randomUUID() + file.getName();
            Path path = Files.createFile(Path.of(filepath));
            byte[] content = file.getBytes();
            Files.write(path, content);
            FileInfo fileInfo = new FileInfo(
                    filename,
                    filepath,
                    file.getSize(),
                    file.getContentType(),
                    entity.getId(),
                    entity.getClass().getSimpleName()
            );

            fileInfoRepository.save(fileInfo);

            return fileInfo;
        } catch (IOException e) {
            throw new FileSavingException();
        }
    }

    @Override
    public List<FileInfo> listByEntity(EntityContract entity) {
        return fileInfoRepository.findByEntityTypeAndEntityId(entity.getClass().getSimpleName(), entity.getId());
    }
}
