package eeffrroo.room_booking_system.entity;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import lombok.Getter;
import lombok.Setter;

import java.util.List;
import java.util.UUID;

@Entity
@Getter
public class User {
    @Id
    private final String id = UUID.randomUUID().toString();

    @Setter
    private String username;

    @Setter
    private String email;

    @Setter
    private String password;

    @Setter
    private String role;

    @Setter
    @OneToMany(mappedBy = "user", cascade = CascadeType.ALL)
    private List<Booking> bookings;

    public User(String username, String email, String password, String role, List<Booking> bookings) {
        this.username = username;
        this.email = email;
        this.password = password;
        this.role = role;
        this.bookings = bookings;
    }

    public User() {
    }
}
