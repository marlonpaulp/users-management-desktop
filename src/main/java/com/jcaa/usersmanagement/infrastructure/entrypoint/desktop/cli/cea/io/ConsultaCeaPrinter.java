package com.jcaa.usersmanagement.infrastructure.entrypoint.desktop.cli.cea.io;

import com.jcaa.usersmanagement.infrastructure.entrypoint.desktop.cli.io.ConsoleIO;
import java.util.List;
import java.util.Map;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public final class ConsultaCeaPrinter {

    private static final String SEPARATOR = "-".repeat(70);

    private final ConsoleIO console;

    public void printResults(
            final String titulo,
            final List<Map<String, Object>> resultados) {

        console.println();
        console.println(SEPARATOR);
        console.println("  " + titulo);
        console.println(SEPARATOR);

        if (resultados.isEmpty()) {
            console.println("  No se encontraron resultados.");
            console.println(SEPARATOR);
            return;
        }

        console.printf("%n  Total de registros: %d%n", resultados.size());

        for (final Map<String, Object> fila : resultados) {
            console.println(SEPARATOR);

            fila.forEach((columna, valor) ->
                    console.printf("  %-25s : %s%n", columna, valor));

        }

        console.println(SEPARATOR);
    }
}
