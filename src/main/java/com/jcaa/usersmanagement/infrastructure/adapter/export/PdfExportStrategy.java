package com.jcaa.usersmanagement.infrastructure.adapter.export;

import com.jcaa.usersmanagement.application.port.out.export.ExportStrategy;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.pdmodel.PDPageContentStream;
import org.apache.pdfbox.pdmodel.font.PDType1Font;
import org.apache.pdfbox.pdmodel.font.Standard14Fonts;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.Map;
import java.util.Objects;

public final class PdfExportStrategy implements ExportStrategy {

    private static final float MARGIN = 50;
    private static final float LINE_HEIGHT = 16;
    private static final float BOTTOM_LIMIT = 50;

    @Override
    public String format() {
        return "PDF";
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

        final Path absolutePath = destination.toAbsolutePath();
        final Path parent = absolutePath.getParent();

        if (parent != null) {
            Files.createDirectories(parent);
        }

        try (PDDocument document = new PDDocument()) {
            PDPage page = new PDPage();
            document.addPage(page);

            PDPageContentStream content =
                    new PDPageContentStream(document, page);

            float y = page.getMediaBox().getHeight() - MARGIN;

            y = writeLine(content, title, MARGIN, y, true);
            y = writeLine(
                    content,
                    "Total de registros: " + results.size(),
                    MARGIN,
                    y - 15,
                    false
            );

            for (int i = 0; i < results.size(); i++) {
                if (y < BOTTOM_LIMIT) {
                    content.close();
                    page = new PDPage();
                    document.addPage(page);
                    content = new PDPageContentStream(document, page);
                    y = page.getMediaBox().getHeight() - MARGIN;
                }

                y = writeLine(
                        content,
                        "Registro " + (i + 1),
                        MARGIN,
                        y,
                        true
                );

                for (Map.Entry<String, Object> entry
                        : results.get(i).entrySet()) {

                    if (y < BOTTOM_LIMIT) {
                        content.close();
                        page = new PDPage();
                        document.addPage(page);
                        content = new PDPageContentStream(document, page);
                        y = page.getMediaBox().getHeight() - MARGIN;
                    }

                    y = writeLine(
                            content,
                            entry.getKey() + ": " + entry.getValue(),
                            MARGIN + 10,
                            y,
                            false
                    );
                }

                y -= 10;
            }

            content.close();
            document.save(absolutePath.toFile());
        }

        return absolutePath;
    }

    private float writeLine(
            final PDPageContentStream content,
            final String text,
            final float x,
            final float y,
            final boolean bold
    ) throws IOException {

        content.beginText();
        content.setFont(
                new PDType1Font(
                        bold
                                ? Standard14Fonts.FontName.HELVETICA_BOLD
                                : Standard14Fonts.FontName.HELVETICA
                ),
                bold ? 12 : 9
        );
        content.newLineAtOffset(x, y);
        content.showText(sanitize(text));
        content.endText();

        return y - LINE_HEIGHT;
    }

    private String sanitize(final String value) {
        return value.replaceAll("[^\\x20-\\x7E\\u00A0-\\u00FF]", "?");
    }
}

