package com.jcaa.usersmanagement.application.service;

import com.jcaa.usersmanagement.application.port.in.ConsultarHistorialComprasPorCentroCostoUseCase;
import com.jcaa.usersmanagement.application.port.out.ConsultarHistorialComprasPorCentroCostoPort;

import java.util.List;
import java.util.Map;

public final class ConsultarHistorialComprasPorCentroCostoService
        implements ConsultarHistorialComprasPorCentroCostoUseCase {

    private final ConsultarHistorialComprasPorCentroCostoPort port;

    public ConsultarHistorialComprasPorCentroCostoService(
            final ConsultarHistorialComprasPorCentroCostoPort port) {
        this.port = port;
    }

    @Override
    public List<Map<String, Object>> ejecutar(final Long centroCostoId) {

        if (centroCostoId == null || centroCostoId <= 0) {
            throw new IllegalArgumentException(
                    "El identificador del centro de costo debe ser positivo."
            );
        }

        return port.consultarHistorialComprasPorCentroCosto(centroCostoId);
    }
}