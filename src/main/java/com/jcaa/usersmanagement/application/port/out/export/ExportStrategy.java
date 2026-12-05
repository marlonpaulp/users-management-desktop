
package com.jcaa.usersmanagement.application.port.out.export;

import java.io.IOException;
import java.nio.file.Path;
import java.util.List;
import java.util.Map;

/**
 * Contrato para las estrategias de exportación de informes CEA.
 */
public interface ExportStrategy {

    /**
     * Identifica el formato de exportación.
     */
    String format();

    /**
     * Exporta los resultados a un archivo.
     *
     * @param title título del informe
     * @param results resultados de la consulta
     * @param destination ruta del archivo de destino
     * @return ruta del archivo generado
     * @throws IOException si ocurre un error al generar el archivo
     */
    Path export(
            String title,
            List<Map<String, Object>> results,
            Path destination
    ) throws IOException;
}
