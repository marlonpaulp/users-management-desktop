
package com.jcaa.usersmanagement.infrastructure.adapter.export;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.jcaa.usersmanagement.application.port.out.export.ExportStrategy;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

public final class JsonExportStrategy implements ExportStrategy {

    private final ObjectMapper objectMapper;

    public JsonExportStrategy() {
        this.objectMapper = new ObjectMapper()
                .enable(SerializationFeature.INDENT_OUTPUT);
    }

    @Override
    public String format() {
        return "JSON";
    }

    @Override
    public Path export(
            final String title,
            final List<Map<String, Object>> results,
            final Path destination
    ) throws IOException {

        Objects.requireNonNull(title, "El título es obligatorio.");
        Objects.requireNonNull(results, "Los resultados son obligatorios.");
        Objects.requireNonNull(destination, "La ruta de destino es obligatoria.");

        final Map<String, Object> report = new LinkedHashMap<>();
        report.put("titulo", title);
        report.put("totalRegistros", results.size());
        report.put("resultados", results);

        final Path absolutePath = destination.toAbsolutePath();
        final Path parent = absolutePath.getParent();

        if (parent != null) {
            Files.createDirectories(parent);
        }

        objectMapper.writeValue(absolutePath.toFile(), report);

        return absolutePath;
    }
}

