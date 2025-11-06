package org.ozbema.soxtasan.core.dto.validator;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;
import org.ozbema.soxtasan.core.dto.SchemaDTO;
import org.ozbema.soxtasan.core.enums.OutputFormat;

public class ValidatorSchema implements ConstraintValidator<ValidateSchema, SchemaDTO> {

    @Override
    public boolean isValid(SchemaDTO value, ConstraintValidatorContext context) {
        boolean isValid = true;
        if (value.getCount() == null && !value.getSingleResponse()) {
            context.buildConstraintViolationWithTemplate("Count is null");
            isValid = false;
        }
        if (value.getTableName() == null && value.getFormat() == OutputFormat.SQL) {
            context.buildConstraintViolationWithTemplate("Table name is null");
            isValid = false;
        }
        return isValid;
    }
}
