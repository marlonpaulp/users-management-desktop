package com.jcaa.usersmanagement.infrastructure.entrypoint.desktop.cli.cea;

import com.jcaa.usersmanagement.application.port.in.ConsultarSolicitudesPendientesUseCase;
import com.jcaa.usersmanagement.application.port.in.ConsultarOrdenesCompraMesUseCase;
import com.jcaa.usersmanagement.application.port.in.ConsultarBienesDisponiblesUseCase;
import com.jcaa.usersmanagement.application.port.in.ConsultarProveedoresCotizacionUseCase;
import com.jcaa.usersmanagement.application.port.in.ConsultarHistorialComprasPorCentroCostoUseCase;
import com.jcaa.usersmanagement.application.port.in.ConsultarSolicitudesAutorizadasPorAreaUseCase;
import com.jcaa.usersmanagement.application.service.ExportacionConsultasService;
import com.jcaa.usersmanagement.application.service.NotificacionInformeCeaService;

import com.jcaa.usersmanagement.infrastructure.adapter.persistence.exception.PersistenceException;
import com.jcaa.usersmanagement.infrastructure.entrypoint.desktop.cli.handler.OperationHandler;
import com.jcaa.usersmanagement.infrastructure.entrypoint.desktop.cli.io.ConsoleIO;
import com.jcaa.usersmanagement.infrastructure.entrypoint.desktop.cli.cea.io.ConsultaCeaPrinter;

import java.util.List;
import java.util.Map;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public final class ConsultasCeaHandler implements OperationHandler {

    private final ConsoleIO console;
    private final ConsultarSolicitudesPendientesUseCase consultarSolicitudesPendientesUseCase;
    private final ConsultarOrdenesCompraMesUseCase consultarOrdenesCompraMesUseCase;
    private final ConsultarBienesDisponiblesUseCase consultarBienesDisponiblesUseCase;
    private final ConsultarProveedoresCotizacionUseCase consultarProveedoresCotizacionUseCase;
    private final ConsultarHistorialComprasPorCentroCostoUseCase consultarHistorialComprasPorCentroCostoUseCase;
    private final ConsultarSolicitudesAutorizadasPorAreaUseCase consultarSolicitudesAutorizadasPorAreaUseCase;
    private final ExportacionConsultasService exportacionConsultasService;
    private final NotificacionInformeCeaService notificacionInformeCeaService;
    private final ConsultaCeaPrinter printer;

    public ConsultasCeaHandler(
            final ConsoleIO console,
            final ConsultarSolicitudesPendientesUseCase consultarSolicitudesPendientesUseCase,
            final ConsultarOrdenesCompraMesUseCase consultarOrdenesCompraMesUseCase,
            final ConsultarBienesDisponiblesUseCase consultarBienesDisponiblesUseCase,
            final ConsultarProveedoresCotizacionUseCase consultarProveedoresCotizacionUseCase,
            final ConsultarHistorialComprasPorCentroCostoUseCase consultarHistorialComprasPorCentroCostoUseCase,
            final ConsultarSolicitudesAutorizadasPorAreaUseCase consultarSolicitudesAutorizadasPorAreaUseCase,
            final ExportacionConsultasService exportacionConsultasService,
            final NotificacionInformeCeaService notificacionInformeCeaService) {

        this.console = console;
        this.consultarSolicitudesPendientesUseCase = consultarSolicitudesPendientesUseCase;
        this.consultarOrdenesCompraMesUseCase = consultarOrdenesCompraMesUseCase;
        this.consultarBienesDisponiblesUseCase = consultarBienesDisponiblesUseCase;
        this.consultarProveedoresCotizacionUseCase = consultarProveedoresCotizacionUseCase;
        this.consultarHistorialComprasPorCentroCostoUseCase = consultarHistorialComprasPorCentroCostoUseCase;
        this.consultarSolicitudesAutorizadasPorAreaUseCase =  consultarSolicitudesAutorizadasPorAreaUseCase;
        this.exportacionConsultasService = exportacionConsultasService;
        this.notificacionInformeCeaService = notificacionInformeCeaService;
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
            console.println("  [6] Bienes disponibles en inventario");
            console.println("  [0] Volver al menu principal");
            console.println("  ==========================================");

            final int option = console.readInt("\n  Seleccione una consulta: ");

            if (option == 0) {
                running = false;
            } else if (option == 1) {
                ejecutarConsultaSolicitudesPendientes();
            } else if (option == 2) {
                ejecutarConsultaOrdenesCompraMes();
            } else if (option == 3) {
                ejecutarConsultaProveedoresCotizacion();
            } else if (option == 4) {
                ejecutarConsultaHistorialComprasPorCentroCosto();
            } else if (option == 5) {
                ejecutarConsultaSolicitudesAutorizadasPorArea();
        } else if (option == 6) {
                ejecutarConsultaBienesDisponibles();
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
            ofrecerExportacion(
                    "SOLICITUDES DE COMPRA PENDIENTES",
                    resultados
            );

        } catch (final PersistenceException exception) {
            console.println();
            console.println("  No fue posible ejecutar la consulta en la base de datos.");
            console.println("  Detalle: " + exception.getMessage());
        }
    }

    private void ejecutarConsultaOrdenesCompraMes() {
        try {
            final var resultados =
                    consultarOrdenesCompraMesUseCase.ejecutar();

            printer.printResults(
                    "ORDENES DE COMPRA DEL MES ACTUAL",
                    resultados);
            ofrecerExportacion(
                    "ORDENES DE COMPRA DEL MES ACTUAL",
                    resultados
            );

        } catch (final PersistenceException exception) {
            console.println();
            console.println("  No fue posible ejecutar la consulta en la base de datos.");
            console.println("  Detalle: " + exception.getMessage());
        }
    }

    private void ejecutarConsultaBienesDisponibles() {
        try {
            final var resultados =
                    consultarBienesDisponiblesUseCase.ejecutar();

            printer.printResults(
                    "BIENES DISPONIBLES EN INVENTARIO",
                    resultados);
            ofrecerExportacion(
                    "BIENES DISPONIBLES EN INVENTARIO",
                    resultados
            );

        } catch (final PersistenceException exception) {
            console.println();
            console.println("  No fue posible ejecutar la consulta en la base de datos.");
            console.println("  Detalle: " + exception.getMessage());
        }
    }

    private void ejecutarConsultaProveedoresCotizacion() {
        try {
            console.println();
            console.println("  ==========================================");
            console.println("       PROVEEDORES QUE PRESENTARON COTIZACION");
            console.println("  ==========================================");

            final String entrada =
                    console.readRequired("  Ingrese el ID de la solicitud de compra: ");

            final Long solicitudId = Long.parseLong(entrada.trim());

            final var resultados =
                    consultarProveedoresCotizacionUseCase.ejecutar(solicitudId);

            printer.printResults(
                    "PROVEEDORES Y PRECIOS POR SOLICITUD",
                    resultados);
            ofrecerExportacion(
                    "PROVEEDORES Y PRECIOS POR SOLICITUD",
                    resultados
            );

        } catch (final NumberFormatException exception) {
            console.println();
            console.println("  El ID debe ser un numero entero valido.");

        } catch (final IllegalArgumentException exception) {
            console.println();
            console.println("  " + exception.getMessage());

        } catch (final PersistenceException exception) {
            console.println();
            console.println("  No fue posible ejecutar la consulta en la base de datos.");
            console.println("  Detalle: " + exception.getMessage());
        }
    }

    private void ejecutarConsultaHistorialComprasPorCentroCosto() {
        try {
            console.println();
            console.println("  ==========================================");
            console.println("       HISTORIAL DE COMPRAS POR CENTRO DE COSTO");
            console.println("  ==========================================");

            final String entrada =
                    console.readRequired("  Ingrese el ID del centro de costo: ");

            final Long centroCostoId = Long.parseLong(entrada.trim());

            final var resultados =
                    consultarHistorialComprasPorCentroCostoUseCase.ejecutar(
                            centroCostoId
                    );

            printer.printResults(
                    "HISTORIAL DE COMPRAS POR CENTRO DE COSTO",
                    resultados
            );
            ofrecerExportacion(
                    "HISTORIAL DE COMPRAS POR CENTRO DE COSTO",
                    resultados
            );

        } catch (final NumberFormatException exception) {
            console.println();
            console.println("  El ID debe ser un numero entero valido.");

        } catch (final IllegalArgumentException exception) {
            console.println();
            console.println("  " + exception.getMessage());

        } catch (final PersistenceException exception) {
            console.println();
            console.println("  No fue posible ejecutar la consulta en la base de datos.");
            console.println("  Detalle: " + exception.getMessage());
        }
    }

    private void ejecutarConsultaSolicitudesAutorizadasPorArea() {

        console.println();
        console.println("  SOLICITUDES AUTORIZADAS POR AREA");
        console.println("  --------------------------------");

        try {
            final String entrada = console.readRequired(
                    "  Ingrese el ID del area: "
            );

            final Long areaId = Long.parseLong(entrada);

            final List<Map<String, Object>> resultados =
                    consultarSolicitudesAutorizadasPorAreaUseCase.ejecutar(areaId);

            printer.printResults(
                    "SOLICITUDES AUTORIZADAS POR AREA",
                    resultados
            );
            ofrecerExportacion(
                    "SOLICITUDES AUTORIZADAS POR AREA",
                    resultados
            );

        } catch (final NumberFormatException exception) {
            console.println();
            console.println("  El ID debe ser un numero entero valido.");

        } catch (final IllegalArgumentException exception) {
            console.println();
            console.println("  " + exception.getMessage());

        } catch (final PersistenceException exception) {
            console.println();
            console.println("  No fue posible ejecutar la consulta en la base de datos.");
            console.println("  Detalle: " + exception.getMessage());
        }
    }

    private void ofrecerExportacion(
            final String titulo,
            final List<Map<String, Object>> resultados) {

        console.println();
        console.println("  ==========================================");
        console.println("           EXPORTAR RESULTADOS");
        console.println("  ==========================================");

        final String respuesta = console.readOptional(
                "  ¿Desea exportar los resultados? (s/n): "
        );

        if (!respuesta.equalsIgnoreCase("s")) {
            console.println("  Exportacion cancelada.");
            return;
        }

        console.println();
        console.println("  Seleccione el formato:");
        console.println("  [1] JSON");
        console.println("  [2] Excel (.xlsx)");
        console.println("  [3] PDF");
        console.println("  [0] Cancelar");

        final int opcion = console.readInt("  Formato: ");

        final String formato;

        switch (opcion) {
            case 1 -> formato = "JSON";
            case 2 -> formato = "EXCEL";
            case 3 -> formato = "PDF";
            case 0 -> {
                console.println("  Exportacion cancelada.");
                return;
            }
            default -> {
                console.println("  Opcion de formato no valida.");
                return;
            }
        }

        try {
            final Path directorio = Path.of("informes-cea");
            Files.createDirectories(directorio);

            final String nombreBase = titulo
                    .toLowerCase()
                    .replaceAll("[^a-z0-9]+", "-")
                    .replaceAll("(^-|-$)", "");

            final String fecha = LocalDateTime.now().format(
                    DateTimeFormatter.ofPattern("yyyyMMdd-HHmmss")
            );

            final String extension = switch (formato) {
                case "JSON" -> ".json";
                case "EXCEL" -> ".xlsx";
                case "PDF" -> ".pdf";
                default -> throw new IllegalArgumentException(
                        "Formato no soportado."
                );
            };

            Path destino = directorio.resolve(
                    nombreBase + "-" + fecha + extension
            );

            int consecutivo = 1;

            while (Files.exists(destino)) {
                destino = directorio.resolve(
                        nombreBase + "-" + fecha + "-" +
                                consecutivo + extension
                );
                consecutivo++;
            }

            final Path archivo = exportacionConsultasService.export(
                    formato,
                    titulo,
                    resultados,
                    destino
            );

            console.println();
            console.println("  Informe exportado correctamente.");
            console.println("  Archivo: " + archivo.toAbsolutePath());

            ofrecerEnvioPorCorreo(titulo, archivo);

        } catch (final IOException | IllegalArgumentException exception) {
            console.println();
            console.println("  No fue posible exportar el informe.");
            console.println("  Detalle: " + exception.getMessage());
        }
    }

    private void ofrecerEnvioPorCorreo(
            final String titulo,
            final Path archivo) {

        console.println();
        console.println("  ==========================================");
        console.println("          ENVIO DE INFORME POR CORREO");
        console.println("  ==========================================");

        final String respuesta = console.readOptional(
                "  ¿Desea enviar el informe por correo? (s/n): "
        );

        if (!respuesta.equalsIgnoreCase("s")) {
            console.println("  Envio por correo cancelado.");
            return;
        }

        try {
            final String correo = console.readRequired(
                    "  Correo electronico del destinatario: "
            );

            final String nombre = console.readRequired(
                    "  Nombre del destinatario: "
            );

            notificacionInformeCeaService.enviar(
                    correo.trim(),
                    nombre.trim(),
                    titulo,
                    archivo
            );

            console.println();
            console.println("  Correo enviado correctamente.");
            console.println("  Informe adjunto: " + archivo.getFileName());

        } catch (final RuntimeException exception) {
            console.println();
            console.println("  No fue posible enviar el correo.");
            console.println("  Detalle: " + exception.getMessage());
            console.println("  El informe permanece guardado en:");
            console.println("  " + archivo.toAbsolutePath());
        }
    }
}
