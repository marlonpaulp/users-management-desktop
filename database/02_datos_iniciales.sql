-- MySQL dump 10.13  Distrib 8.0.46, for Win64 (x86_64)
--
-- ------------------------------------------------------
-- Server version	8.0.11-TiDB-v7.5.6-serverless

/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!50503 SET NAMES utf8 */;
/*!40103 SET @OLD_TIME_ZONE=@@TIME_ZONE */;
/*!40103 SET TIME_ZONE='+00:00' */;
/*!40014 SET @OLD_UNIQUE_CHECKS=@@UNIQUE_CHECKS, UNIQUE_CHECKS=0 */;
/*!40014 SET @OLD_FOREIGN_KEY_CHECKS=@@FOREIGN_KEY_CHECKS, FOREIGN_KEY_CHECKS=0 */;
/*!40101 SET @OLD_SQL_MODE=@@SQL_MODE, SQL_MODE='NO_AUTO_VALUE_ON_ZERO' */;
/*!40111 SET @OLD_SQL_NOTES=@@SQL_NOTES, SQL_NOTES=0 */;

--
-- Dumping data for table `areas`
--

LOCK TABLES `areas` WRITE;
/*!40000 ALTER TABLE `areas` DISABLE KEYS */;
INSERT INTO `areas` VALUES (1,'Administrativa','Área administrativa de Educando S.A.'),(2,'Financiera','Área financiera de Educando S.A.'),(3,'Tecnología','Área de tecnología de Educando S.A.');
/*!40000 ALTER TABLE `areas` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Dumping data for table `autorizaciones_solicitud`
--

LOCK TABLES `autorizaciones_solicitud` WRITE;
/*!40000 ALTER TABLE `autorizaciones_solicitud` DISABLE KEYS */;
INSERT INTO `autorizaciones_solicitud` VALUES (1,1,30001,'JEFE_AREA','APROBADA','2026-11-28 09:00:00','Solicitud aprobada en el ejercicio académico'),(2,1,2,'DIRECTOR_FINANCIERO','APROBADA','2026-11-28 10:00:00','Aprobación financiera registrada en el ejercicio académico'),(3,2,30002,'JEFE_AREA','APROBADA','2026-11-28 09:00:00','Solicitud aprobada en el ejercicio académico'),(4,2,2,'DIRECTOR_FINANCIERO','APROBADA','2026-11-28 10:00:00','Aprobación financiera registrada en el ejercicio académico'),(5,3,30004,'JEFE_AREA','APROBADA','2026-11-28 09:00:00','Solicitud aprobada en el ejercicio académico'),(6,3,2,'DIRECTOR_FINANCIERO','APROBADA','2026-11-28 10:00:00','Aprobación financiera registrada en el ejercicio académico');
/*!40000 ALTER TABLE `autorizaciones_solicitud` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Dumping data for table `bienes`
--

LOCK TABLES `bienes` WRITE;
/*!40000 ALTER TABLE `bienes` DISABLE KEYS */;
INSERT INTO `bienes` VALUES ('002','CEA-002','Silla ergonómica','Silla para oficina administrativa','Mobiliario','DEVOLUTIVO','Unidad',450000.00,'DISPONIBLE'),('003','CEA-003','Computador portátil','Equipo portátil para actividades administrativas','Equipo tecnológico','DEVOLUTIVO','Unidad',2500000.00,'DISPONIBLE'),('004','CEA-004','Resma de papel','Papel tamaño carta para actividades administrativas','Suministros de oficina','CONSUMIBLE','Unidad',20000.00,'DISPONIBLE');
/*!40000 ALTER TABLE `bienes` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Dumping data for table `centros_costo`
--

LOCK TABLES `centros_costo` WRITE;
/*!40000 ALTER TABLE `centros_costo` DISABLE KEYS */;
INSERT INTO `centros_costo` VALUES (1,'CC-001','Administración General',1),(2,'CC-002','Gestión Financiera',2),(3,'CC-003','Soporte Tecnológico',3);
/*!40000 ALTER TABLE `centros_costo` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Dumping data for table `cotizaciones`
--

LOCK TABLES `cotizaciones` WRITE;
/*!40000 ALTER TABLE `cotizaciones` DISABLE KEYS */;
INSERT INTO `cotizaciones` VALUES (1,'COT-001',1,2,'2026-11-20','2026-11-21','RECIBIDA',450000.00,'Cotización de silla ergonómica'),(2,'COT-002',1,3,'2026-11-20','2026-11-22','RECIBIDA',470000.00,'Oferta alternativa de silla'),(3,'COT-003',2,1,'2026-11-21','2026-11-22','RECIBIDA',2500000.00,'Cotización de computador portátil'),(4,'COT-004',2,3,'2026-11-21','2026-11-23','RECIBIDA',2650000.00,'Oferta alternativa de computador'),(5,'COT-005',3,2,'2026-11-22','2026-11-23','RECIBIDA',800000.00,'Cotización de resmas de papel'),(6,'COT-006',3,3,'2026-11-22','2026-11-24','RECIBIDA',820000.00,'Oferta alternativa de suministros');
/*!40000 ALTER TABLE `cotizaciones` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Dumping data for table `detalle_cotizacion`
--

LOCK TABLES `detalle_cotizacion` WRITE;
/*!40000 ALTER TABLE `detalle_cotizacion` DISABLE KEYS */;
INSERT INTO `detalle_cotizacion` VALUES (1,1,1,1.00,450000.00,450000.00),(2,2,1,1.00,470000.00,470000.00),(3,3,2,1.00,2500000.00,2500000.00),(4,4,2,1.00,2650000.00,2650000.00),(5,5,3,40.00,20000.00,800000.00),(6,6,3,40.00,20500.00,820000.00);
/*!40000 ALTER TABLE `detalle_cotizacion` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Dumping data for table `detalle_entrada_almacen`
--

LOCK TABLES `detalle_entrada_almacen` WRITE;
/*!40000 ALTER TABLE `detalle_entrada_almacen` DISABLE KEYS */;
INSERT INTO `detalle_entrada_almacen` VALUES (1,1,'002',1.00,450000.00,450000.00,'ACEPTADO','Silla ergonómica recibida y revisada'),(2,2,'003',1.00,2500000.00,2500000.00,'ACEPTADO','Computador portátil recibido y revisado'),(3,3,'004',40.00,20000.00,800000.00,'ACEPTADO','Resmas de papel recibidas y revisadas');
/*!40000 ALTER TABLE `detalle_entrada_almacen` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Dumping data for table `detalle_orden_compra`
--

LOCK TABLES `detalle_orden_compra` WRITE;
/*!40000 ALTER TABLE `detalle_orden_compra` DISABLE KEYS */;
INSERT INTO `detalle_orden_compra` VALUES (1,1,1,'002',1.00,0.00,'Unidad',450000.00,450000.00),(2,2,2,'003',1.00,0.00,'Unidad',2500000.00,2500000.00),(3,3,3,'004',40.00,0.00,'Resma',20000.00,800000.00);
/*!40000 ALTER TABLE `detalle_orden_compra` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Dumping data for table `detalle_salida_almacen`
--

LOCK TABLES `detalle_salida_almacen` WRITE;
/*!40000 ALTER TABLE `detalle_salida_almacen` DISABLE KEYS */;
INSERT INTO `detalle_salida_almacen` VALUES (1,1,'002',1.00,'Unidad','Entrega de silla ergonómica a Administración'),(2,2,'003',1.00,'Unidad','Entrega de computador portátil a Tecnología'),(3,3,'004',40.00,'Resma','Entrega de resmas de papel a Gestión Financiera');
/*!40000 ALTER TABLE `detalle_salida_almacen` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Dumping data for table `detalle_solicitud`
--

LOCK TABLES `detalle_solicitud` WRITE;
/*!40000 ALTER TABLE `detalle_solicitud` DISABLE KEYS */;
INSERT INTO `detalle_solicitud` VALUES (1,1,'002',1.00,'Unidad',450000.00,450000.00),(2,2,'003',1.00,'Unidad',2500000.00,2500000.00),(3,3,'004',40.00,'Resma',20000.00,800000.00);
/*!40000 ALTER TABLE `detalle_solicitud` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Dumping data for table `empleados`
--

LOCK TABLES `empleados` WRITE;
/*!40000 ALTER TABLE `empleados` DISABLE KEYS */;
INSERT INTO `empleados` VALUES (1,'1001001001','Carlos Mendoza','carlos.mendoza@educando.com','Jefe Administrativo',1,1,NULL),(2,'1001001002','Laura Rodríguez','laura.rodriguez@educando.com','Directora Financiera',2,2,NULL),(3,'1001001003','Andrés Pérez','andres.perez@educando.com','Coordinador de Tecnología',3,3,NULL),(30001,'1001001004','María Fernanda Torres','maria.torres@cea.com','Jefa Administrativa',1,1,NULL),(30002,'1001001005','Jorge Luis Herrera','jorge.herrera@cea.com','Jefe de Tecnología',3,3,NULL),(30003,'1001001006','Patricia Gómez','patricia.gomez@cea.com','Analista Financiera',2,2,NULL),(30004,'1001001007','Ricardo Castro','ricardo.castro@cea.com','Jefe Financiero',2,2,NULL);
/*!40000 ALTER TABLE `empleados` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Dumping data for table `entradas_almacen`
--

LOCK TABLES `entradas_almacen` WRITE;
/*!40000 ALTER TABLE `entradas_almacen` DISABLE KEYS */;
INSERT INTO `entradas_almacen` VALUES (1,'ENT-001',1,2,'FAC-001','2026-11-28',1.00,450000.00,'RECIBIDA'),(2,'ENT-002',2,1,'FAC-002','2026-11-28',1.00,2500000.00,'RECIBIDA'),(3,'ENT-003',3,2,'FAC-003','2026-11-28',40.00,800000.00,'RECIBIDA');
/*!40000 ALTER TABLE `entradas_almacen` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Dumping data for table `ordenes_compra`
--

LOCK TABLES `ordenes_compra` WRITE;
/*!40000 ALTER TABLE `ordenes_compra` DISABLE KEYS */;
INSERT INTO `ordenes_compra` VALUES (1,'OC-001',1,1,2,'2026-11-25','2026-12-02',450000.00,'APROBADA',2,'2026-11-28 00:00:00'),(2,'OC-002',2,3,1,'2026-11-25','2026-12-05',2500000.00,'APROBADA',2,'2026-11-28 00:00:00'),(3,'OC-003',3,5,2,'2026-11-25','2026-12-03',800000.00,'APROBADA',2,'2026-11-28 00:00:00');
/*!40000 ALTER TABLE `ordenes_compra` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Dumping data for table `proveedores`
--

LOCK TABLES `proveedores` WRITE;
/*!40000 ALTER TABLE `proveedores` DISABLE KEYS */;
INSERT INTO `proveedores` VALUES (1,'900123456-1','Tecnología Empresarial S.A.S.','Cartagena, Colombia','3001234567','ventas@tecnologiaempresarial.com','ACTIVO'),(2,'901234567-2','Muebles y Oficinas del Caribe S.A.S.','Cartagena, Colombia','3012345678','ventas@mueblescaribe.com','ACTIVO'),(3,'900345678-3','Suministros Integrales S.A.S.','Barranquilla, Colombia','3023456789','contacto@suministrosintegrales.com','ACTIVO');
/*!40000 ALTER TABLE `proveedores` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Dumping data for table `responsable_centro_costo`
--

LOCK TABLES `responsable_centro_costo` WRITE;
/*!40000 ALTER TABLE `responsable_centro_costo` DISABLE KEYS */;
/*!40000 ALTER TABLE `responsable_centro_costo` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Dumping data for table `rubros_presupuestales`
--

LOCK TABLES `rubros_presupuestales` WRITE;
/*!40000 ALTER TABLE `rubros_presupuestales` DISABLE KEYS */;
INSERT INTO `rubros_presupuestales` VALUES (1,'RUB-001','Mobiliario y equipos',30000000.00,0.00,1),(2,'RUB-002','Equipos tecnológicos',50000000.00,0.00,3),(3,'RUB-003','Gastos financieros y administrativos',20000000.00,0.00,2);
/*!40000 ALTER TABLE `rubros_presupuestales` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Dumping data for table `salidas_almacen`
--

LOCK TABLES `salidas_almacen` WRITE;
/*!40000 ALTER TABLE `salidas_almacen` DISABLE KEYS */;
INSERT INTO `salidas_almacen` VALUES (1,'SAL-001',1,1,1,'2026-11-28','2026-11-28','ENTREGADA'),(2,'SAL-002',2,3,3,'2026-11-28','2026-11-28','ENTREGADA'),(3,'SAL-003',3,2,2,'2026-11-28','2026-11-28','ENTREGADA');
/*!40000 ALTER TABLE `salidas_almacen` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Dumping data for table `solicitudes_compra`
--

LOCK TABLES `solicitudes_compra` WRITE;
/*!40000 ALTER TABLE `solicitudes_compra` DISABLE KEYS */;
INSERT INTO `solicitudes_compra` VALUES (1,'SOL-001','2026-11-20',1,1,1,'AUTORIZADA',450000.00,'Solicitud de mobiliario para el área administrativa'),(2,'SOL-002','2026-11-21',3,3,2,'AUTORIZADA',2500000.00,'Solicitud de equipos tecnológicos'),(3,'SOL-003','2026-11-22',2,2,3,'AUTORIZADA',800000.00,'Solicitud de suministros administrativos');
/*!40000 ALTER TABLE `solicitudes_compra` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Dumping data for table `ubicaciones_inventario`
--

LOCK TABLES `ubicaciones_inventario` WRITE;
/*!40000 ALTER TABLE `ubicaciones_inventario` DISABLE KEYS */;
INSERT INTO `ubicaciones_inventario` VALUES (1,'002','INV-CEA-001',1,'2026-11-28','Oficina de Administración General','ASIGNADO','Silla ergonómica asignada a Carlos Mendoza'),(2,'003','INV-CEA-002',3,'2026-11-28','Oficina de Soporte Tecnológico','ASIGNADO','Computador portátil asignado a Andrés Pérez');
/*!40000 ALTER TABLE `ubicaciones_inventario` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Dumping data for table `users`
--

LOCK TABLES `users` WRITE;
/*!40000 ALTER TABLE `users` DISABLE KEYS */;
/*!40000 ALTER TABLE `users` ENABLE KEYS */;
UNLOCK TABLES;
/*!40103 SET TIME_ZONE=@OLD_TIME_ZONE */;

/*!40101 SET SQL_MODE=@OLD_SQL_MODE */;
/*!40014 SET FOREIGN_KEY_CHECKS=@OLD_FOREIGN_KEY_CHECKS */;
/*!40014 SET UNIQUE_CHECKS=@OLD_UNIQUE_CHECKS */;
/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
/*!40111 SET SQL_NOTES=@OLD_SQL_NOTES */;

-- Dump completed on 2026-11-28 18:56:05
