package com.jcaa.usersmanagement.application.service;

import com.jcaa.usersmanagement.application.port.in.ConsultarSolicitudesPendientesUseCase;
import com.jcaa.usersmanagement.application.port.out.ConsultarSolicitudesPendientesPort;

import java.util.List;
import java.util.Map;

import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public final class ConsultarSolicitudesPendientesService
        implements ConsultarSolicitudesPendientesUseCase {

    private final ConsultarSolicitudesPendientesPort consultarSolicitudesPendientesPort;

    @Override
    public List<Map<String, Object>> ejecutar() {
        return consultarSolicitudesPendientesPort.consultarSolicitudesPendientes();
    }
}
