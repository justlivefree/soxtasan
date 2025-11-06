package org.ozbema.soxtasan.core.fields;

import com.github.javafaker.Faker;
import org.ozbema.soxtasan.core.dto.FieldDTO;
import org.ozbema.soxtasan.core.enums.OutputFormat;
import org.ozbema.soxtasan.core.fields.base.BaseField;

public class DoubleNumberField extends BaseField {

    public DoubleNumberField(FieldDTO fieldDTO) {
        super(fieldDTO);
    }

    @Override
    public String sqlTableField() {
        return sqlTable("DOUBLE");
    }

    @Override
    public String generate(Faker faker, OutputFormat format) {
        return String.valueOf(random.nextDouble(
                fieldOption.getRangeFrom(),
                fieldOption.getRangeTo())
        );
    }
}
