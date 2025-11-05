package org.ozbema.soxtasan.api;

import jakarta.validation.Valid;
import org.ozbema.soxtasan.core.enums.OutputFormat;
import org.ozbema.soxtasan.core.generator.BaseGenerator;
import org.ozbema.soxtasan.core.generator.JSONGenerator;
import org.ozbema.soxtasan.core.generator.SQLGenerator;
import org.ozbema.soxtasan.core.schema.Schema;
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
    public ResponseEntity<?> generate(@Valid @RequestBody RequestDTO requestDTO) {
        Schema schema = requestDTO.toSchema();
        BaseGenerator generator;
        OutputFormat format = schema.getFormat();
        if (format == OutputFormat.JSON) {
            generator = new JSONGenerator(schema);
        } else if (format == OutputFormat.SQL) {
            generator = new SQLGenerator(schema);
        } else {
            throw new RuntimeException("Format Not Found");
        }
        if (schema.getCount() <= 1000 && !requestDTO.getDownloadable()) {
            return ResponseEntity.ok(generator.save());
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
