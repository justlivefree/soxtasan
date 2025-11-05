package org.ozbema.soxtasan.api;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.ozbema.soxtasan.core.enums.OutputFormat;
import org.ozbema.soxtasan.core.parsers.BaseParser;
import org.ozbema.soxtasan.core.schema.Option;
import org.ozbema.soxtasan.core.schema.Schema;

import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class RequestDTO {
    private String locale;

    private Long count;

    private Boolean downloadable = true;

    private String format;

    private Boolean includeCreateTable = false;

    private String tableName;

    private List<FieldDTO> fields;

    public Schema toSchema() {
        return Schema.builder()
                .locale(locale)
                .count(count)
                .format(OutputFormat.valueOf(format.toUpperCase()))
                .createTable(includeCreateTable)
                .tableName(tableName)
                .fields(fields.stream().map(field -> {
                    Option option = Option.builder()
                            .fieldName(field.getFieldName())
                            .nullable(field.getNullable())
                            .build();
                    return BaseParser.toFieldObject(field.getFieldType(), option);
                }).toList())
                .build();
    }
}
