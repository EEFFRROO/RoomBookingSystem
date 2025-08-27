package eeffrroo.room_booking_system.validation;

import eeffrroo.room_booking_system.config.BookingConfig;
import eeffrroo.room_booking_system.service.BookingService;
import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;
import org.springframework.beans.factory.annotation.Autowired;

import java.lang.reflect.Field;
import java.time.Duration;
import java.time.LocalDateTime;

public class ValidBookingTimeValidator implements ConstraintValidator<ValidBookingTime, Object> {
    private String startDateField;
    private String endDateField;
    private String roomIdField;

    @Autowired
    private BookingConfig bookingConfig;

    @Autowired
    private BookingService bookingService;

    @Override
    public void initialize(ValidBookingTime constraintAnnotation) {
        this.startDateField = constraintAnnotation.startDateField();
        this.endDateField = constraintAnnotation.endDateField();
        this.roomIdField = constraintAnnotation.roomIdField();
    }

    @Override
    public boolean isValid(Object value, ConstraintValidatorContext context) {
        try {
            Field startField = value.getClass().getDeclaredField(startDateField);
            Field endField = value.getClass().getDeclaredField(endDateField);
            Field roomField = value.getClass().getDeclaredField(roomIdField);

            startField.setAccessible(true);
            endField.setAccessible(true);
            roomField.setAccessible(true);

            Object startDateObj = startField.get(value);
            Object endDateObj = endField.get(value);
            String roomId = roomField.get(value).toString();

            if (startDateObj == null || endDateObj == null) {
                return true;
            }

            if (startDateObj instanceof LocalDateTime startDate && endDateObj instanceof LocalDateTime endDate) {
                Duration duration = Duration.between(startDate, endDate);

                String message;
                if (endDate.isBefore(startDate)) {
                    message = "Дата начала не может быть больше даты окончания";
                } else if (duration.toMillis() > bookingConfig.getMaxDuration().toMillis()) {
                    message = "Время бронирования не может превышать " + bookingConfig.getMaxDuration().toHours() + " ч";
                } else if (startDate.toLocalTime().isBefore(bookingConfig.getWorkStart())) {
                    message = "Время начала бронирования должно быть после " + bookingConfig.getWorkStart();
                } else if (endDate.toLocalTime().isAfter(bookingConfig.getWorkEnd())) {
                    message = "Время окончания бронирования должно быть до " + bookingConfig.getWorkEnd();
                } else if (!bookingService.listBookedByIntervalOfRoom(roomId, startDate, endDate).isEmpty()) {
                    message = "В данный интервал комната уже занята";
                } else {
                    return true;
                }
                context.disableDefaultConstraintViolation();
                context.buildConstraintViolationWithTemplate(
                        message
                ).addConstraintViolation();
            }

            return false;
        } catch (Exception e) {
            return false;
        }
    }
}
