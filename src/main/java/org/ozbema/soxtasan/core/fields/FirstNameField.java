package org.ozbema.soxtasan.core.fields;

import com.github.javafaker.Faker;
import org.ozbema.soxtasan.core.enums.OutputFormat;
import org.ozbema.soxtasan.core.fields.base.BaseField;
import org.ozbema.soxtasan.core.schema.Option;

public class FirstNameField extends BaseField {
    public FirstNameField(Option option) {
        super(option);
    }

    @Override
    public String sqlTableField() {
        return sqlTable("VARCHAR(50)");
    }

    @Override
    public String generate(Faker faker, OutputFormat format) {
        return stringFormater(faker.name().firstName(), format);
    }
}
