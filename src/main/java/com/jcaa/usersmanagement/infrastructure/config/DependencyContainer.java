package com.jcaa.usersmanagement.infrastructure.config;

import com.jcaa.usersmanagement.application.port.in.CreateUserUseCase;
import com.jcaa.usersmanagement.application.port.in.DeleteUserUseCase;
import com.jcaa.usersmanagement.application.port.in.GetAllUsersUseCase;
import com.jcaa.usersmanagement.application.port.in.GetUserByIdUseCase;
import com.jcaa.usersmanagement.application.port.in.LoginUseCase;
import com.jcaa.usersmanagement.application.port.in.UpdateUserUseCase;


import com.jcaa.usersmanagement.application.port.in.CreateBienUseCase;
import com.jcaa.usersmanagement.application.port.in.DeleteBienUseCase;
import com.jcaa.usersmanagement.application.port.in.GetAllBienesUseCase;
import com.jcaa.usersmanagement.application.port.in.GetBienByIdUseCase;
import com.jcaa.usersmanagement.application.port.in.UpdateBienUseCase;
import com.jcaa.usersmanagement.application.port.in.ConsultarSolicitudesPendientesUseCase;
import com.jcaa.usersmanagement.application.port.in.ConsultarOrdenesCompraMesUseCase;
import com.jcaa.usersmanagement.application.port.in.ConsultarBienesDisponiblesUseCase;
import com.jcaa.usersmanagement.application.port.in.ConsultarProveedoresCotizacionUseCase;
import com.jcaa.usersmanagement.application.port.in.ConsultarHistorialComprasPorCentroCostoUseCase;
import com.jcaa.usersmanagement.application.port.in.ConsultarSolicitudesAutorizadasPorAreaUseCase;

import com.jcaa.usersmanagement.application.service.CreateUserService;
import com.jcaa.usersmanagement.application.service.DeleteUserService;
import com.jcaa.usersmanagement.application.service.EmailNotificationService;
import com.jcaa.usersmanagement.application.service.GetAllUsersService;
import com.jcaa.usersmanagement.application.service.GetUserByIdService;
import com.jcaa.usersmanagement.application.service.LoginService;
import com.jcaa.usersmanagement.application.service.UpdateUserService;

import com.jcaa.usersmanagement.application.service.CreateBienService;
import com.jcaa.usersmanagement.application.service.DeleteBienService;
import com.jcaa.usersmanagement.application.service.GetAllBienesService;
import com.jcaa.usersmanagement.application.service.GetBienByIdService;
import com.jcaa.usersmanagement.application.service.UpdateBienService;
import com.jcaa.usersmanagement.application.service.ConsultarSolicitudesPendientesService;
import com.jcaa.usersmanagement.application.service.ConsultarOrdenesCompraMesService;
import com.jcaa.usersmanagement.application.service.ConsultarBienesDisponiblesService;
import com.jcaa.usersmanagement.application.service.ConsultarProveedoresCotizacionService;
import com.jcaa.usersmanagement.application.service.ConsultarHistorialComprasPorCentroCostoService;
import com.jcaa.usersmanagement.application.service.ConsultarSolicitudesAutorizadasPorAreaService;
import com.jcaa.usersmanagement.application.service.NotificacionInformeCeaService;

import com.jcaa.usersmanagement.infrastructure.adapter.email.JavaMailEmailSenderAdapter;
import com.jcaa.usersmanagement.infrastructure.adapter.email.SmtpConfig;
import com.jcaa.usersmanagement.infrastructure.adapter.persistence.config.DatabaseConfig;
import com.jcaa.usersmanagement.infrastructure.adapter.persistence.config.DatabaseConnectionFactory;
import com.jcaa.usersmanagement.infrastructure.adapter.persistence.repository.UserRepositoryMySQL;
import com.jcaa.usersmanagement.infrastructure.adapter.persistence.repository.BienRepositoryMySQL;
import com.jcaa.usersmanagement.infrastructure.adapter.persistence.repository.ConsultasCeaMySQLRepository;

import com.jcaa.usersmanagement.infrastructure.entrypoint.desktop.controller.UserController;
import com.jcaa.usersmanagement.infrastructure.entrypoint.desktop.controller.BienController;

import com.jcaa.usersmanagement.application.service.ExportacionConsultasService;

import com.jcaa.usersmanagement.application.port.out.export.ExportStrategy;

import com.jcaa.usersmanagement.infrastructure.adapter.export.JsonExportStrategy;
import com.jcaa.usersmanagement.infrastructure.adapter.export.ExcelExportStrategy;
import com.jcaa.usersmanagement.infrastructure.adapter.export.PdfExportStrategy;

import java.util.List;

import java.sql.Connection;
import jakarta.validation.Validator;

public final class DependencyContainer {

    private static final String DB_HOST = "db.host";
    private static final String DB_PORT = "db.port";
    private static final String DB_NAME = "db.name";
    private static final String DB_USER = "db.username";
    private static final String DB_PASSWORD = "db.password";

    private static final String SMTP_HOST = "smtp.host";
    private static final String SMTP_PORT = "smtp.port";
    private static final String SMTP_USER = "smtp.username";
    private static final String SMTP_PASSWORD = "smtp.password";
    private static final String SMTP_FROM = "smtp.from.address";
    private static final String SMTP_FROM_NAME = "smtp.from.name";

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

    public DependencyContainer() {
        final AppProperties properties = new AppProperties();

        final Connection userConnection = buildDatabaseConnection(properties);
        final UserRepositoryMySQL userRepository =
                new UserRepositoryMySQL(userConnection);

        final Connection bienConnection = buildDatabaseConnection(properties);
        final BienRepositoryMySQL bienRepository =
                new BienRepositoryMySQL(bienConnection);
        // Consultas CEA
        final ConsultasCeaMySQLRepository consultasCeaRepository =
                new ConsultasCeaMySQLRepository(bienConnection);

        this.consultarSolicitudesPendientesUseCase =
                new ConsultarSolicitudesPendientesService(consultasCeaRepository);

        this.consultarOrdenesCompraMesUseCase =
                new ConsultarOrdenesCompraMesService(consultasCeaRepository);

        this.consultarBienesDisponiblesUseCase =
                new ConsultarBienesDisponiblesService(consultasCeaRepository);

        this.consultarProveedoresCotizacionUseCase =
                new ConsultarProveedoresCotizacionService(consultasCeaRepository);

        this.consultarHistorialComprasPorCentroCostoUseCase =
                new ConsultarHistorialComprasPorCentroCostoService(consultasCeaRepository);

        this.consultarSolicitudesAutorizadasPorAreaUseCase =
                new ConsultarSolicitudesAutorizadasPorAreaService(consultasCeaRepository);

        // Estrategias de exportación de consultas CEA
        final List<ExportStrategy> exportStrategies = List.of(
                new JsonExportStrategy(),
                new ExcelExportStrategy(),
                new PdfExportStrategy()
        );

// Servicio selector de estrategias
        this.exportacionConsultasService =
                new ExportacionConsultasService(exportStrategies);

        final JavaMailEmailSenderAdapter emailSender =
                new JavaMailEmailSenderAdapter(buildSmtpConfig(properties));
        final EmailNotificationService emailNotification =
                new EmailNotificationService(emailSender);
        this.notificacionInformeCeaService =
                new NotificacionInformeCeaService(emailSender);

        final Validator validator = ValidatorProvider.buildValidator();

        // Casos de uso de User
        final CreateUserUseCase createUserUseCase =
                new CreateUserService(
                        userRepository, userRepository, emailNotification, validator);

        final UpdateUserUseCase updateUserUseCase =
                new UpdateUserService(
                        userRepository, userRepository, userRepository,
                        emailNotification, validator);

        final DeleteUserUseCase deleteUserUseCase =
                new DeleteUserService(userRepository, userRepository, validator);

        final GetUserByIdUseCase getUserByIdUseCase =
                new GetUserByIdService(userRepository, validator);

        final GetAllUsersUseCase getAllUsersUseCase =
                new GetAllUsersService(userRepository);

        final LoginUseCase loginUseCase =
                new LoginService(userRepository, validator);

        this.userController =
                new UserController(
                        createUserUseCase,
                        updateUserUseCase,
                        deleteUserUseCase,
                        getUserByIdUseCase,
                        getAllUsersUseCase,
                        loginUseCase);

        // Casos de uso de Bien
        final CreateBienUseCase createBienUseCase =
                new CreateBienService(bienRepository, validator);

        final UpdateBienUseCase updateBienUseCase =
                new UpdateBienService(bienRepository, bienRepository, validator);

        final DeleteBienUseCase deleteBienUseCase =
                new DeleteBienService(bienRepository, bienRepository, validator);

        final GetBienByIdUseCase getBienByIdUseCase =
                new GetBienByIdService(bienRepository, validator);

        final GetAllBienesUseCase getAllBienesUseCase =
                new GetAllBienesService(bienRepository);

        this.bienController =
                new BienController(
                        createBienUseCase,
                        updateBienUseCase,
                        deleteBienUseCase,
                        getBienByIdUseCase,
                        getAllBienesUseCase);
    }

    public UserController userController() {
        return userController;
    }

    public BienController bienController() {
        return bienController;
    }

    public ConsultarSolicitudesPendientesUseCase consultarSolicitudesPendientesUseCase() {
        return consultarSolicitudesPendientesUseCase;
    }

    public ConsultarOrdenesCompraMesUseCase consultarOrdenesCompraMesUseCase() {
        return consultarOrdenesCompraMesUseCase;
    }

    public ConsultarBienesDisponiblesUseCase consultarBienesDisponiblesUseCase() {
        return consultarBienesDisponiblesUseCase;
    }

    public ConsultarProveedoresCotizacionUseCase consultarProveedoresCotizacionUseCase() {
        return consultarProveedoresCotizacionUseCase;
    }

    public ConsultarHistorialComprasPorCentroCostoUseCase consultarHistorialComprasPorCentroCostoUseCase() {
        return consultarHistorialComprasPorCentroCostoUseCase;
    }

    public ConsultarSolicitudesAutorizadasPorAreaUseCase consultarSolicitudesAutorizadasPorAreaUseCase() {
        return consultarSolicitudesAutorizadasPorAreaUseCase;
    }

    public NotificacionInformeCeaService notificacionInformeCeaService() {
        return notificacionInformeCeaService;
    }

    public ExportacionConsultasService exportacionConsultasService() {
        return exportacionConsultasService;
    }

    private static Connection buildDatabaseConnection(
            final AppProperties properties) {

        final DatabaseConfig config =
                new DatabaseConfig(
                        properties.get(DB_HOST),
                        properties.getInt(DB_PORT),
                        properties.get(DB_NAME),
                        properties.get(DB_USER),
                        properties.get(DB_PASSWORD));

        return DatabaseConnectionFactory.createConnection(config);
    }

    private static SmtpConfig buildSmtpConfig(
            final AppProperties properties) {

        return new SmtpConfig(
                properties.get(SMTP_HOST),
                properties.getInt(SMTP_PORT),
                properties.get(SMTP_USER),
                properties.get(SMTP_PASSWORD),
                properties.get(SMTP_FROM),
                properties.get(SMTP_FROM_NAME));
    }
}