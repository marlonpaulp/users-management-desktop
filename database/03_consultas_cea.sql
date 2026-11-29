
-- ============================================================
-- PROYECTO: CEA BIENES Y SUMINISTROS
-- ARCHIVO: 03_consultas_cea.sql
-- DESCRIPCION: Consultas SQL requeridas para el examen final
-- MOTOR: MySQL Compatible - TiDB Cloud
-- ============================================================

USE cea_bienes_suministros;


-- ============================================================
-- CONSULTA 1
-- Solicitudes de compra pendientes con sus bienes y detalles
-- ============================================================

SELECT
    s.numero_solicitud,
    s.fecha_solicitud,
    e.nombre AS responsable,
    cc.codigo AS centro_costo,
    b.codigo AS codigo_bien,
    b.nombre AS bien,
    ds.cantidad_solicitada,
    ds.unidad_medida,
    ds.valor_unitario,
    ds.subtotal,
    s.estado
FROM solicitudes_compra s
INNER JOIN empleados e
    ON s.empleado_responsable_id = e.id
INNER JOIN centros_costo cc
    ON s.centro_costo_id = cc.id
INNER JOIN detalle_solicitud ds
    ON s.id = ds.solicitud_id
INNER JOIN bienes b
    ON ds.bien_id = b.id
WHERE s.estado = 'PENDIENTE'
ORDER BY s.fecha_solicitud DESC;


-- ============================================================
-- CONSULTA 2
-- Ordenes de compra generadas durante noviembre de 2026,
-- incluyendo proveedor, solicitud y monto
-- ============================================================

SELECT
    oc.numero_orden,
    oc.fecha_orden,
    oc.fecha_entrega,
    p.nombre AS proveedor,
    p.nit,
    s.numero_solicitud,
    oc.monto_total,
    oc.estado
FROM ordenes_compra oc
INNER JOIN proveedores p
    ON oc.proveedor_id = p.id
INNER JOIN solicitudes_compra s
    ON oc.solicitud_id = s.id
WHERE oc.fecha_orden >= '2026-11-01'
  AND oc.fecha_orden < '2026-12-01'
ORDER BY oc.fecha_orden DESC;


-- ============================================================
-- CONSULTA 3
-- Proveedores que cotizaron para una solicitud especifica
-- Ejemplo: SOL-001
-- ============================================================

SELECT
    s.numero_solicitud,
    c.numero_cotizacion,
    p.nombre AS proveedor,
    p.nit,
    c.fecha_solicitud,
    c.fecha_respuesta,
    c.valor_total,
    c.estado
FROM cotizaciones c
INNER JOIN solicitudes_compra s
    ON c.solicitud_id = s.id
INNER JOIN proveedores p
    ON c.proveedor_id = p.id
WHERE s.numero_solicitud = 'SOL-001'
ORDER BY c.valor_total ASC;


-- ============================================================
-- CONSULTA 4
-- Historial de compras del centro de costos CC-001
-- durante el tercer trimestre de 2026
-- Periodo: julio a septiembre de 2026
-- ============================================================

SELECT
    cc.codigo AS centro_costo,
    cc.nombre AS nombre_centro_costo,
    oc.numero_orden,
    oc.fecha_orden,
    p.nombre AS proveedor,
    s.numero_solicitud,
    oc.monto_total,
    oc.estado
FROM ordenes_compra oc
INNER JOIN solicitudes_compra s
    ON oc.solicitud_id = s.id
INNER JOIN centros_costo cc
    ON s.centro_costo_id = cc.id
INNER JOIN proveedores p
    ON oc.proveedor_id = p.id
WHERE cc.codigo = 'CC-001'
  AND oc.fecha_orden >= '2026-07-01'
  AND oc.fecha_orden < '2026-10-01'
ORDER BY oc.fecha_orden DESC;


-- ============================================================
-- CONSULTA 5
-- Tiempo promedio de respuesta de los proveedores
-- Se calcula la diferencia entre solicitud y respuesta
-- ============================================================

SELECT
    p.nombre AS proveedor,
    COUNT(c.id) AS total_cotizaciones,
    ROUND(
        AVG(
            TIMESTAMPDIFF(
                HOUR,
                c.fecha_solicitud,
                c.fecha_respuesta
            )
        ),
        2
    ) AS promedio_horas_respuesta
FROM cotizaciones c
INNER JOIN proveedores p
    ON c.proveedor_id = p.id
WHERE c.fecha_respuesta IS NOT NULL
GROUP BY p.id, p.nombre
ORDER BY promedio_horas_respuesta ASC;


-- ============================================================
-- FIN DEL ARCHIVO
-- ============================================================
