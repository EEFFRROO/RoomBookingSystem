package eeffrroo.room_booking_system.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.Date;
import java.util.List;
import java.util.UUID;

@Entity
@Getter
public class Booking {
    @Id
    private final String id = UUID.randomUUID().toString();

    @Setter
    private Date startTime;

    @Setter
    private Date endTime;

    @Setter
    @ManyToMany
    @JoinTable(
            name = "booking_participants",
            joinColumns = @JoinColumn(name = "booking_id"),
            inverseJoinColumns = @JoinColumn(name = "user_id")
    )
    private List<User> participants;

    @Setter
    @ManyToOne
    @JoinColumn(name = "room_id")
    private Room room;

    @Setter
    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;

}
