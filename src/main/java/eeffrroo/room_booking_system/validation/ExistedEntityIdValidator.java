package eeffrroo.room_booking_system.validation;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationContext;
import org.springframework.data.jpa.repository.JpaRepository;

public class ExistedEntityIdValidator implements ConstraintValidator<ExistedEntityId, String> {
    private Class<? extends JpaRepository<?, String>> repositoryClass;

    @Autowired
    private ApplicationContext applicationContext;

    @Override
    public void initialize(ExistedEntityId constraintAnnotation) {
        this.repositoryClass = constraintAnnotation.repositoryClass();
    }

    @Override
    public boolean isValid(String entityId, ConstraintValidatorContext context) {
        if (entityId == null) {
            return true;
        }
        try {
            JpaRepository<?, String> repository = applicationContext.getBean(repositoryClass);
            return repository.existsById(entityId);
        } catch (Exception e) {
            return false;
        }
    }
}
