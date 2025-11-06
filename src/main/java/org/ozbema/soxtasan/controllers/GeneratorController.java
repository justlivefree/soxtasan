package org.ozbema.soxtasan.controllers;

import jakarta.validation.Valid;
import org.ozbema.soxtasan.core.dto.SchemaDTO;
import org.ozbema.soxtasan.core.enums.OutputFormat;
import org.ozbema.soxtasan.core.generator.BaseGenerator;
import org.ozbema.soxtasan.core.generator.JSONGenerator;
import org.ozbema.soxtasan.core.generator.SQLGenerator;
import org.ozbema.soxtasan.core.generator.marker.SingleResponseSupport;
import org.ozbema.soxtasan.utils.ApiErrorResponse;
import org.springframework.core.io.FileSystemResource;
import org.springframework.core.io.Resource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.nio.file.Path;
import java.util.UUID;

@RestController
@RequestMapping("/api/generate")
public class GeneratorController {
    @PostMapping("")
    public ResponseEntity<?> generate(@Valid @RequestBody SchemaDTO schemaDTO) {
        BaseGenerator generator;
        OutputFormat format = schemaDTO.getFormat();
        if (format == OutputFormat.JSON) {
            generator = new JSONGenerator(schemaDTO);
        } else {
            generator = new SQLGenerator(schemaDTO);
        }
        if (schemaDTO.getSingleResponse()) {
            if (generator instanceof SingleResponseSupport) {
                return ResponseEntity.ok()
                        .contentType(MediaType.APPLICATION_JSON)
                        .body(((SingleResponseSupport) generator).single());
            } else {
                return ResponseEntity.badRequest().body(
                        new ApiErrorResponse("Single response does not support current format")
                );
            }
        }
        Path savedFilePath = Path.of("storage", "%s.%s".formatted(UUID.randomUUID(), format.name().toLowerCase()));
        generator.save(savedFilePath);
        Resource resource = new FileSystemResource(savedFilePath);
        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=\"output.%s\"".formatted(format.name().toLowerCase()))
                .contentType(MediaType.APPLICATION_OCTET_STREAM)
                .body(resource);
    }
}
