package com.jcaa.usersmanagement.application.service;

import com.jcaa.usersmanagement.application.port.in.ConsultarBienesDisponiblesUseCase;
import com.jcaa.usersmanagement.application.port.out.ConsultarBienesDisponiblesPort;

import java.util.List;
import java.util.Map;

public final class ConsultarBienesDisponiblesService
        implements ConsultarBienesDisponiblesUseCase {

    private final ConsultarBienesDisponiblesPort consultarBienesDisponiblesPort;

    public ConsultarBienesDisponiblesService(
            final ConsultarBienesDisponiblesPort consultarBienesDisponiblesPort) {
        this.consultarBienesDisponiblesPort = consultarBienesDisponiblesPort;
    }

    @Override
    public List<Map<String, Object>> ejecutar() {
        return consultarBienesDisponiblesPort.consultarBienesDisponibles();
    }
}
