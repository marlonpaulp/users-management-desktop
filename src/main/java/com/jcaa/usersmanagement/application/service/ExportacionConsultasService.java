package com.jcaa.usersmanagement.application.service;

import com.jcaa.usersmanagement.application.port.out.export.ExportStrategy;

import java.io.IOException;
import java.nio.file.Path;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;

public final class ExportacionConsultasService {

    private final Map<String, ExportStrategy> strategies;

    public ExportacionConsultasService(
            final List<ExportStrategy> strategies
    ) {
        Objects.requireNonNull(strategies, "Las estrategias son obligatorias.");

        this.strategies = new HashMap<>();

        for (ExportStrategy strategy : strategies) {
            final String format = strategy.format().toUpperCase(Locale.ROOT);

            if (this.strategies.putIfAbsent(format, strategy) != null) {
                throw new IllegalArgumentException(
                        "Formato de exportación duplicado: " + format
                );
            }
        }
    }

    public Path export(
            final String format,
            final String title,
            final List<Map<String, Object>> results,
            final Path destination
    ) throws IOException {

        Objects.requireNonNull(format, "El formato es obligatorio.");

        final ExportStrategy strategy =
                strategies.get(format.trim().toUpperCase(Locale.ROOT));

        if (strategy == null) {
            throw new IllegalArgumentException(
                    "Formato no soportado: " + format
            );
        }

        return strategy.export(title, results, destination);
    }

    public List<String> supportedFormats() {
        return List.copyOf(strategies.keySet());
    }
}
