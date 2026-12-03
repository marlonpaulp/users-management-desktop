package com.jcaa.usersmanagement.application.service;

import com.jcaa.usersmanagement.application.port.in.ConsultarOrdenesCompraMesUseCase;
import com.jcaa.usersmanagement.application.port.out.ConsultarOrdenesCompraMesPort;

import java.util.List;
import java.util.Map;

public final class ConsultarOrdenesCompraMesService
        implements ConsultarOrdenesCompraMesUseCase {

    private final ConsultarOrdenesCompraMesPort consultarOrdenesCompraMesPort;

    public ConsultarOrdenesCompraMesService(
            final ConsultarOrdenesCompraMesPort consultarOrdenesCompraMesPort) {
        this.consultarOrdenesCompraMesPort = consultarOrdenesCompraMesPort;
    }

    @Override
    public List<Map<String, Object>> ejecutar() {
        return consultarOrdenesCompraMesPort.consultarOrdenesCompraMes();
    }
}
