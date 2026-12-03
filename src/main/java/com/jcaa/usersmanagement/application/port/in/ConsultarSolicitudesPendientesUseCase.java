package com.jcaa.usersmanagement.application.port.in;

import java.util.List;
import java.util.Map;

public interface ConsultarSolicitudesPendientesUseCase {

    List<Map<String, Object>> ejecutar();
}
