package com.jcaa.usersmanagement.application.service;

import com.jcaa.usersmanagement.application.port.in.ConsultarProveedoresCotizacionUseCase;
import com.jcaa.usersmanagement.application.port.out.ConsultarProveedoresCotizacionPort;

import java.util.List;
import java.util.Map;

public final class ConsultarProveedoresCotizacionService
        implements ConsultarProveedoresCotizacionUseCase {

    private final ConsultarProveedoresCotizacionPort port;

    public ConsultarProveedoresCotizacionService(
            final ConsultarProveedoresCotizacionPort port) {
        this.port = port;
    }

    @Override
    public List<Map<String, Object>> ejecutar(final Long solicitudId) {
        if (solicitudId == null || solicitudId <= 0) {
            throw new IllegalArgumentException(
                    "El identificador de la solicitud debe ser positivo."
            );
        }

        return port.consultarProveedoresPorSolicitud(solicitudId);
    }
}