package org.ozbema.soxtasan.core.generator;

import com.github.javafaker.Faker;
import lombok.Getter;
import org.ozbema.soxtasan.core.fields.base.BaseField;
import org.ozbema.soxtasan.core.parsers.BaseParser;
import org.ozbema.soxtasan.core.dto.SchemaDTO;

import java.nio.file.Path;
import java.util.List;
import java.util.Locale;

public abstract class BaseGenerator {
    @Getter
    protected final SchemaDTO schema;
    protected final List<BaseField> fieldObjects;
    protected final Faker faker;

    public BaseGenerator(SchemaDTO schemaDTO) {
        this.schema = schemaDTO;
        this.faker = new Faker(Locale.of(schemaDTO.getLocale()));
        this.fieldObjects = schemaDTO.getFields().stream().map(BaseParser::toFieldObject).toList();
    }

    public abstract void save(Path outputPath);
}
