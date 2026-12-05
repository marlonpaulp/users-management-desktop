package com.jcaa.usersmanagement.infrastructure.adapter.persistence.repository;

import com.jcaa.usersmanagement.application.port.out.ConsultarSolicitudesPendientesPort;
import com.jcaa.usersmanagement.application.port.out.ConsultarOrdenesCompraMesPort;
import com.jcaa.usersmanagement.application.port.out.ConsultarBienesDisponiblesPort;
import com.jcaa.usersmanagement.application.port.out.ConsultarProveedoresCotizacionPort;
import com.jcaa.usersmanagement.application.port.out.ConsultarHistorialComprasPorCentroCostoPort;
import com.jcaa.usersmanagement.application.port.out.ConsultarSolicitudesAutorizadasPorAreaPort;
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
        implements ConsultarSolicitudesPendientesPort,
        ConsultarOrdenesCompraMesPort,
        ConsultarBienesDisponiblesPort,
        ConsultarProveedoresCotizacionPort,
        ConsultarHistorialComprasPorCentroCostoPort,
        ConsultarSolicitudesAutorizadasPorAreaPort {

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

    private static final String SQL_ORDENES_COMPRA_MES =
            "SELECT "
                    + "oc.numero_orden, "
                    + "oc.fecha_orden, "
                    + "p.nit AS nit_proveedor, "
                    + "p.nombre AS proveedor, "
                    + "oc.estado, "
                    + "oc.monto_total, "
                    + "COUNT(*) OVER() AS total_ordenes_mes, "
                    + "SUM(oc.monto_total) OVER() AS monto_total_mes "
                    + "FROM ordenes_compra oc "
                    + "INNER JOIN proveedores p "
                    + "ON p.id = oc.proveedor_id "
                    + "WHERE oc.fecha_orden >= DATE_FORMAT(CURRENT_DATE(), '%Y-%m-01') "
                    + "AND oc.fecha_orden < DATE_ADD(LAST_DAY(CURRENT_DATE()), INTERVAL 1 DAY) "
                    + "ORDER BY oc.fecha_orden DESC";

    private static final String SQL_BIENES_DISPONIBLES =
            "SELECT "
                    + "id, "
                    + "codigo, "
                    + "nombre, "
                    + "descripcion, "
                    + "tipo, "
                    + "clasificacion, "
                    + "unidad_medida, "
                    + "valor_unitario, "
                    + "estado "
                    + "FROM bienes "
                    + "WHERE estado = ? "
                    + "ORDER BY nombre ASC";


    private static final String SQL_PROVEEDORES_COTIZACION =
            "SELECT "
                    + "c.solicitud_id, "
                    + "c.numero_cotizacion, "
                    + "c.fecha_solicitud, "
                    + "c.fecha_respuesta, "
                    + "c.estado AS estado_cotizacion, "
                    + "p.id AS proveedor_id, "
                    + "p.nit, "
                    + "p.nombre AS proveedor, "
                    + "p.telefono, "
                    + "p.email, "
                    + "b.codigo AS codigo_bien, "
                    + "b.nombre AS bien, "
                    + "dc.cantidad_cotizada, "
                    + "dc.valor_unitario AS precio_unitario, "
                    + "dc.subtotal, "
                    + "c.valor_total AS total_cotizacion "
                    + "FROM cotizaciones c "
                    + "INNER JOIN proveedores p "
                    + "ON c.proveedor_id = p.id "
                    + "INNER JOIN detalle_cotizacion dc "
                    + "ON c.id = dc.cotizacion_id "
                    + "INNER JOIN detalle_solicitud ds "
                    + "ON dc.detalle_solicitud_id = ds.id "
                    + "INNER JOIN bienes b "
                    + "ON ds.bien_id = b.id "
                    + "WHERE c.solicitud_id = ? "
                    + "ORDER BY p.nombre ASC, b.nombre ASC";

    private static final String SQL_HISTORIAL_COMPRAS_CENTRO_COSTO =
            "SELECT "
                    + "cc.id AS centro_costo_id, "
                    + "cc.codigo AS codigo_centro_costo, "
                    + "cc.nombre AS centro_costo, "
                    + "sc.numero_solicitud, "
                    + "sc.fecha_solicitud, "
                    + "oc.numero_orden, "
                    + "oc.fecha_orden, "
                    + "oc.estado AS estado_orden, "
                    + "p.nit AS nit_proveedor, "
                    + "p.nombre AS proveedor, "
                    + "b.codigo AS codigo_bien, "
                    + "b.nombre AS bien, "
                    + "doc.cantidad_solicitada, "
                    + "doc.cantidad_despachada, "
                    + "doc.unidad_medida, "
                    + "doc.valor_unitario, "
                    + "doc.subtotal AS subtotal_bien, "
                    + "oc.monto_total AS total_orden, "
                    + "( "
                    + "SELECT COALESCE(SUM(oc2.monto_total), 0) "
                    + "FROM ordenes_compra oc2 "
                    + "INNER JOIN solicitudes_compra sc2 "
                    + "ON oc2.solicitud_id = sc2.id "
                    + "WHERE sc2.centro_costo_id = cc.id "
                    + ") AS total_compras_centro "
                    + "FROM centros_costo cc "
                    + "INNER JOIN solicitudes_compra sc "
                    + "ON cc.id = sc.centro_costo_id "
                    + "INNER JOIN ordenes_compra oc "
                    + "ON sc.id = oc.solicitud_id "
                    + "INNER JOIN proveedores p "
                    + "ON oc.proveedor_id = p.id "
                    + "INNER JOIN detalle_orden_compra doc "
                    + "ON oc.id = doc.orden_compra_id "
                    + "INNER JOIN bienes b "
                    + "ON doc.bien_id = b.id "
                    + "WHERE cc.id = ? "
                    + "ORDER BY oc.fecha_orden DESC, oc.numero_orden";

    private static final String SQL_SOLICITUDES_AUTORIZADAS_POR_AREA = """
        SELECT
            sc.id AS solicitud_id,
            sc.numero_solicitud,
            sc.fecha_solicitud,
            a.id AS area_id,
            a.nombre AS area,
            e.nombre AS empleado_responsable,
            sc.valor_total,
            sc.estado AS estado_solicitud,
            COUNT(au.id) AS autorizaciones_aprobadas,
            MAX(au.fecha_autorizacion) AS fecha_ultima_autorizacion
        FROM solicitudes_compra sc
        INNER JOIN empleados e
            ON e.id = sc.empleado_responsable_id
        INNER JOIN areas a
            ON a.id = e.area_id
        INNER JOIN autorizaciones_solicitud au
            ON au.solicitud_id = sc.id
            AND au.estado = 'APROBADA'
        WHERE sc.estado = 'AUTORIZADA'
            AND a.id = ?
        GROUP BY
            sc.id,
            sc.numero_solicitud,
            sc.fecha_solicitud,
            a.id,
            a.nombre,
            e.nombre,
            sc.valor_total,
            sc.estado
        ORDER BY sc.fecha_solicitud DESC
        """;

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

    @Override
    public List<Map<String, Object>> consultarOrdenesCompraMes() {

        final List<Map<String, Object>> resultados = new ArrayList<>();

        try (PreparedStatement statement =
                     connection.prepareStatement(SQL_ORDENES_COMPRA_MES)) {

            try (ResultSet resultSet = statement.executeQuery()) {

                while (resultSet.next()) {

                    final Map<String, Object> fila = new LinkedHashMap<>();

                    fila.put("numero_orden",
                            resultSet.getString("numero_orden"));

                    fila.put("fecha_orden",
                            resultSet.getDate("fecha_orden"));

                    fila.put("nit_proveedor",
                            resultSet.getString("nit_proveedor"));

                    fila.put("proveedor",
                            resultSet.getString("proveedor"));

                    fila.put("estado",
                            resultSet.getString("estado"));

                    fila.put("monto_total",
                            resultSet.getBigDecimal("monto_total"));

                    fila.put("total_ordenes_mes",
                            resultSet.getLong("total_ordenes_mes"));

                    fila.put("monto_total_mes",
                            resultSet.getBigDecimal("monto_total_mes"));

                    resultados.add(fila);
                }
            }

            return resultados;

        } catch (final SQLException exception) {
            throw PersistenceException.becauseCeaQueryFailed(exception);
        }
    }

    @Override
    public List<Map<String, Object>> consultarBienesDisponibles() {

        final List<Map<String, Object>> resultados = new ArrayList<>();

        try (PreparedStatement statement =
                     connection.prepareStatement(SQL_BIENES_DISPONIBLES)) {

            statement.setString(1, "DISPONIBLE");

            try (ResultSet resultSet = statement.executeQuery()) {

                while (resultSet.next()) {

                    final Map<String, Object> fila = new LinkedHashMap<>();

                    fila.put("id", resultSet.getString("id"));
                    fila.put("codigo", resultSet.getString("codigo"));
                    fila.put("nombre", resultSet.getString("nombre"));
                    fila.put("descripcion", resultSet.getString("descripcion"));
                    fila.put("tipo", resultSet.getString("tipo"));
                    fila.put("clasificacion", resultSet.getString("clasificacion"));
                    fila.put("unidad_medida", resultSet.getString("unidad_medida"));
                    fila.put("valor_unitario",
                            resultSet.getBigDecimal("valor_unitario"));
                    fila.put("estado", resultSet.getString("estado"));

                    resultados.add(fila);
                }
            }

            return resultados;

        } catch (final SQLException exception) {
            throw PersistenceException.becauseCeaQueryFailed(exception);
        }
    }


    @Override
    public List<Map<String, Object>> consultarProveedoresPorSolicitud(
            final Long solicitudId) {

        final List<Map<String, Object>> resultados = new ArrayList<>();

        try (PreparedStatement statement =
                     connection.prepareStatement(SQL_PROVEEDORES_COTIZACION)) {

            statement.setLong(1, solicitudId);

            try (ResultSet resultSet = statement.executeQuery()) {

                while (resultSet.next()) {

                    final Map<String, Object> fila = new LinkedHashMap<>();

                    fila.put("solicitud_id",
                            resultSet.getLong("solicitud_id"));

                    fila.put("numero_cotizacion",
                            resultSet.getString("numero_cotizacion"));

                    fila.put("fecha_solicitud",
                            resultSet.getDate("fecha_solicitud"));

                    fila.put("fecha_respuesta",
                            resultSet.getDate("fecha_respuesta"));

                    fila.put("estado_cotizacion",
                            resultSet.getString("estado_cotizacion"));

                    fila.put("proveedor_id",
                            resultSet.getLong("proveedor_id"));

                    fila.put("nit",
                            resultSet.getString("nit"));

                    fila.put("proveedor",
                            resultSet.getString("proveedor"));

                    fila.put("telefono",
                            resultSet.getString("telefono"));

                    fila.put("email",
                            resultSet.getString("email"));

                    fila.put("codigo_bien",
                            resultSet.getString("codigo_bien"));

                    fila.put("bien",
                            resultSet.getString("bien"));

                    fila.put("cantidad_cotizada",
                            resultSet.getBigDecimal("cantidad_cotizada"));

                    fila.put("precio_unitario",
                            resultSet.getBigDecimal("precio_unitario"));

                    fila.put("subtotal",
                            resultSet.getBigDecimal("subtotal"));

                    fila.put("total_cotizacion",
                            resultSet.getBigDecimal("total_cotizacion"));

                    resultados.add(fila);
                }
            }

            return resultados;

        } catch (final SQLException exception) {
            throw PersistenceException.becauseCeaQueryFailed(exception);
        }
    }

    @Override
    public List<Map<String, Object>> consultarHistorialComprasPorCentroCosto(
            final Long centroCostoId) {

        final List<Map<String, Object>> resultados = new ArrayList<>();

        try (PreparedStatement statement =
                     connection.prepareStatement(SQL_HISTORIAL_COMPRAS_CENTRO_COSTO)) {

            statement.setLong(1, centroCostoId);

            try (ResultSet resultSet = statement.executeQuery()) {

                while (resultSet.next()) {

                    final Map<String, Object> fila = new LinkedHashMap<>();

                    fila.put("centro_costo_id",
                            resultSet.getLong("centro_costo_id"));

                    fila.put("codigo_centro_costo",
                            resultSet.getString("codigo_centro_costo"));

                    fila.put("centro_costo",
                            resultSet.getString("centro_costo"));

                    fila.put("numero_solicitud",
                            resultSet.getString("numero_solicitud"));

                    fila.put("fecha_solicitud",
                            resultSet.getDate("fecha_solicitud"));

                    fila.put("numero_orden",
                            resultSet.getString("numero_orden"));

                    fila.put("fecha_orden",
                            resultSet.getDate("fecha_orden"));

                    fila.put("estado_orden",
                            resultSet.getString("estado_orden"));

                    fila.put("nit_proveedor",
                            resultSet.getString("nit_proveedor"));

                    fila.put("proveedor",
                            resultSet.getString("proveedor"));

                    fila.put("codigo_bien",
                            resultSet.getString("codigo_bien"));

                    fila.put("bien",
                            resultSet.getString("bien"));

                    fila.put("cantidad_solicitada",
                            resultSet.getBigDecimal("cantidad_solicitada"));

                    fila.put("cantidad_despachada",
                            resultSet.getBigDecimal("cantidad_despachada"));

                    fila.put("unidad_medida",
                            resultSet.getString("unidad_medida"));

                    fila.put("valor_unitario",
                            resultSet.getBigDecimal("valor_unitario"));

                    fila.put("subtotal_bien",
                            resultSet.getBigDecimal("subtotal_bien"));

                    fila.put("total_orden",
                            resultSet.getBigDecimal("total_orden"));

                    fila.put("total_compras_centro",
                            resultSet.getBigDecimal("total_compras_centro"));

                    resultados.add(fila);
                }
            }

            return resultados;

        } catch (final SQLException exception) {
            throw PersistenceException.becauseCeaQueryFailed(exception);
        }
    }

    @Override
    public List<Map<String, Object>> consultarSolicitudesAutorizadasPorArea(
            final Long areaId) {

        final List<Map<String, Object>> resultados = new ArrayList<>();

        try (PreparedStatement statement =
                     connection.prepareStatement(SQL_SOLICITUDES_AUTORIZADAS_POR_AREA)) {

            statement.setLong(1, areaId);

            try (ResultSet resultSet = statement.executeQuery()) {
                while (resultSet.next()) {
                    final Map<String, Object> fila = new LinkedHashMap<>();

                    fila.put("solicitud_id", resultSet.getLong("solicitud_id"));
                    fila.put("numero_solicitud", resultSet.getString("numero_solicitud"));
                    fila.put("fecha_solicitud", resultSet.getDate("fecha_solicitud"));
                    fila.put("area_id", resultSet.getLong("area_id"));
                    fila.put("area", resultSet.getString("area"));
                    fila.put("empleado_responsable",
                            resultSet.getString("empleado_responsable"));
                    fila.put("valor_total", resultSet.getBigDecimal("valor_total"));
                    fila.put("estado_solicitud",
                            resultSet.getString("estado_solicitud"));
                    fila.put("autorizaciones_aprobadas",
                            resultSet.getLong("autorizaciones_aprobadas"));
                    fila.put("fecha_ultima_autorizacion",
                            resultSet.getTimestamp("fecha_ultima_autorizacion"));

                    resultados.add(fila);
                }
            }

        } catch (SQLException exception) {
            throw PersistenceException.becauseCeaQueryFailed(exception);
        }

        return resultados;
    }
}
