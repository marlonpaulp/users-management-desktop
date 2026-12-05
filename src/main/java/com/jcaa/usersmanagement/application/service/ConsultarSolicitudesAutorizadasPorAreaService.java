package com.jcaa.usersmanagement.application.service;

import com.jcaa.usersmanagement.application.port.in.ConsultarSolicitudesAutorizadasPorAreaUseCase;
import com.jcaa.usersmanagement.application.port.out.ConsultarSolicitudesAutorizadasPorAreaPort;

import java.util.List;
import java.util.Map;

public final class ConsultarSolicitudesAutorizadasPorAreaService
        implements ConsultarSolicitudesAutorizadasPorAreaUseCase {

    private final ConsultarSolicitudesAutorizadasPorAreaPort port;

    public ConsultarSolicitudesAutorizadasPorAreaService(
            final ConsultarSolicitudesAutorizadasPorAreaPort port) {
        this.port = port;
    }

    @Override
    public List<Map<String, Object>> ejecutar(final Long areaId) {

        if (areaId == null || areaId <= 0) {
            throw new IllegalArgumentException(
                    "El identificador del área debe ser positivo."
            );
        }

        return port.consultarSolicitudesAutorizadasPorArea(areaId);
    }
}
