package org.ozbema.soxtasan.core.generator;

import org.ozbema.soxtasan.core.dto.SchemaDTO;
import org.ozbema.soxtasan.core.enums.OutputFormat;
import org.ozbema.soxtasan.core.exceptions.GeneratorError;
import org.ozbema.soxtasan.core.fields.base.BaseField;
import org.ozbema.soxtasan.core.generator.marker.SingleResponseSupport;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.Path;
import java.util.StringJoiner;

public final class JSONGenerator extends BaseGenerator implements SingleResponseSupport {

    public JSONGenerator(SchemaDTO schemaDTO) {
        super(schemaDTO);
    }

    @Override
    public void save(Path outputPath) {
        try (FileWriter fileWriter = new FileWriter(outputPath.toString());
             BufferedWriter bufferedWriter = new BufferedWriter(fileWriter, 659456)
        ) {
            bufferedWriter.write("[\n");
            for (int i = 0; i < schema.getCount(); i++) {
                StringJoiner jsonString = new StringJoiner(",\n", "\t{\n", "\n\t}");
                for (BaseField fieldObject : fieldObjects) {
                    jsonString.add("\t\t\"%s\":%s".formatted(
                            fieldObject.getFieldOption().getName(),
                            fieldObject.generate(faker, OutputFormat.JSON)
                    ));
                }
                if (i == schema.getCount() - 1) {
                    bufferedWriter.write(jsonString + "\n");
                } else {
                    bufferedWriter.write(jsonString + ",\n");
                }
            }
            bufferedWriter.write("\n]");
        } catch (IOException e) {
            throw new GeneratorError(e.getMessage(), "Error occurred while saving file");
        }
    }

    @Override
    public String single() {
        StringJoiner jsonString = new StringJoiner(",\n", "\t{\n", "\n\t}");
        for (BaseField fieldObject : fieldObjects) {
            jsonString.add("\t\t\"%s\":%s".formatted(
                    fieldObject.getFieldOption().getName(),
                    fieldObject.generate(faker, OutputFormat.JSON)
            ));
        }
        return jsonString.toString();
    }
}

