package eeffrroo.room_booking_system.listener;

import eeffrroo.room_booking_system.event.BookingCreatedEvent;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

@Component
@Slf4j
public class BookingEventListener {

    @EventListener
    public void handleBookingCreated(BookingCreatedEvent bookingCreatedEvent) {
        bookingCreatedEvent.getBooking().getParticipants().forEach(participant -> {
//            mailSender.sendEmail(
//                    participant.getEmail(),
//                    "Вас позвали в переговорку"
//            );
        });
        log.info("Booking created, id = '{}'", bookingCreatedEvent.getBooking().getId());
    }
}
