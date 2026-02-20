package io.marutsuki.api.middleware.validators;

import io.marutsuki.api.middleware.constraints.FileExtensionConstraint;
import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;
import org.jboss.resteasy.reactive.multipart.FileUpload;

public final class FileExtensionValidator implements ConstraintValidator<FileExtensionConstraint, FileUpload> {
    private String extension;

    @Override
    public void initialize(FileExtensionConstraint constraintAnnotation) {
        extension = constraintAnnotation.value();
    }

    @Override
    public boolean isValid(FileUpload value, ConstraintValidatorContext context) {
        if (value == null) return true;
        return value.fileName().endsWith(".".concat(extension));
    }
}
