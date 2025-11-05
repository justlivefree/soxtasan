package org.ozbema.soxtasan.core.fields;

import com.github.javafaker.Faker;
import org.ozbema.soxtasan.core.enums.OutputFormat;
import org.ozbema.soxtasan.core.fields.base.BaseField;
import org.ozbema.soxtasan.core.schema.Option;

public class NumberField extends BaseField {

    public NumberField(Option option) {
        super(option);
    }

    @Override
    public String sqlTableField() {
        return sqlTable("INT");
    }

    @Override
    public String generate(Faker faker, OutputFormat format) {
        return String.valueOf(faker.number().numberBetween(option.getRangeFrom(), option.getRangeTo()));
    }
}
