package com.jcaa.usersmanagement.infrastructure.entrypoint.desktop.cli.cea;

import com.jcaa.usersmanagement.application.port.in.ConsultarSolicitudesPendientesUseCase;
import com.jcaa.usersmanagement.infrastructure.adapter.persistence.exception.PersistenceException;
import com.jcaa.usersmanagement.infrastructure.entrypoint.desktop.cli.handler.OperationHandler;
import com.jcaa.usersmanagement.infrastructure.entrypoint.desktop.cli.io.ConsoleIO;
import com.jcaa.usersmanagement.infrastructure.entrypoint.desktop.cli.cea.io.ConsultaCeaPrinter;



public final class ConsultasCeaHandler implements OperationHandler {

    private final ConsoleIO console;
    private final ConsultarSolicitudesPendientesUseCase consultarSolicitudesPendientesUseCase;

    private final ConsultaCeaPrinter printer;

    public ConsultasCeaHandler(
            final ConsoleIO console,
            final ConsultarSolicitudesPendientesUseCase useCase) {
        this.console = console;
        this.consultarSolicitudesPendientesUseCase = useCase;
        this.printer = new ConsultaCeaPrinter(console);
    }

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
            } else if (option == 1) {
                ejecutarConsultaSolicitudesPendientes();
            } else if (option >= 2 && option <= 5) {
                console.println("  Esta consulta se implementara posteriormente.");
            } else {
                console.println("  Opcion no valida.");
            }
        }
    }

    private void ejecutarConsultaSolicitudesPendientes() {
        try {
            final var resultados =
                    consultarSolicitudesPendientesUseCase.ejecutar();

            printer.printResults(
                    "SOLICITUDES DE COMPRA PENDIENTES",
                    resultados);

        } catch (final PersistenceException exception) {
            console.println();
            console.println("  No fue posible ejecutar la consulta en la base de datos.");
            console.println("  Detalle: " + exception.getMessage());
        }
    }
}
