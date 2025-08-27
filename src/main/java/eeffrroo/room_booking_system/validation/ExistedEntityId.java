package eeffrroo.room_booking_system.validation;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;
import org.springframework.data.jpa.repository.JpaRepository;

import java.lang.annotation.*;

@Target({ElementType.FIELD})
@Retention(RetentionPolicy.RUNTIME)
@Documented
@Constraint(validatedBy = ExistedEntityIdValidator.class)
public @interface ExistedEntityId {
    String message() default "Сущность не найдена";
    Class<?>[] groups() default {};
    Class<? extends Payload>[] payload() default {};

    Class<? extends JpaRepository<?, String>> repositoryClass();
}
