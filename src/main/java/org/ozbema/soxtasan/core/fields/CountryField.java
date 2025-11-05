package org.ozbema.soxtasan.core.fields;

import com.github.javafaker.Faker;
import org.ozbema.soxtasan.core.enums.OutputFormat;
import org.ozbema.soxtasan.core.fields.base.BaseField;
import org.ozbema.soxtasan.core.schema.Option;

public class CountryField extends BaseField {

    public CountryField(Option option) {
        super(option);
    }

    @Override
    public String sqlTableField() {
        return sqlTable("VARCHAR(50)");
    }

    @Override
    public String generate(Faker faker, OutputFormat format) {
        return stringFormater(faker.address().country(), format);
    }
}
