package io.marutsuki.api.middleware.constraints;

import io.marutsuki.api.middleware.validators.FileExtensionValidator;
import jakarta.validation.Constraint;

import java.lang.annotation.*;

@Documented
@Constraint(validatedBy = FileExtensionValidator.class)
@Target({ ElementType.FIELD, ElementType.PARAMETER })
@Retention(RetentionPolicy.RUNTIME)
public @interface FileExtensionConstraint {
    String message() default "Invalid file extension";
    String value();
}
