package com.jcaa.usersmanagement.application.port.in;

import java.util.List;
import java.util.Map;

public interface ConsultarProveedoresCotizacionUseCase {

    List<Map<String, Object>> ejecutar(Long solicitudId);
}