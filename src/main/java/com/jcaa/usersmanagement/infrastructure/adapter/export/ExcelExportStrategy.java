
package com.jcaa.usersmanagement.infrastructure.adapter.export;

import com.jcaa.usersmanagement.application.port.out.export.ExportStrategy;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.IOException;
import java.io.OutputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

public final class ExcelExportStrategy implements ExportStrategy {

    @Override
    public String format() {
        return "EXCEL";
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

        try (Workbook workbook = new XSSFWorkbook()) {
            final Sheet sheet = workbook.createSheet("Resultados");

            // Título del informe.
            final Row titleRow = sheet.createRow(0);
            titleRow.createCell(0).setCellValue(title);

            // Total de registros.
            final Row totalRow = sheet.createRow(1);
            totalRow.createCell(0).setCellValue("Total de registros");
            totalRow.createCell(1).setCellValue(results.size());

            // Obtener todas las columnas presentes en los resultados.
            final Set<String> columns = new LinkedHashSet<>();
            for (Map<String, Object> result : results) {
                columns.addAll(result.keySet());
            }

            // Encabezados.
            final Row headerRow = sheet.createRow(3);
            int columnIndex = 0;

            for (String column : columns) {
                headerRow.createCell(columnIndex++).setCellValue(column);
            }

            // Datos.
            int rowIndex = 4;

            for (Map<String, Object> result : results) {
                final Row dataRow = sheet.createRow(rowIndex++);
                columnIndex = 0;

                for (String column : columns) {
                    final Object value = result.get(column);

                    if (value != null) {
                        final var cell = dataRow.createCell(columnIndex);
                        writeCellValue(cell, value);
                    }

                    columnIndex++;
                }
            }

            // Ajustar ancho de las columnas.
            for (int i = 0; i < columns.size(); i++) {
                sheet.autoSizeColumn(i);
            }

            try (OutputStream output = Files.newOutputStream(absolutePath)) {
                workbook.write(output);
            }
        }

        return absolutePath;
    }

    private void writeCellValue(
            final org.apache.poi.ss.usermodel.Cell cell,
            final Object value
    ) {
        if (value instanceof Number number) {
            cell.setCellValue(number.doubleValue());
        } else if (value instanceof Boolean booleanValue) {
            cell.setCellValue(booleanValue);
        } else {
            cell.setCellValue(value.toString());
        }
    }
}

