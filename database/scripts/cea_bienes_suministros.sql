-- MySQL dump 10.13  Distrib 8.0.46, for Win64 (x86_64)
--
-- Host: gateway01.sa-east-1.prod.aws.tidbcloud.com    Database: cea_bienes_suministros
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
-- Table structure for table `areas`
--

DROP TABLE IF EXISTS `areas`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `areas` (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `nombre` varchar(100) NOT NULL,
  `descripcion` varchar(255) DEFAULT NULL,
  PRIMARY KEY (`id`) /*T![clustered_index] CLUSTERED */,
  UNIQUE KEY `nombre` (`nombre`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_bin AUTO_INCREMENT=30001;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Table structure for table `autorizaciones_solicitud`
--

DROP TABLE IF EXISTS `autorizaciones_solicitud`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `autorizaciones_solicitud` (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `solicitud_id` bigint NOT NULL,
  `empleado_aprobador_id` bigint NOT NULL,
  `etapa` varchar(40) NOT NULL,
  `estado` varchar(20) NOT NULL DEFAULT 'PENDIENTE',
  `fecha_autorizacion` datetime DEFAULT NULL,
  `observaciones` text DEFAULT NULL,
  PRIMARY KEY (`id`) /*T![clustered_index] CLUSTERED */,
  KEY `fk_1` (`solicitud_id`),
  KEY `fk_2` (`empleado_aprobador_id`),
  CONSTRAINT `fk_1` FOREIGN KEY (`solicitud_id`) REFERENCES `solicitudes_compra` (`id`),
  CONSTRAINT `fk_2` FOREIGN KEY (`empleado_aprobador_id`) REFERENCES `empleados` (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_bin AUTO_INCREMENT=30001;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Table structure for table `bienes`
--

DROP TABLE IF EXISTS `bienes`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `bienes` (
  `id` varchar(36) NOT NULL,
  `codigo` varchar(50) NOT NULL,
  `nombre` varchar(150) NOT NULL,
  `descripcion` text DEFAULT NULL,
  `tipo` varchar(100) NOT NULL,
  `clasificacion` enum('DEVOLUTIVO','INMUEBLE','CONSUMIBLE') NOT NULL DEFAULT 'DEVOLUTIVO',
  `unidad_medida` varchar(50) NOT NULL,
  `valor_unitario` decimal(15,2) NOT NULL,
  `estado` enum('DISPONIBLE','ASIGNADO','EN_MANTENIMIENTO','DADO_DE_BAJA') NOT NULL DEFAULT 'DISPONIBLE',
  PRIMARY KEY (`id`) /*T![clustered_index] CLUSTERED */,
  UNIQUE KEY `uk_bienes_codigo` (`codigo`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_bin;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Table structure for table `centros_costo`
--

DROP TABLE IF EXISTS `centros_costo`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `centros_costo` (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `codigo` varchar(30) NOT NULL,
  `nombre` varchar(150) NOT NULL,
  `area_id` bigint NOT NULL,
  PRIMARY KEY (`id`) /*T![clustered_index] CLUSTERED */,
  UNIQUE KEY `codigo` (`codigo`),
  KEY `fk_1` (`area_id`),
  CONSTRAINT `fk_1` FOREIGN KEY (`area_id`) REFERENCES `areas` (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_bin AUTO_INCREMENT=30001;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Table structure for table `cotizaciones`
--

DROP TABLE IF EXISTS `cotizaciones`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `cotizaciones` (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `numero_cotizacion` varchar(30) NOT NULL,
  `solicitud_id` bigint NOT NULL,
  `proveedor_id` bigint NOT NULL,
  `fecha_solicitud` date NOT NULL,
  `fecha_respuesta` date DEFAULT NULL,
  `estado` varchar(30) NOT NULL DEFAULT 'SOLICITADA',
  `valor_total` decimal(15,2) NOT NULL DEFAULT '0',
  `observaciones` text DEFAULT NULL,
  PRIMARY KEY (`id`) /*T![clustered_index] CLUSTERED */,
  UNIQUE KEY `numero_cotizacion` (`numero_cotizacion`),
  KEY `fk_1` (`solicitud_id`),
  KEY `fk_2` (`proveedor_id`),
  CONSTRAINT `fk_1` FOREIGN KEY (`solicitud_id`) REFERENCES `solicitudes_compra` (`id`),
  CONSTRAINT `fk_2` FOREIGN KEY (`proveedor_id`) REFERENCES `proveedores` (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_bin AUTO_INCREMENT=60001;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Table structure for table `detalle_cotizacion`
--

DROP TABLE IF EXISTS `detalle_cotizacion`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `detalle_cotizacion` (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `cotizacion_id` bigint NOT NULL,
  `detalle_solicitud_id` bigint NOT NULL,
  `cantidad_cotizada` decimal(12,2) NOT NULL,
  `valor_unitario` decimal(15,2) NOT NULL,
  `subtotal` decimal(15,2) NOT NULL,
  PRIMARY KEY (`id`) /*T![clustered_index] CLUSTERED */,
  KEY `fk_1` (`cotizacion_id`),
  KEY `fk_2` (`detalle_solicitud_id`),
  CONSTRAINT `fk_1` FOREIGN KEY (`cotizacion_id`) REFERENCES `cotizaciones` (`id`),
  CONSTRAINT `fk_2` FOREIGN KEY (`detalle_solicitud_id`) REFERENCES `detalle_solicitud` (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_bin AUTO_INCREMENT=60001;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Table structure for table `detalle_entrada_almacen`
--

DROP TABLE IF EXISTS `detalle_entrada_almacen`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `detalle_entrada_almacen` (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `entrada_almacen_id` bigint NOT NULL,
  `bien_id` varchar(36) NOT NULL,
  `cantidad_recibida` decimal(12,2) NOT NULL,
  `valor_unitario` decimal(15,2) NOT NULL,
  `subtotal` decimal(15,2) NOT NULL,
  `estado_calidad` varchar(30) NOT NULL DEFAULT 'PENDIENTE_REVISION',
  `observaciones` text DEFAULT NULL,
  PRIMARY KEY (`id`) /*T![clustered_index] CLUSTERED */,
  KEY `fk_1` (`entrada_almacen_id`),
  KEY `fk_2` (`bien_id`),
  CONSTRAINT `fk_1` FOREIGN KEY (`entrada_almacen_id`) REFERENCES `entradas_almacen` (`id`),
  CONSTRAINT `fk_2` FOREIGN KEY (`bien_id`) REFERENCES `bienes` (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_bin AUTO_INCREMENT=30001;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Table structure for table `detalle_orden_compra`
--

DROP TABLE IF EXISTS `detalle_orden_compra`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `detalle_orden_compra` (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `orden_compra_id` bigint NOT NULL,
  `detalle_solicitud_id` bigint NOT NULL,
  `bien_id` varchar(36) NOT NULL,
  `cantidad_solicitada` decimal(12,2) NOT NULL,
  `cantidad_despachada` decimal(12,2) NOT NULL DEFAULT '0',
  `unidad_medida` varchar(50) NOT NULL,
  `valor_unitario` decimal(15,2) NOT NULL,
  `subtotal` decimal(15,2) NOT NULL,
  PRIMARY KEY (`id`) /*T![clustered_index] CLUSTERED */,
  KEY `fk_1` (`orden_compra_id`),
  KEY `fk_2` (`detalle_solicitud_id`),
  KEY `fk_3` (`bien_id`),
  CONSTRAINT `fk_1` FOREIGN KEY (`orden_compra_id`) REFERENCES `ordenes_compra` (`id`),
  CONSTRAINT `fk_2` FOREIGN KEY (`detalle_solicitud_id`) REFERENCES `detalle_solicitud` (`id`),
  CONSTRAINT `fk_3` FOREIGN KEY (`bien_id`) REFERENCES `bienes` (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_bin AUTO_INCREMENT=60001;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Table structure for table `detalle_salida_almacen`
--

DROP TABLE IF EXISTS `detalle_salida_almacen`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `detalle_salida_almacen` (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `salida_almacen_id` bigint NOT NULL,
  `bien_id` varchar(36) NOT NULL,
  `cantidad_entregada` decimal(12,2) NOT NULL,
  `unidad_medida` varchar(50) NOT NULL,
  `observaciones` text DEFAULT NULL,
  PRIMARY KEY (`id`) /*T![clustered_index] CLUSTERED */,
  KEY `fk_1` (`salida_almacen_id`),
  KEY `fk_2` (`bien_id`),
  CONSTRAINT `fk_1` FOREIGN KEY (`salida_almacen_id`) REFERENCES `salidas_almacen` (`id`),
  CONSTRAINT `fk_2` FOREIGN KEY (`bien_id`) REFERENCES `bienes` (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_bin AUTO_INCREMENT=30001;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Table structure for table `detalle_solicitud`
--

DROP TABLE IF EXISTS `detalle_solicitud`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `detalle_solicitud` (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `solicitud_id` bigint NOT NULL,
  `bien_id` varchar(36) NOT NULL,
  `cantidad_solicitada` decimal(12,2) NOT NULL,
  `unidad_medida` varchar(50) NOT NULL,
  `valor_unitario` decimal(15,2) NOT NULL,
  `subtotal` decimal(15,2) NOT NULL,
  PRIMARY KEY (`id`) /*T![clustered_index] CLUSTERED */,
  KEY `fk_1` (`solicitud_id`),
  KEY `fk_2` (`bien_id`),
  CONSTRAINT `fk_1` FOREIGN KEY (`solicitud_id`) REFERENCES `solicitudes_compra` (`id`),
  CONSTRAINT `fk_2` FOREIGN KEY (`bien_id`) REFERENCES `bienes` (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_bin AUTO_INCREMENT=90001;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Table structure for table `empleados`
--

DROP TABLE IF EXISTS `empleados`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `empleados` (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `cedula` varchar(30) NOT NULL,
  `nombre` varchar(150) NOT NULL,
  `email` varchar(150) DEFAULT NULL,
  `cargo` varchar(100) DEFAULT NULL,
  `area_id` bigint NOT NULL,
  `centro_costo_id` bigint NOT NULL,
  `user_id` varchar(36) DEFAULT NULL,
  PRIMARY KEY (`id`) /*T![clustered_index] CLUSTERED */,
  UNIQUE KEY `cedula` (`cedula`),
  UNIQUE KEY `user_id` (`user_id`),
  KEY `fk_1` (`area_id`),
  KEY `fk_2` (`centro_costo_id`),
  CONSTRAINT `fk_1` FOREIGN KEY (`area_id`) REFERENCES `areas` (`id`),
  CONSTRAINT `fk_2` FOREIGN KEY (`centro_costo_id`) REFERENCES `centros_costo` (`id`),
  CONSTRAINT `fk_3` FOREIGN KEY (`user_id`) REFERENCES `users` (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_bin AUTO_INCREMENT=60001;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Table structure for table `entradas_almacen`
--

DROP TABLE IF EXISTS `entradas_almacen`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `entradas_almacen` (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `numero_entrada` varchar(30) NOT NULL,
  `orden_compra_id` bigint NOT NULL,
  `proveedor_id` bigint NOT NULL,
  `numero_factura` varchar(50) NOT NULL,
  `fecha_entrada` date NOT NULL,
  `total_bienes` decimal(12,2) NOT NULL DEFAULT '0',
  `valor_total` decimal(15,2) NOT NULL DEFAULT '0',
  `estado` varchar(30) NOT NULL DEFAULT 'RECIBIDA',
  PRIMARY KEY (`id`) /*T![clustered_index] CLUSTERED */,
  UNIQUE KEY `numero_entrada` (`numero_entrada`),
  KEY `fk_1` (`orden_compra_id`),
  KEY `fk_2` (`proveedor_id`),
  CONSTRAINT `fk_1` FOREIGN KEY (`orden_compra_id`) REFERENCES `ordenes_compra` (`id`),
  CONSTRAINT `fk_2` FOREIGN KEY (`proveedor_id`) REFERENCES `proveedores` (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_bin AUTO_INCREMENT=30001;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Table structure for table `ordenes_compra`
--

DROP TABLE IF EXISTS `ordenes_compra`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `ordenes_compra` (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `numero_orden` varchar(30) NOT NULL,
  `solicitud_id` bigint NOT NULL,
  `cotizacion_id` bigint NOT NULL,
  `proveedor_id` bigint NOT NULL,
  `fecha_orden` date NOT NULL,
  `fecha_entrega` date DEFAULT NULL,
  `monto_total` decimal(15,2) NOT NULL,
  `estado` varchar(30) NOT NULL DEFAULT 'PENDIENTE',
  `aprobada_por` bigint DEFAULT NULL,
  `fecha_aprobacion` datetime DEFAULT NULL,
  PRIMARY KEY (`id`) /*T![clustered_index] CLUSTERED */,
  UNIQUE KEY `numero_orden` (`numero_orden`),
  KEY `fk_1` (`solicitud_id`),
  KEY `fk_2` (`cotizacion_id`),
  KEY `fk_3` (`proveedor_id`),
  KEY `fk_4` (`aprobada_por`),
  CONSTRAINT `fk_1` FOREIGN KEY (`solicitud_id`) REFERENCES `solicitudes_compra` (`id`),
  CONSTRAINT `fk_2` FOREIGN KEY (`cotizacion_id`) REFERENCES `cotizaciones` (`id`),
  CONSTRAINT `fk_3` FOREIGN KEY (`proveedor_id`) REFERENCES `proveedores` (`id`),
  CONSTRAINT `fk_4` FOREIGN KEY (`aprobada_por`) REFERENCES `empleados` (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_bin AUTO_INCREMENT=60001;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Table structure for table `proveedores`
--

DROP TABLE IF EXISTS `proveedores`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `proveedores` (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `nit` varchar(30) NOT NULL,
  `nombre` varchar(150) NOT NULL,
  `direccion` varchar(200) DEFAULT NULL,
  `telefono` varchar(30) DEFAULT NULL,
  `email` varchar(150) DEFAULT NULL,
  `estado` varchar(20) NOT NULL DEFAULT 'ACTIVO',
  PRIMARY KEY (`id`) /*T![clustered_index] CLUSTERED */,
  UNIQUE KEY `nit` (`nit`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_bin AUTO_INCREMENT=30001;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Table structure for table `responsable_centro_costo`
--

DROP TABLE IF EXISTS `responsable_centro_costo`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `responsable_centro_costo` (
  `empleado_id` bigint NOT NULL,
  `centro_costo_id` bigint NOT NULL,
  PRIMARY KEY (`empleado_id`,`centro_costo_id`) /*T![clustered_index] CLUSTERED */,
  KEY `fk_2` (`centro_costo_id`),
  CONSTRAINT `fk_1` FOREIGN KEY (`empleado_id`) REFERENCES `empleados` (`id`),
  CONSTRAINT `fk_2` FOREIGN KEY (`centro_costo_id`) REFERENCES `centros_costo` (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_bin;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Table structure for table `rubros_presupuestales`
--

DROP TABLE IF EXISTS `rubros_presupuestales`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `rubros_presupuestales` (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `codigo` varchar(30) NOT NULL,
  `nombre` varchar(150) NOT NULL,
  `presupuesto_asignado` decimal(15,2) NOT NULL DEFAULT '0',
  `presupuesto_ejecutado` decimal(15,2) NOT NULL DEFAULT '0',
  `centro_costo_id` bigint NOT NULL,
  PRIMARY KEY (`id`) /*T![clustered_index] CLUSTERED */,
  UNIQUE KEY `codigo` (`codigo`),
  KEY `fk_1` (`centro_costo_id`),
  CONSTRAINT `fk_1` FOREIGN KEY (`centro_costo_id`) REFERENCES `centros_costo` (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_bin AUTO_INCREMENT=30001;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Table structure for table `salidas_almacen`
--

DROP TABLE IF EXISTS `salidas_almacen`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `salidas_almacen` (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `numero_salida` varchar(30) NOT NULL,
  `entrada_almacen_id` bigint NOT NULL,
  `empleado_responsable_id` bigint NOT NULL,
  `centro_costo_destino_id` bigint NOT NULL,
  `fecha_salida` date NOT NULL,
  `fecha_entrega` date DEFAULT NULL,
  `estado` varchar(30) NOT NULL DEFAULT 'REGISTRADA',
  PRIMARY KEY (`id`) /*T![clustered_index] CLUSTERED */,
  UNIQUE KEY `numero_salida` (`numero_salida`),
  KEY `fk_1` (`entrada_almacen_id`),
  KEY `fk_2` (`empleado_responsable_id`),
  KEY `fk_3` (`centro_costo_destino_id`),
  CONSTRAINT `fk_1` FOREIGN KEY (`entrada_almacen_id`) REFERENCES `entradas_almacen` (`id`),
  CONSTRAINT `fk_2` FOREIGN KEY (`empleado_responsable_id`) REFERENCES `empleados` (`id`),
  CONSTRAINT `fk_3` FOREIGN KEY (`centro_costo_destino_id`) REFERENCES `centros_costo` (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_bin AUTO_INCREMENT=30001;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Table structure for table `solicitudes_compra`
--

DROP TABLE IF EXISTS `solicitudes_compra`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `solicitudes_compra` (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `numero_solicitud` varchar(30) NOT NULL,
  `fecha_solicitud` date NOT NULL,
  `empleado_responsable_id` bigint NOT NULL,
  `centro_costo_id` bigint NOT NULL,
  `rubro_presupuestal_id` bigint NOT NULL,
  `estado` varchar(30) NOT NULL DEFAULT 'PENDIENTE',
  `valor_total` decimal(15,2) NOT NULL DEFAULT '0',
  `observaciones` text DEFAULT NULL,
  PRIMARY KEY (`id`) /*T![clustered_index] CLUSTERED */,
  UNIQUE KEY `numero_solicitud` (`numero_solicitud`),
  KEY `fk_1` (`empleado_responsable_id`),
  KEY `fk_2` (`centro_costo_id`),
  KEY `fk_3` (`rubro_presupuestal_id`),
  CONSTRAINT `fk_1` FOREIGN KEY (`empleado_responsable_id`) REFERENCES `empleados` (`id`),
  CONSTRAINT `fk_2` FOREIGN KEY (`centro_costo_id`) REFERENCES `centros_costo` (`id`),
  CONSTRAINT `fk_3` FOREIGN KEY (`rubro_presupuestal_id`) REFERENCES `rubros_presupuestales` (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_bin AUTO_INCREMENT=90001;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Table structure for table `ubicaciones_inventario`
--

DROP TABLE IF EXISTS `ubicaciones_inventario`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `ubicaciones_inventario` (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `bien_id` varchar(36) NOT NULL,
  `codigo_interno` varchar(50) NOT NULL,
  `empleado_responsable_id` bigint NOT NULL,
  `fecha_entrega` date NOT NULL,
  `ubicacion` varchar(200) NOT NULL,
  `estado` varchar(30) NOT NULL DEFAULT 'ASIGNADO',
  `observaciones` text DEFAULT NULL,
  PRIMARY KEY (`id`) /*T![clustered_index] CLUSTERED */,
  UNIQUE KEY `codigo_interno` (`codigo_interno`),
  KEY `fk_1` (`bien_id`),
  KEY `fk_2` (`empleado_responsable_id`),
  CONSTRAINT `fk_1` FOREIGN KEY (`bien_id`) REFERENCES `bienes` (`id`),
  CONSTRAINT `fk_2` FOREIGN KEY (`empleado_responsable_id`) REFERENCES `empleados` (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_bin AUTO_INCREMENT=30001;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Table structure for table `users`
--

DROP TABLE IF EXISTS `users`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `users` (
  `id` varchar(36) NOT NULL,
  `name` varchar(100) NOT NULL,
  `email` varchar(150) NOT NULL,
  `password` varchar(255) NOT NULL,
  `role` enum('ADMIN','MEMBER','REVIEWER') NOT NULL,
  `status` enum('ACTIVE','INACTIVE','PENDING','BLOCKED') NOT NULL DEFAULT 'PENDING',
  `created_at` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP,
  `updated_at` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  PRIMARY KEY (`id`) /*T![clustered_index] CLUSTERED */,
  UNIQUE KEY `uk_users_email` (`email`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_bin;
/*!40101 SET character_set_client = @saved_cs_client */;
/*!40103 SET TIME_ZONE=@OLD_TIME_ZONE */;

/*!40101 SET SQL_MODE=@OLD_SQL_MODE */;
/*!40014 SET FOREIGN_KEY_CHECKS=@OLD_FOREIGN_KEY_CHECKS */;
/*!40014 SET UNIQUE_CHECKS=@OLD_UNIQUE_CHECKS */;
/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
/*!40111 SET SQL_NOTES=@OLD_SQL_NOTES */;

-- Dump completed on 2026-12-05 16:53:33
