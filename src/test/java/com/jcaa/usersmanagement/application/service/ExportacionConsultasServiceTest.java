
package com.jcaa.usersmanagement.application.service;

import com.jcaa.usersmanagement.application.port.out.export.ExportStrategy;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.io.IOException;
import java.nio.file.Path;
import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class ExportacionConsultasServiceTest {

    @TempDir
    Path tempDir;

    @Test
    void shouldSelectJsonStrategy() throws Exception {
        final ExportStrategy json = mock(ExportStrategy.class);

        when(json.format()).thenReturn("JSON");

        final Path expected = tempDir.resolve("informe.json");

        when(json.export(anyString(), anyList(), any(Path.class)))
                .thenReturn(expected);

        final ExportacionConsultasService service =
                new ExportacionConsultasService(List.of(json));

        final Path result = service.export(
                "json",
                "Informe CEA",
                List.of(Map.of("codigo", "CEA-002")),
                expected
        );

        assertEquals(expected, result);

        verify(json).export(
                eq("Informe CEA"),
                anyList(),
                eq(expected)
        );
    }

    @Test
    void shouldRejectUnsupportedFormat() {
        final ExportacionConsultasService service =
                new ExportacionConsultasService(List.of());

        assertThrows(
                IllegalArgumentException.class,
                () -> service.export(
                        "CSV",
                        "Informe",
                        List.of(),
                        tempDir.resolve("informe.csv")
                )
        );
    }

    @Test
    void shouldRejectDuplicateFormats() {
        final ExportStrategy first = mock(ExportStrategy.class);
        final ExportStrategy second = mock(ExportStrategy.class);

        when(first.format()).thenReturn("JSON");
        when(second.format()).thenReturn("JSON");

        assertThrows(
                IllegalArgumentException.class,
                () -> new ExportacionConsultasService(
                        List.of(first, second)
                )
        );
    }

    @Test
    void shouldRejectNullFormat() {
        final ExportacionConsultasService service =
                new ExportacionConsultasService(List.of());

        assertThrows(
                NullPointerException.class,
                () -> service.export(
                        null,
                        "Informe",
                        List.of(),
                        tempDir.resolve("informe.json")
                )
        );
    }
}
