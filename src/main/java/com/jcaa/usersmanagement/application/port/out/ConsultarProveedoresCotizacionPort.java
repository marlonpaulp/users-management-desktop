
package com.jcaa.usersmanagement.application.port.out;

import java.util.List;
import java.util.Map;

public interface ConsultarProveedoresCotizacionPort {

    List<Map<String, Object>> consultarProveedoresPorSolicitud(
            Long solicitudId
    );
}