package org.ozbema.soxtasan.core.fields;

import com.github.javafaker.Faker;
import org.ozbema.soxtasan.core.enums.OutputFormat;
import org.ozbema.soxtasan.core.exceptions.SchemaError;
import org.ozbema.soxtasan.core.fields.base.BaseField;
import org.ozbema.soxtasan.core.dto.FieldDTO;

public class IntegerNumberField extends BaseField {

    public IntegerNumberField(FieldDTO fieldDTO) {
        super(fieldDTO);
    }

    @Override
    public String sqlTableField() {
        return sqlTable("INT");
    }

    @Override
    public String generate(Faker faker, OutputFormat format) {
        double rangeFrom = fieldOption.getRangeFrom();
        double rangeTo = fieldOption.getRangeTo();
        if (Integer.MIN_VALUE < rangeFrom && rangeFrom < Integer.MAX_VALUE ||
            Integer.MIN_VALUE < rangeTo && rangeTo < Integer.MAX_VALUE) {
            throw new SchemaError("Out of range");
        }
        if (rangeTo < rangeFrom) {
            throw new SchemaError("Invalid range");
        }
        return String.valueOf(random.nextInt(
                (int) fieldOption.getRangeFrom(),
                (int) fieldOption.getRangeTo()
        ));
    }
}
