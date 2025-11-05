package org.ozbema.soxtasan.api;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class FieldDTO {
    private String fieldName;

    private String fieldType;

    private Boolean nullable = false;

    private Long rangeFrom = 0L;

    private Long rangeTo = 100L;

    private Integer textMaxLength = 255;

    private Integer textMinLength = 0;

    private LocalDateTime fromDateTime;

    private LocalDateTime toDateTime;
}
