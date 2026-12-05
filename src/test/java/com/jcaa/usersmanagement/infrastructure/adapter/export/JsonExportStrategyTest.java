
package com.jcaa.usersmanagement.infrastructure.adapter.export;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

class JsonExportStrategyTest {

    @TempDir
    Path tempDir;

    private final JsonExportStrategy strategy = new JsonExportStrategy();

    @Test
    void shouldExportResultsToJsonFile() throws Exception {
        final List<Map<String, Object>> results = List.of(
                Map.of(
                        "codigo", "CEA-002",
                        "nombre", "Silla ergonómica"
                )
        );

        final Path destination = tempDir.resolve("informes/bienes.json");

        final Path generated = strategy.export(
                "Bienes disponibles",
                results,
                destination
        );

        assertTrue(Files.exists(generated));

        final String content = Files.readString(generated);

        assertTrue(content.contains("Bienes disponibles"));
        assertTrue(content.contains("CEA-002"));
        assertTrue(content.contains("Silla ergonómica"));
        assertTrue(content.contains("\"totalRegistros\" : 1"));
    }

    @Test
    void shouldIdentifyJsonFormat() {
        assertEquals("JSON", strategy.format());
    }

    @Test
    void shouldRejectNullTitle() {
        assertThrows(
                NullPointerException.class,
                () -> strategy.export(
                        null,
                        List.of(),
                        tempDir.resolve("informe.json")
                )
        );
    }

    @Test
    void shouldRejectNullResults() {
        assertThrows(
                NullPointerException.class,
                () -> strategy.export(
                        "Informe",
                        null,
                        tempDir.resolve("informe.json")
                )
        );
    }

    @Test
    void shouldRejectNullDestination() {
        assertThrows(
                NullPointerException.class,
                () -> strategy.export(
                        "Informe",
                        List.of(),
                        null
                )
        );
    }
}

