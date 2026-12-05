# users-menagement-desktop-hezagonal-ddd
Ejemplo de una aplicación Desktop que hace CRUDL y control de acceso de Usuarios, escrita en Java,  arquitectura Hexagonal y enfoque DDD, usando buenas practicas y Clean code

### Consulta 1. Solicitudes de compra pendientes

**Enunciado:**

Consultar las solicitudes de compras pendientes junto con los detalles de los bienes solicitados.

**Descripción:**

Permite consultar las solicitudes de compra que se encuentran pendientes, mostrando información de la solicitud, el empleado responsable, el área correspondiente y los bienes solicitados.

**Tablas relacionadas:**

- solicitudes_compra
- detalle_solicitud
- bienes
- empleados
- areas

**Filtro aplicado:**

Estado de la solicitud: PENDIENTE.

**Resultado esperado:**

Mostrar las solicitudes pendientes con sus respectivos bienes, cantidades y valores.

**Resultado obtenido:**

Se verificó la solicitud SOL-004, correspondiente al empleado Carlos Mendoza, del área Administrativa, con el bien CEA-002 (Silla ergonómica).

**Validación:**

Consulta ejecutada correctamente contra TiDB Cloud.

### Consulta 2. Órdenes de compra del mes actual

**Enunciado:**

Consultar las órdenes de compra del mes actual junto con el proveedor y el total de órdenes y monto mensual.

**Descripción:**

Permite consultar las órdenes de compra generadas durante el mes actual, identificando los proveedores, los estados de las órdenes y los montos correspondientes.

**Tablas relacionadas:**

- ordenes_compra
- proveedores

**Filtro aplicado:**

Rango de fechas correspondiente al mes actual.

**Resultado esperado:**

Mostrar las órdenes de compra del mes, los datos de sus proveedores, el número total de órdenes y el monto acumulado mensual.

**Resultado obtenido:**

Se verificó la orden OC-004, correspondiente al proveedor Muebles y Oficinas del Caribe S.A.S., por un valor de $1.200.000.

Total de órdenes: 1.

Monto mensual: $1.200.000.

**Validación:**

Consulta ejecutada correctamente contra TiDB Cloud.

### Consulta 3. Bienes disponibles en inventario

**Enunciado:**

Consultar los bienes que se encuentran disponibles en el inventario institucional.

**Descripción:**

Permite identificar los bienes disponibles, mostrando su código, nombre, descripción, tipo, clasificación, unidad de medida, valor unitario y estado.

**Tabla relacionada:**

- bienes

**Filtro aplicado:**

estado = DISPONIBLE.

**Ordenamiento:**

Nombre del bien en orden ascendente.

**Resultado esperado:**

Mostrar todos los bienes que se encuentran disponibles en inventario.

**Resultado obtenido:**

Se encontraron tres registros:

1. CEA-003 - Computador portátil: $2.500.000.
2. CEA-004 - Resma de papel: $20.000.
3. CEA-002 - Silla ergonómica: $450.000.

**Validación:**

Consulta ejecutada correctamente contra TiDB Cloud mediante PreparedStatement.

### Consulta 4. Proveedores que cotizaron para una solicitud específica

**Enunciado:**

Identificar los proveedores que presentaron cotizaciones para una solicitud de compra, junto con sus precios.

**Descripción:**

Permite consultar los proveedores que participaron en el proceso de cotización de una solicitud específica, mostrando los bienes cotizados, las cantidades y los precios ofrecidos.

**Tablas relacionadas:**

- cotizaciones
- proveedores
- detalle_cotizacion
- detalle_solicitud
- bienes

**Filtro aplicado:**

Identificador de la solicitud de compra.

**Dato utilizado para la prueba:**

Solicitud ID: 1.

**Resultado esperado:**

Mostrar los proveedores que presentaron cotizaciones para la solicitud seleccionada, incluyendo los precios unitarios y subtotales.

**Resultado obtenido:**

Se encontraron dos cotizaciones:

1. COT-001 - Muebles y Oficinas del Caribe S.A.S.
    - Silla ergonómica.
    - Precio: $450.000.

2. COT-002 - Suministros Integrales S.A.S.
    - Silla ergonómica.
    - Precio: $470.000.

**Validación:**

Consulta ejecutada correctamente desde la aplicación Java, conectada a TiDB Cloud mediante JDBC y PreparedStatement.

### Consulta 5. Historial de compras por centro de costo
Enunciado:

Consultar el historial de compras asociado a un centro de costo específico, mostrando las solicitudes, órdenes de compra, proveedores, bienes adquiridos, cantidades, valores unitarios, subtotales y total acumulado de compras del centro de costo.

Parámetro de entrada:
- centroCostoId: identificador del centro de costo que se desea consultar.
- Tipo de dato: Long.
- Validación: debe ser un valor positivo.
  Tablas relacionadas:
- centros_costo
- solicitudes_compra
- ordenes_compra
- proveedores
- detalle_orden_compra
- bienes

  Filtros aplicados:

WHERE cc.id = ?

Resultado esperado:

Al consultar el centro de costo con identificador 1, se deben obtener dos registros y un total acumulado de compras de $1.650.000.