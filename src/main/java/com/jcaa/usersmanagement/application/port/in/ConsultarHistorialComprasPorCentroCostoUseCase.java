package com.jcaa.usersmanagement.application.port.in;

import java.util.List;
import java.util.Map;

public interface ConsultarHistorialComprasPorCentroCostoUseCase {

    List<Map<String, Object>> ejecutar(Long centroCostoId);
}