package org.ozbema.soxtasan.core.fields;

import com.github.javafaker.Faker;
import org.ozbema.soxtasan.core.enums.OutputFormat;
import org.ozbema.soxtasan.core.fields.base.BaseField;
import org.ozbema.soxtasan.core.schema.Option;
import lombok.Getter;

@Getter
public class PhoneNumberField extends BaseField {

    public PhoneNumberField(Option option) {
        super(option);
    }

    public String sqlTableField() {
        return sqlTable("VARCHAR(50)");
    }


    public String generate(Faker faker, OutputFormat format) {
        return stringFormater(faker.phoneNumber().cellPhone(), format);
    }
}
