package org.ozbema.soxtasan.core.fields;

import com.github.javafaker.Faker;
import org.ozbema.soxtasan.core.enums.OutputFormat;
import org.ozbema.soxtasan.core.fields.base.BaseField;
import org.ozbema.soxtasan.core.dto.FieldDTO;

import java.util.UUID;

public class GUIDField extends BaseField {
    public GUIDField(FieldDTO fieldDTO) {
        super(fieldDTO);
    }

    @Override
    public String sqlTableField() {
        return sqlTable("UUID");
    }

    @Override
    public String generate(Faker faker, OutputFormat format) {
        return stringFormater(UUID.randomUUID().toString(), format);
    }
}
