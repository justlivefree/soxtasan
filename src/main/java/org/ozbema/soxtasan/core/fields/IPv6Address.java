package org.ozbema.soxtasan.core.fields;

import com.github.javafaker.Faker;
import org.ozbema.soxtasan.core.enums.OutputFormat;
import org.ozbema.soxtasan.core.fields.base.BaseField;
import org.ozbema.soxtasan.core.dto.FieldDTO;

public class IPv6Address extends BaseField {
    public IPv6Address(FieldDTO fieldDTO) {
        super(fieldDTO);
    }

    @Override
    public String sqlTableField() {
        return sqlTable("VARCHAR(50)");
    }

    @Override
    public String generate(Faker faker, OutputFormat format) {
        return stringFormater(faker.internet().ipV6Address(), format);
    }
}
