package org.ozbema.soxtasan.core.fields;

import com.github.javafaker.Faker;
import org.ozbema.soxtasan.core.dto.FieldDTO;
import org.ozbema.soxtasan.core.enums.OutputFormat;
import org.ozbema.soxtasan.core.fields.base.BaseField;

import java.util.List;

public class EnumField extends BaseField {
    private final List<String> enums;

    public EnumField(FieldDTO fieldDTO) {
        super(fieldDTO);
        this.enums = fieldDTO.getEnums();
    }

    @Override
    public String sqlTableField() {
        return sqlTable("VARCHAR(255)");
    }

    @Override
    public String generate(Faker faker, OutputFormat format) {
        return stringFormater(enums.get(random.nextInt(0, enums.size())), format);
    }
}
