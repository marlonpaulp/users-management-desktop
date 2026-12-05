package com.jcaa.usersmanagement.application.port.in;

import java.util.List;
import java.util.Map;

public interface ConsultarSolicitudesAutorizadasPorAreaUseCase {

    List<Map<String, Object>> ejecutar(Long areaId);
}
