package eeffrroo.room_booking_system.service.impl;

import eeffrroo.room_booking_system.entity.Room;
import eeffrroo.room_booking_system.repository.BookingRepository;
import eeffrroo.room_booking_system.repository.RoomRepository;
import eeffrroo.room_booking_system.service.RoomService;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class RoomServiceImpl implements RoomService {
    private final RoomRepository roomRepository;

    public RoomServiceImpl(RoomRepository roomRepository) {
        this.roomRepository = roomRepository;
    }

    @Override
    @Cacheable("listAvailableRooms")
    public List<Room> listAvailable() {
        return roomRepository.listAvailableByTime(LocalDateTime.now());
    }

    @Override
    public Room create(String name, int capacity, String location) {
        Room room = new Room();
        room.setName(name);
        room.setCapacity(capacity);
        room.setLocation(location);

        return roomRepository.save(room);
    }
}
