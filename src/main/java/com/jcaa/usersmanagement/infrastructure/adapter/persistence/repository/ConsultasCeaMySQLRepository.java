package com.jcaa.usersmanagement.infrastructure.adapter.persistence.repository;

import com.jcaa.usersmanagement.application.port.out.ConsultarSolicitudesPendientesPort;
import com.jcaa.usersmanagement.infrastructure.adapter.persistence.exception.PersistenceException;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public final class ConsultasCeaMySQLRepository
        implements ConsultarSolicitudesPendientesPort {

    private static final String SQL_SOLICITUDES_PENDIENTES =
            "SELECT "
                    + "sc.numero_solicitud, "
                    + "sc.fecha_solicitud, "
                    + "sc.estado, "
                    + "e.nombre AS empleado_responsable, "
                    + "a.nombre AS area, "
                    + "b.codigo AS codigo_bien, "
                    + "b.nombre AS nombre_bien, "
                    + "ds.cantidad_solicitada, "
                    + "ds.unidad_medida, "
                    + "ds.valor_unitario, "
                    + "ds.subtotal "
                    + "FROM solicitudes_compra sc "
                    + "INNER JOIN detalle_solicitud ds "
                    + "ON ds.solicitud_id = sc.id "
                    + "INNER JOIN bienes b "
                    + "ON b.id = ds.bien_id "
                    + "INNER JOIN empleados e "
                    + "ON e.id = sc.empleado_responsable_id "
                    + "INNER JOIN areas a "
                    + "ON a.id = e.area_id "
                    + "WHERE sc.estado = ? "
                    + "ORDER BY sc.fecha_solicitud DESC";

    private final Connection connection;

    @Override
    public List<Map<String, Object>> consultarSolicitudesPendientes() {

        final List<Map<String, Object>> resultados = new ArrayList<>();

        try (PreparedStatement statement =
                     connection.prepareStatement(SQL_SOLICITUDES_PENDIENTES)) {

            statement.setString(1, "PENDIENTE");

            try (ResultSet resultSet = statement.executeQuery()) {

                while (resultSet.next()) {

                    final Map<String, Object> fila = new LinkedHashMap<>();

                    fila.put("numero_solicitud",
                            resultSet.getString("numero_solicitud"));

                    fila.put("fecha_solicitud",
                            resultSet.getDate("fecha_solicitud"));

                    fila.put("estado",
                            resultSet.getString("estado"));

                    fila.put("empleado_responsable",
                            resultSet.getString("empleado_responsable"));

                    fila.put("area",
                            resultSet.getString("area"));

                    fila.put("codigo_bien",
                            resultSet.getString("codigo_bien"));

                    fila.put("nombre_bien",
                            resultSet.getString("nombre_bien"));

                    fila.put("cantidad_solicitada",
                            resultSet.getBigDecimal("cantidad_solicitada"));

                    fila.put("unidad_medida",
                            resultSet.getString("unidad_medida"));

                    fila.put("valor_unitario",
                            resultSet.getBigDecimal("valor_unitario"));

                    fila.put("subtotal",
                            resultSet.getBigDecimal("subtotal"));

                    resultados.add(fila);
                }
            }

            return resultados;

        } catch (final SQLException exception) {
            throw PersistenceException.becauseCeaQueryFailed(exception);
        }
    }
}
