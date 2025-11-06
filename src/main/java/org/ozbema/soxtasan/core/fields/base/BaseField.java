package org.ozbema.soxtasan.core.fields.base;

import com.github.javafaker.Faker;
import org.ozbema.soxtasan.core.enums.OutputFormat;
import org.ozbema.soxtasan.core.dto.FieldDTO;
import lombok.Getter;

import java.util.Random;
import java.util.StringJoiner;

public abstract class BaseField {
    @Getter
    protected final FieldDTO fieldOption;
    protected static final Random random = new Random();

    protected BaseField(FieldDTO fieldDTO) {
        this.fieldOption = fieldDTO;
    }

    protected String stringFormater(String text, OutputFormat format) {
        if (format == OutputFormat.SQL) {
            return "'%s'".formatted(text);
        }
        if (format == OutputFormat.JSON) {
            return "\"%s\"".formatted(text);
        }
        return text;
    }

    protected String sqlTable(String sqlField) {
        StringJoiner sj = new StringJoiner(" ");
        sj.add(fieldOption.getName());
        sj.add(sqlField);
        if (!fieldOption.isNullable()) {
            sj.add("NOT NULL");
        }
        return sj.toString();
    }


    public abstract String sqlTableField();

    public abstract String generate(Faker faker, OutputFormat format);
}
