package org.ozbema.soxtasan.core.dto;


import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.ozbema.soxtasan.core.enums.FieldType;
import org.ozbema.soxtasan.utils.RegexPatterns;

import java.util.List;


@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class FieldDTO {
    // General
    @JsonProperty("name")
    @NotNull
    @Pattern(regexp = RegexPatterns.FIELD_NAME)
    private String name;

    @NotNull
    private FieldType type;

    private boolean nullable;

    // For text field
    @JsonProperty("min_length")
    private Integer minLength;

    @JsonProperty("max_length")
    private Integer maxLength;

    @JsonProperty("words_count")
    private Integer wordsCount;

    // For number field
    @JsonProperty("range_from")
    private double rangeFrom = 0;

    @JsonProperty("range_to")
    private double rangeTo = 100;

    // For enum
    @Size(min = 2, max = 20)
    private List<String> enums;
}
