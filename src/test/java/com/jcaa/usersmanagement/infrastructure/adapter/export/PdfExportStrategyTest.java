
package com.jcaa.usersmanagement.infrastructure.adapter.export;

import org.apache.pdfbox.Loader;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.text.PDFTextStripper;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

class PdfExportStrategyTest {

    @TempDir
    Path tempDir;

    private final PdfExportStrategy strategy = new PdfExportStrategy();

    @Test
    void shouldExportResultsToPdfFile() throws Exception {
        final List<Map<String, Object>> results = List.of(
                Map.of(
                        "codigo", "CEA-002",
                        "nombre", "Silla ergonomica"
                )
        );

        final Path destination = tempDir.resolve("informes/bienes.pdf");

        final Path generated = strategy.export(
                "Bienes disponibles",
                results,
                destination
        );

        assertTrue(Files.exists(generated));

        try (PDDocument document = Loader.loadPDF(generated.toFile())) {
            assertEquals(1, document.getNumberOfPages());

            final String content =
                    new PDFTextStripper().getText(document);

            assertTrue(content.contains("Bienes disponibles"));
            assertTrue(content.contains("CEA-002"));
            assertTrue(content.contains("Silla ergonomica"));
        }
    }

    @Test
    void shouldIdentifyPdfFormat() {
        assertEquals("PDF", strategy.format());
    }

    @Test
    void shouldRejectNullTitle() {
        assertThrows(
                NullPointerException.class,
                () -> strategy.export(
                        null,
                        List.of(),
                        tempDir.resolve("informe.pdf")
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
                        tempDir.resolve("informe.pdf")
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

