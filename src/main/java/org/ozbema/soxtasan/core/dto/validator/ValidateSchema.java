package org.ozbema.soxtasan.core.dto.validator;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;

import java.lang.annotation.*;

@Documented
@Constraint(validatedBy = ValidatorSchema.class)
@Target({ElementType.TYPE})
@Retention(RetentionPolicy.RUNTIME)
public @interface ValidateSchema {
    String message() default "Invalid schema";

    Class<?>[] groups() default {};

    Class<? extends Payload>[] payload() default {};
}
