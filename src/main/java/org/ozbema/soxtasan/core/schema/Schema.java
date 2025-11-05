package org.ozbema.soxtasan.core.schema;

import lombok.*;
import org.ozbema.soxtasan.core.enums.OutputFormat;
import org.ozbema.soxtasan.core.exceptions.SchemaError;
import org.ozbema.soxtasan.core.fields.base.BaseField;

import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Schema {
    // general
    private String locale;
    private Long count;
    private OutputFormat format;

    // sql
    private Boolean createTable;
    private String tableName;

    // list of fields
    private List<BaseField> fields;

    public void check() {
        if (locale == null || locale.isEmpty() || count == null || count <= 0L || format == null || fields == null || fields.isEmpty()) {
            throw new SchemaError("General fields are not complete.");
        }
        if (format == OutputFormat.SQL && (tableName == null || tableName.isEmpty())) {
            throw new SchemaError("Table name not found");
        }
    }

    public void setFormatAsString(String format) {
        try {
            this.format = OutputFormat.valueOf(format.toUpperCase());
        } catch (IllegalArgumentException e) {
            throw new SchemaError(e.getMessage(), "Invalid output format");
        }
    }

    public void setCreateTableAsString(String createTable) {
        try {
            this.createTable = Boolean.parseBoolean(createTable);
        } catch (IllegalArgumentException e) {
            throw new SchemaError(e.getMessage(), "Invalid argument for create table field");
        }
    }
}
