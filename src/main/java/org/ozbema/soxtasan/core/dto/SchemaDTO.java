package org.ozbema.soxtasan.core.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.ozbema.soxtasan.core.dto.validator.ValidateSchema;
import org.ozbema.soxtasan.core.enums.OutputFormat;

import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@ValidateSchema
public class SchemaDTO {
    // general
    @NotNull
    private String locale = "en-US";

    private Long count;

    @NotNull
    private OutputFormat format;

    @JsonProperty("single_response")
    private Boolean singleResponse = false;

    // sql
    @JsonProperty("table_name")
    private String tableName;

    @JsonProperty("include_create_table")
    private boolean includeCreateTable;

    // list of fields
    @Valid
    private List<FieldDTO> fields;
}
