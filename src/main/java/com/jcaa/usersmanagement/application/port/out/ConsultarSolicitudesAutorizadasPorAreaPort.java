package com.jcaa.usersmanagement.application.port.out;

import java.util.List;
import java.util.Map;

public interface ConsultarSolicitudesAutorizadasPorAreaPort {

    List<Map<String, Object>> consultarSolicitudesAutorizadasPorArea(
            Long areaId
    );
}
