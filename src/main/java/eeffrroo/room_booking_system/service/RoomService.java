package eeffrroo.room_booking_system.service;

import eeffrroo.room_booking_system.entity.Room;

import java.util.List;

public interface RoomService {

    List<Room> listAvailable();
    Room create(String name, int capacity, String location);
}
