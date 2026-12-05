package com.jcaa.usersmanagement.application.service;

import com.jcaa.usersmanagement.application.port.out.EmailSenderPort;
import com.jcaa.usersmanagement.domain.model.EmailDestinationModel;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Objects;

public final class NotificacionInformeCeaService {

    private final EmailSenderPort emailSender;

    public NotificacionInformeCeaService(
            final EmailSenderPort emailSender) {

        this.emailSender = Objects.requireNonNull(
                emailSender,
                "El servicio de correo es obligatorio."
        );
    }

    public void enviar(
            final String correoDestino,
            final String nombreDestino,
            final String titulo,
            final Path archivo) {

        Objects.requireNonNull(archivo, "El archivo es obligatorio.");

        if (!Files.isRegularFile(archivo) || !Files.isReadable(archivo)) {
            throw new IllegalArgumentException(
                    "El informe no existe o no se puede leer."
            );
        }

        final EmailDestinationModel mensaje =
                new EmailDestinationModel(
                        correoDestino,
                        nombreDestino,
                        "Informe CEA: " + titulo,
                        """
                        <html>
                        <body>
                            <h2>Informe del Sistema CEA</h2>
                            <p>Se adjunta el informe solicitado del sistema
                            de gestión de bienes y suministros.</p>
                            <p><strong>Informe:</strong> %s</p>
                            <p>El archivo se encuentra adjunto a este correo.</p>
                            <br>
                            <p>Sistema CEA - Bienes y Suministros</p>
                        </body>
                        </html>
                        """.formatted(titulo),
                        archivo
                );

        emailSender.send(mensaje);
    }
}
