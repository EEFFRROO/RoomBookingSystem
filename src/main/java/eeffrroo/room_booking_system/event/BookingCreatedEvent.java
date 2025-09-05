package eeffrroo.room_booking_system.event;

import eeffrroo.room_booking_system.entity.Booking;
import lombok.Getter;
import lombok.Setter;
import org.springframework.context.ApplicationEvent;


@Getter
@Setter
public class BookingCreatedEvent extends ApplicationEvent {
    private Booking booking;

    public BookingCreatedEvent(Object source, Booking booking) {
        super(source);
        this.booking = booking;
    }
}
