package com.jcaa.usersmanagement.application.port.out;

import java.util.List;
import java.util.Map;

public interface ConsultarHistorialComprasPorCentroCostoPort {

    List<Map<String, Object>> consultarHistorialComprasPorCentroCosto(
            Long centroCostoId
    );
}