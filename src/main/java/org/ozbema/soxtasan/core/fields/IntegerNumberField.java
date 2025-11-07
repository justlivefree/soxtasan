package org.ozbema.soxtasan.core.fields;

import com.github.javafaker.Faker;
import org.ozbema.soxtasan.core.dto.FieldDTO;
import org.ozbema.soxtasan.core.enums.OutputFormat;
import org.ozbema.soxtasan.core.exceptions.SchemaError;
import org.ozbema.soxtasan.core.fields.base.BaseField;

public class IntegerNumberField extends BaseField {

    public IntegerNumberField(FieldDTO fieldDTO) {
        super(fieldDTO);
        double rangeFrom = fieldOption.getRangeFrom();
        double rangeTo = fieldOption.getRangeTo();
        if (rangeFrom > Integer.MAX_VALUE || rangeTo > Integer.MAX_VALUE) {
            throw new SchemaError("Out of range");
        }
        if (rangeTo < rangeFrom) {
            throw new SchemaError("Invalid range");
        }
    }

    @Override
    public String sqlTableField() {
        return sqlTable("INT");
    }

    @Override
    public String generate(Faker faker, OutputFormat format) {
        return String.valueOf(random.nextInt(
                (int) fieldOption.getRangeFrom(),
                (int) fieldOption.getRangeTo()
        ));
    }
}
