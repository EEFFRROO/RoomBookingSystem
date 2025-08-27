package eeffrroo.room_booking_system.config;

import lombok.Getter;
import lombok.Setter;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

import java.time.Duration;
import java.time.LocalTime;

@ConfigurationProperties(prefix = "booking")
@Getter
@Setter
@Component
public class BookingConfig {
    private Duration maxDuration;
    private LocalTime workStart;
    private LocalTime workEnd;
}
