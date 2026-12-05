
package com.jcaa.usersmanagement.infrastructure.adapter.export;

import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.Map;
import java.util.LinkedHashMap;

import static org.junit.jupiter.api.Assertions.*;

class ExcelExportStrategyTest {

    @TempDir
    Path tempDir;

    private final ExcelExportStrategy strategy = new ExcelExportStrategy();

    @Test
    void shouldExportResultsToExcelFile() throws Exception {
        final Map<String, Object> row = new LinkedHashMap<>();
        row.put("codigo", "CEA-002");
        row.put("nombre", "Silla ergonómica");
        row.put("valor", 450000.00);

        final List<Map<String, Object>> results = List.of(row);

        final Path destination = tempDir.resolve("informes/bienes.xlsx");

        final Path generated = strategy.export(
                "Bienes disponibles",
                results,
                destination
        );

        assertTrue(Files.exists(generated));

        try (InputStream input = Files.newInputStream(generated);
             Workbook workbook = new XSSFWorkbook(input)) {

            final var sheet = workbook.getSheet("Resultados");

            assertNotNull(sheet);
            assertEquals(
                    "Bienes disponibles",
                    sheet.getRow(0).getCell(0).getStringCellValue()
            );
            assertEquals(
                    1,
                    (int) sheet.getRow(1).getCell(1).getNumericCellValue()
            );
            assertEquals(
                    "codigo",
                    sheet.getRow(3).getCell(0).getStringCellValue()
            );
            assertEquals(
                    "CEA-002",
                    sheet.getRow(4).getCell(0).getStringCellValue()
            );
        }
    }

    @Test
    void shouldIdentifyExcelFormat() {
        assertEquals("EXCEL", strategy.format());
    }

    @Test
    void shouldRejectNullTitle() {
        assertThrows(
                NullPointerException.class,
                () -> strategy.export(
                        null,
                        List.of(),
                        tempDir.resolve("informe.xlsx")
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
                        tempDir.resolve("informe.xlsx")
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

