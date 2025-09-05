package eeffrroo.room_booking_system.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.Getter;
import lombok.Setter;

import java.util.UUID;

@Entity
@Getter
public class Room implements EntityContract {
    @Id
    private final String id = UUID.randomUUID().toString();

    @Setter
    private String name;

    @Setter
    private int capacity;

    @Setter
    private String location;
}
