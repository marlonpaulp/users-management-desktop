# users-menagement-desktop-hezagonal-ddd
Ejemplo de una aplicación Desktop que hace CRUDL y control de acceso de Usuarios, escrita en Java,  arquitectura Hexagonal y enfoque DDD, usando buenas practicas y Clean code


# Sistema de Gestión de Bienes y Suministros - CEA

Aplicación de escritorio desarrollada en Java para la gestión de usuarios, bienes y suministros, utilizando arquitectura hexagonal, enfoque DDD y buenas prácticas de desarrollo de software.

La aplicación permite realizar consultas sobre las solicitudes de compra, órdenes de compra, cotizaciones, historial de compras, autorizaciones e inventario institucional.

## Consultas CEA - Bienes y Suministros

### Consulta 1. Solicitudes de compra pendientes

**Enunciado:**

Consultar las solicitudes de compra pendientes junto con los detalles de los bienes solicitados.

**Descripción:**

Permite consultar las solicitudes de compra que se encuentran pendientes, mostrando información de la solicitud, el empleado responsable, el área correspondiente y los bienes solicitados.

**Tablas relacionadas:**

- solicitudes_compra
- detalle_solicitud
- bienes
- empleados
- areas

**Filtro aplicado:**

- Estado de la solicitud: PENDIENTE.

**Resultado esperado:**

Mostrar las solicitudes pendientes con sus respectivos bienes, cantidades y valores.

**Resultado obtenido:**

Se verificó la solicitud SOL-004, correspondiente al empleado Carlos Mendoza, del área Administrativa, con el bien CEA-002 (Silla ergonómica).

**Validación:**

Consulta ejecutada correctamente contra TiDB Cloud.

---

### Consulta 2. Órdenes de compra del mes actual

**Enunciado:**

Consultar las órdenes de compra del mes actual junto con el proveedor y el total de órdenes y monto mensual.

**Descripción:**

Permite consultar las órdenes de compra generadas durante el mes actual, identificando los proveedores, los estados de las órdenes y los montos correspondientes.

**Tablas relacionadas:**

- ordenes_compra
- proveedores

**Filtro aplicado:**

- Rango de fechas correspondiente al mes actual.

**Resultado esperado:**

Mostrar las órdenes de compra del mes, los datos de sus proveedores, el número total de órdenes y el monto acumulado mensual.

**Resultado obtenido:**

Se verificó la orden OC-004, correspondiente al proveedor Muebles y Oficinas del Caribe S.A.S., por un valor de $1.200.000.

- Total de órdenes: 1.
- Monto mensual: $1.200.000.

**Validación:**

Consulta ejecutada correctamente contra TiDB Cloud.

---

### Consulta 3. Proveedores que cotizaron para una solicitud específica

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

- Identificador de la solicitud de compra.

**Dato utilizado para la prueba:**

- Solicitud ID: 1.

**Resultado esperado:**

Mostrar los proveedores que presentaron cotizaciones para la solicitud seleccionada, incluyendo los precios unitarios y subtotales.

**Resultado obtenido:**

Se encontraron dos cotizaciones:

1. COT-001 - Muebles y Oficinas del Caribe S.A.S.
    - Bien: Silla ergonómica.
    - Precio: $450.000.

2. COT-002 - Suministros Integrales S.A.S.
    - Bien: Silla ergonómica.
    - Precio: $470.000.

**Validación:**

Consulta ejecutada correctamente desde la aplicación Java, conectada a TiDB Cloud mediante JDBC y PreparedStatement.

---

### Consulta 4. Historial de compras por centro de costo

**Enunciado:**

Consultar el historial de compras asociado a un centro de costo específico, mostrando las solicitudes, órdenes de compra, proveedores, bienes adquiridos, cantidades, valores unitarios, subtotales y total acumulado de compras del centro de costo.

**Parámetro de entrada:**

- centroCostoId: identificador del centro de costo que se desea consultar.
- Tipo de dato: Long.
- Validación: debe ser un valor positivo.

**Tablas relacionadas:**

- centros_costo
- solicitudes_compra
- ordenes_compra
- proveedores
- detalle_orden_compra
- bienes

**Filtro aplicado:**

- Identificador del centro de costo: cc.id = ?

**Resultado esperado:**

Al consultar el centro de costo con identificador 1, se deben obtener dos registros y un total acumulado de compras de $1.650.000.

**Resultado obtenido:**

Se encontraron dos registros asociados al centro de costo CC-001 (Administración General):

1. **SOL-005 - OC-004**
   - Fecha de solicitud: 2026-12-03.
   - Proveedor: Muebles y Oficinas del Caribe S.A.S.
   - Bien: CEA-004 (Resma de papel).
   - Cantidad solicitada: 60.
   - Cantidad despachada: 0.
   - Valor unitario: $20.000.
   - Subtotal y total de la orden: $1.200.000.

2. **SOL-001 - OC-001**
   - Fecha de solicitud: 2026-11-20.
   - Fecha de orden: 2026-11-25.
   - Proveedor: Muebles y Oficinas del Caribe S.A.S.
   - Bien: CEA-002 (Silla ergonómica).
   - Cantidad solicitada: 1.
   - Cantidad despachada: 0.
   - Valor unitario: $450.000.
   - Subtotal y total de la orden: $450.000.

**Total acumulado de compras del centro de costo: $1.650.000.**

**Validación:**

Consulta ejecutada correctamente desde la aplicación Java, conectada a TiDB Cloud mediante JDBC y PreparedStatement. Se comprobó el funcionamiento utilizando el identificador de centro de costo 1 y se obtuvieron dos registros.

---

### Consulta 5. Solicitudes de compra autorizadas por área

**Enunciado:**

Consultar las solicitudes de compra que se encuentran autorizadas, filtradas por un área específica, mostrando la información de la solicitud, el área, el empleado responsable y las autorizaciones aprobadas.

**Descripción:**

Permite identificar las solicitudes de compra que han completado su proceso de autorización, consultando la información del área responsable, el empleado que realizó la solicitud, el valor total y la cantidad de autorizaciones aprobadas.

**Tablas relacionadas:**

- solicitudes_compra
- empleados
- areas
- autorizaciones_solicitud

**Parámetro de entrada:**

- areaId: identificador del área que se desea consultar.
- Tipo de dato: Long.

**Filtros aplicados:**

- Estado de la solicitud: AUTORIZADA.
- Estado de la autorización: APROBADA.
- Identificador del área: area_id = ?

**Agrupamiento y ordenamiento:**

- Agrupamiento por solicitud, área y empleado responsable.
- Ordenamiento por fecha de solicitud descendente.
- Conteo de autorizaciones aprobadas.
- Fecha de la última autorización mediante MAX().

**Datos utilizados para las pruebas:**

Se realizaron pruebas con las siguientes áreas:

1. Área 1: Administrativa.
2. Área 2: Financiera.
3. Área 3: Tecnología.

**Resultado esperado:**

Mostrar las solicitudes autorizadas del área seleccionada, incluyendo el número de solicitud, fecha, área, empleado responsable, valor total, estado y cantidad de autorizaciones aprobadas.

**Resultado obtenido:**

Se verificaron los siguientes registros:

1. SOL-001 - Área Administrativa.
    - Empleado: Carlos Mendoza.
    - Valor total: $450.000.
    - Autorizaciones aprobadas: 2.

2. SOL-003 - Área Financiera.
    - Empleada: Laura Rodríguez.
    - Valor total: $800.000.
    - Autorizaciones aprobadas: 2.

3. SOL-002 - Área Tecnología.
    - Empleado: Andrés Pérez.
    - Valor total: $2.500.000.
    - Autorizaciones aprobadas: 2.

**Validación:**

Consulta ejecutada correctamente desde la aplicación Java, conectada a TiDB Cloud mediante JDBC y PreparedStatement. Se comprobó su funcionamiento utilizando los identificadores de las tres áreas.

---

### Consulta 6. Bienes disponibles en inventario

**Enunciado:**

Consultar los bienes que se encuentran disponibles en el inventario institucional.

**Descripción:**

Permite identificar los bienes disponibles, mostrando su código, nombre, descripción, tipo, clasificación, unidad de medida, valor unitario y estado.

**Tabla relacionada:**

- bienes

**Filtro aplicado:**

- estado = DISPONIBLE.

**Ordenamiento:**

- Nombre del bien en orden ascendente.

**Resultado esperado:**

Mostrar todos los bienes que se encuentran disponibles en inventario.

**Resultado obtenido:**

Se encontraron tres registros:

1. CEA-003 - Computador portátil: $2.500.000.
2. CEA-004 - Resma de papel: $20.000.
3. CEA-002 - Silla ergonómica: $450.000.

**Validación:**

Consulta ejecutada correctamente contra TiDB Cloud mediante PreparedStatement.

---

## Tecnologías utilizadas

- Java 17.
- Maven.
- JDBC.
- MySQL Connector/J.
- TiDB Cloud (MySQL Compatible).
- Arquitectura Hexagonal.
- Domain-Driven Design (DDD).
- PreparedStatement.
- Git y GitHub.

## Base de datos

**Nombre:** `cea_bienes_suministros`

La aplicación utiliza TiDB Cloud como motor de base de datos remoto, compatible con MySQL.

## Ejecución del proyecto

El proyecto se administra mediante Maven y puede ejecutarse desde IntelliJ IDEA o mediante la configuración correspondiente de la aplicación.


## Documentación de la base de datos

La base de datos del Sistema de Gestión de Bienes y Suministros
se encuentra documentada mediante los siguientes archivos:

### Diagrama entidad-relación físico (DER)

Representa gráficamente las entidades de la base de datos,
sus atributos y las relaciones entre las tablas.

**Ubicación:**

`database/documentation/MODELO ENTIDAD RELACION FISICO  - CEA BIENES SUMINISTRO.png`

### Modelo relacional

Contiene la estructura relacional de la base de datos,
incluyendo la definición de tablas, claves primarias
y relaciones mediante claves foráneas.

**Archivo:**

`database/01_modelo_relacional.sql`

### Datos iniciales

Contiene los registros iniciales utilizados para las
pruebas y validaciones del sistema.

**Archivo:**

`database/02_datos_iniciales.sql`

### Consultas SQL del sistema CEA

Contiene las consultas SQL utilizadas para las funcionalidades
de solicitudes, órdenes de compra, cotizaciones, historial
de compras, autorizaciones e inventario.

**Archivo:**

`database/03_consultas_cea.sql`

### Script de la base de datos

Contiene el script SQL exportado de la base de datos
cea_bienes_suministros utilizada en TiDB Cloud.

**Archivo:**

`database/scripts/cea_bienes_suministros.sql`

### Motor de base de datos

- Motor: TiDB Cloud.
- Compatibilidad: MySQL.
- Conexión desde Java: JDBC.
- Ejecución de consultas: PreparedStatement.