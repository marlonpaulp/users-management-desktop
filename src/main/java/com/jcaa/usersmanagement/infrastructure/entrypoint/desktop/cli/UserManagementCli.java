package com.jcaa.usersmanagement.infrastructure.entrypoint.desktop.cli;

import com.jcaa.usersmanagement.infrastructure.entrypoint.desktop.cli.handler.CreateUserHandler;
import com.jcaa.usersmanagement.infrastructure.entrypoint.desktop.cli.handler.DeleteUserHandler;
import com.jcaa.usersmanagement.infrastructure.entrypoint.desktop.cli.handler.FindUserByIdHandler;
import com.jcaa.usersmanagement.infrastructure.entrypoint.desktop.cli.handler.ListUsersHandler;
import com.jcaa.usersmanagement.infrastructure.entrypoint.desktop.cli.handler.LoginHandler;
import com.jcaa.usersmanagement.infrastructure.entrypoint.desktop.cli.handler.OperationHandler;
import com.jcaa.usersmanagement.infrastructure.entrypoint.desktop.cli.handler.UpdateUserHandler;

import com.jcaa.usersmanagement.infrastructure.entrypoint.desktop.cli.handler.CreateBienHandler;
import com.jcaa.usersmanagement.infrastructure.entrypoint.desktop.cli.handler.DeleteBienHandler;
import com.jcaa.usersmanagement.infrastructure.entrypoint.desktop.cli.handler.FindBienByIdHandler;
import com.jcaa.usersmanagement.infrastructure.entrypoint.desktop.cli.handler.ListBienesHandler;
import com.jcaa.usersmanagement.infrastructure.entrypoint.desktop.cli.handler.UpdateBienHandler;

import com.jcaa.usersmanagement.infrastructure.entrypoint.desktop.cli.io.BienResponsePrinter;
import com.jcaa.usersmanagement.infrastructure.entrypoint.desktop.cli.io.ConsoleIO;
import com.jcaa.usersmanagement.infrastructure.entrypoint.desktop.cli.io.UserResponsePrinter;
import com.jcaa.usersmanagement.infrastructure.entrypoint.desktop.cli.menu.MenuOption;
import com.jcaa.usersmanagement.infrastructure.entrypoint.desktop.controller.BienController;
import com.jcaa.usersmanagement.infrastructure.entrypoint.desktop.controller.UserController;

import com.jcaa.usersmanagement.infrastructure.entrypoint.desktop.cli.cea.ConsultasCeaHandler;
import com.jcaa.usersmanagement.application.port.in.ConsultarSolicitudesPendientesUseCase;
import com.jcaa.usersmanagement.application.port.in.ConsultarOrdenesCompraMesUseCase;
import com.jcaa.usersmanagement.application.port.in.ConsultarBienesDisponiblesUseCase;
import com.jcaa.usersmanagement.application.port.in.ConsultarProveedoresCotizacionUseCase;
import com.jcaa.usersmanagement.application.port.in.ConsultarHistorialComprasPorCentroCostoUseCase;
import com.jcaa.usersmanagement.application.port.in.ConsultarSolicitudesAutorizadasPorAreaUseCase;
import com.jcaa.usersmanagement.application.service.ExportacionConsultasService;
import com.jcaa.usersmanagement.application.service.NotificacionInformeCeaService;

import jakarta.validation.ConstraintViolationException;
import java.util.Map;
import java.util.Optional;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public final class UserManagementCli {

    private static final String BANNER =
            """
            ==========================================
                 Users and Bienes Management System
            ==========================================""";

    private static final String MENU_BORDER = "  ==========================================";

    private final UserController userController;
    private final BienController bienController;
    private final ConsultarSolicitudesPendientesUseCase consultarSolicitudesPendientesUseCase;
    private final ConsultarOrdenesCompraMesUseCase consultarOrdenesCompraMesUseCase;
    private final ConsultarBienesDisponiblesUseCase consultarBienesDisponiblesUseCase;
    private final ConsultarProveedoresCotizacionUseCase consultarProveedoresCotizacionUseCase;
    private final ConsultarHistorialComprasPorCentroCostoUseCase consultarHistorialComprasPorCentroCostoUseCase;
    private final ConsultarSolicitudesAutorizadasPorAreaUseCase consultarSolicitudesAutorizadasPorAreaUseCase;
    private final ExportacionConsultasService exportacionConsultasService;
    private final NotificacionInformeCeaService notificacionInformeCeaService;
    private final ConsoleIO console;

    public void start() {
        console.println(BANNER);

        final UserResponsePrinter userPrinter = new UserResponsePrinter(console);
        final BienResponsePrinter bienPrinter = new BienResponsePrinter(console);

        runLoop(buildHandlers(userPrinter, bienPrinter));
    }

    private void runLoop(final Map<MenuOption, OperationHandler> handlers) {
        boolean running = true;

        while (running) {
            printMenu();

            final int choice = console.readInt("\n  Option: ");
            final Optional<MenuOption> option = MenuOption.fromNumber(choice);

            if (option.isEmpty()) {
                console.println("  Invalid option. Please try again.");
            } else if (option.get() == MenuOption.EXIT) {
                console.println("\n  Goodbye!\n");
                running = false;
            } else {
                executeHandler(handlers, option.get());
            }
        }
    }

    private void executeHandler(
            final Map<MenuOption, OperationHandler> handlers,
            final MenuOption option) {
        try {
            handlers.get(option).handle();

        } catch (final ConstraintViolationException exception) {
            console.println("  Validation errors:");

            exception.getConstraintViolations()
                    .forEach(violation ->
                            console.println("    - " + violation.getMessage()));

        } catch (final RuntimeException exception) {
            console.println("  Unexpected error: " + exception.getMessage());
        }
    }

    private Map<MenuOption, OperationHandler> buildHandlers(
            final UserResponsePrinter userPrinter,
            final BienResponsePrinter bienPrinter) {

        return Map.ofEntries(
                Map.entry(MenuOption.LIST_USERS, new ListUsersHandler(userController, userPrinter)),
                Map.entry(MenuOption.FIND_USER, new FindUserByIdHandler(userController, console, userPrinter)),
                Map.entry(MenuOption.CREATE_USER, new CreateUserHandler(userController, console, userPrinter)),
                Map.entry(MenuOption.UPDATE_USER, new UpdateUserHandler(userController, console, userPrinter)),
                Map.entry(MenuOption.DELETE_USER, new DeleteUserHandler(userController, console)),
                Map.entry(MenuOption.LOGIN, new LoginHandler(userController, console, userPrinter)),

                Map.entry(MenuOption.LIST_BIENES, new ListBienesHandler(bienController, bienPrinter)),
                Map.entry(MenuOption.FIND_BIEN, new FindBienByIdHandler(bienController, console, bienPrinter)),
                Map.entry(MenuOption.CREATE_BIEN, new CreateBienHandler(bienController, console, bienPrinter)),
                Map.entry(MenuOption.UPDATE_BIEN, new UpdateBienHandler(bienController, console, bienPrinter)),
                Map.entry(
                        MenuOption.CONSULTAS_CEA,
                        new ConsultasCeaHandler(
                                console,
                                consultarSolicitudesPendientesUseCase,
                                consultarOrdenesCompraMesUseCase,
                                consultarBienesDisponiblesUseCase,
                                consultarProveedoresCotizacionUseCase,
                                consultarHistorialComprasPorCentroCostoUseCase,
                                consultarSolicitudesAutorizadasPorAreaUseCase,
                                exportacionConsultasService,
                                notificacionInformeCeaService))
        );
    }

    private void printMenu() {
        console.println();
        console.println(MENU_BORDER);
        console.println("    Main Menu");
        console.println(MENU_BORDER);

        for (final MenuOption option : MenuOption.values()) {
            console.printf(
                    "    [%d] %s%n",
                    option.getNumber(),
                    option.getDescription());
        }

        console.println(MENU_BORDER);
    }
}