package org.ozbema.soxtasan.core.generator;

import org.ozbema.soxtasan.core.exceptions.GeneratorError;
import org.ozbema.soxtasan.core.fields.base.BaseField;
import org.ozbema.soxtasan.core.dto.SchemaDTO;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.Path;
import java.util.StringJoiner;

public final class SQLGenerator extends BaseGenerator {

    public SQLGenerator(SchemaDTO schemaDTO) {
        super(schemaDTO);
    }

    public void save(Path outputPath) {
        try (FileWriter fileWriter = new FileWriter(outputPath.toString());
             BufferedWriter bufferedWriter = new BufferedWriter(fileWriter)
        ) {
            // table fields and creation
            StringJoiner tableFields = new StringJoiner(",\n");
            StringJoiner fieldsString = new StringJoiner(", ");
            for (BaseField fieldObject : fieldObjects) {
                fieldsString.add(fieldObject.getFieldOption().getName());
                tableFields.add("\t" + fieldObject.sqlTableField());
            }
            if (schema.isIncludeCreateTable()) {
                bufferedWriter.write(
                        "CREATE TABLE IF NOT EXISTS %s (\n%s\n);\n\n"
                                .formatted(schema.getTableName(), tableFields.toString())
                );
            }
            // insert into
            String stringQuery = "INSERT INTO %s (%s) values (%s);\n";
            for (long i = 0; i < schema.getCount(); i++) {
                StringJoiner values = new StringJoiner(", ");
                for (BaseField fieldObject : fieldObjects) {
                    values.add(fieldObject.generate(faker, schema.getFormat()));
                }
                bufferedWriter.write(stringQuery.formatted(schema.getTableName(), fieldsString.toString(), values.toString()));
            }
        } catch (IOException e) {
            throw new GeneratorError("Invalid file: " + e.getMessage(), "Error occurred while saving file");
        }
    }
}
