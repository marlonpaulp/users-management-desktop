package com.jcaa.usersmanagement.infrastructure.entrypoint.desktop.cli.cea;

import com.jcaa.usersmanagement.infrastructure.entrypoint.desktop.cli.handler.OperationHandler;
import com.jcaa.usersmanagement.infrastructure.entrypoint.desktop.cli.io.ConsoleIO;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public final class ConsultasCeaHandler implements OperationHandler {

    private final ConsoleIO console;

    @Override
    public void handle() {
        boolean running = true;

        while (running) {
            console.println();
            console.println("  ==========================================");
            console.println("       CONSULTAS CEA - BIENES Y SUMINISTROS");
            console.println("  ==========================================");
            console.println("  [1] Solicitudes de compra y bienes solicitados");
            console.println("  [2] Ordenes de compra del mes actual");
            console.println("  [3] Cotizaciones por solicitud");
            console.println("  [4] Historial de compras por centro de costo");
            console.println("  [5] Solicitudes autorizadas por area");
            console.println("  [0] Volver al menu principal");
            console.println("  ==========================================");

            final int option = console.readInt("\n  Seleccione una consulta: ");

            if (option == 0) {
                running = false;
            } else if (option >= 1 && option <= 5) {
                console.println("  Consulta seleccionada: " + option);
                console.println("  Implementaremos su ejecucion en el siguiente paso.");
            } else {
                console.println("  Opcion no valida.");
            }
        }
    }
}
