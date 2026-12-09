-- phpMyAdmin SQL Dump
-- version 5.2.3
-- https://www.phpmyadmin.net/
--
-- Servidor: 127.0.0.1
-- Tiempo de generación: 09-12-2026 a las 11:09:38
-- Versión del servidor: 10.11.16-MariaDB
-- Versión de PHP: 8.3.36

SET SQL_MODE = "NO_AUTO_VALUE_ON_ZERO";
START TRANSACTION;
SET time_zone = "+00:00";


/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!40101 SET NAMES utf8mb4 */;

--
-- Base de datos: `comparadorprecios`
--

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `precio`
--

CREATE TABLE `precio` (
  `id_precio` int(11) NOT NULL,
  `id_producto` int(11) NOT NULL,
  `id_supermercado` int(11) NOT NULL,
  `importe` decimal(10,2) NOT NULL,
  `fecha` date NOT NULL,
  `en_oferta` tinyint(1) NOT NULL DEFAULT 0
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Volcado de datos para la tabla `precio`
--

INSERT INTO `precio` (`id_precio`, `id_producto`, `id_supermercado`, `importe`, `fecha`, `en_oferta`) VALUES
(1, 7, 5, 8.00, '2026-11-30', 0),
(2, 8, 6, 0.60, '2026-11-30', 0),
(3, 9, 7, 8.00, '2026-11-30', 0),
(4, 10, 8, 0.60, '2026-11-30', 0);

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `producto`
--

CREATE TABLE `producto` (
  `id` int(11) NOT NULL,
  `nombre` varchar(100) NOT NULL,
  `tipo` varchar(50) NOT NULL,
  `marca` varchar(50) DEFAULT NULL,
  `categoria` varchar(50) DEFAULT NULL,
  `cantidad` decimal(10,2) NOT NULL,
  `unidad` varchar(15) NOT NULL,
  `ecologico` tinyint(1) DEFAULT NULL,
  `usos` int(11) DEFAULT NULL,
  `ambito` varchar(30) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Volcado de datos para la tabla `producto`
--

INSERT INTO `producto` (`id`, `nombre`, `tipo`, `marca`, `categoria`, `cantidad`, `unidad`, `ecologico`, `usos`, `ambito`) VALUES
(1, 'Leche entera', 'ALIMENTARIO', 'Hacendado', 'Lacteos', 1.00, 'l', 0, NULL, NULL),
(2, 'Detergente', 'LIMPIEZA', 'Bosque Verde', 'Lavavajillas', 750.00, 'ml', NULL, 30, 'hogar'),
(3, 'Arroz', 'ALIMENTARIO', 'SOS Actualizado', 'Cereales', 500.00, 'g', 0, NULL, NULL),
(4, 'Detergente', 'LIMPIEZA', 'Ariel', 'Ropa', 2.00, '1', NULL, 40, 'Ropa'),
(5, 'Detergente', 'LIMPIEZA', 'Ariel', 'Ropa', 2.00, '1', NULL, 40, 'Ropa'),
(6, 'Arroz', 'ALIMENTARIO', 'SOS', 'Cereales', 500.00, 'g', 0, NULL, NULL),
(7, 'Detergente', 'LIMPIEZA', 'Ariel', 'Ropa', 2.00, '1', NULL, 40, 'Ropa'),
(8, 'Arroz', 'ALIMENTARIO', 'SOS', 'Cereales', 500.00, 'g', 0, NULL, NULL),
(9, 'Detergente', 'LIMPIEZA', 'Ariel', 'Ropa', 2.00, '1', NULL, 40, 'Ropa'),
(10, 'Arroz', 'ALIMENTARIO', 'SOS', 'Cereales', 500.00, 'g', 0, NULL, NULL);

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `supermercado`
--

CREATE TABLE `supermercado` (
  `id` int(11) NOT NULL,
  `nombre` varchar(50) NOT NULL,
  `localidad` varchar(100) DEFAULT NULL,
  `zona` varchar(50) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Volcado de datos para la tabla `supermercado`
--

INSERT INTO `supermercado` (`id`, `nombre`, `localidad`, `zona`) VALUES
(1, 'Lidl', 'Caceres', 'Centro'),
(2, 'Lidl', 'Caceres', 'Centro'),
(3, 'mercadona', 'Caceres', 'Centro'),
(4, 'Lidl', 'Caceres', 'Centro'),
(5, 'mercadona', 'Caceres', 'Centro'),
(6, 'Lidl', 'Caceres', 'Centro'),
(7, 'mercadona', 'Caceres', 'Centro'),
(8, 'Lidl', 'Caceres', 'Centro');

--
-- Índices para tablas volcadas
--

--
-- Indices de la tabla `precio`
--
ALTER TABLE `precio`
  ADD PRIMARY KEY (`id_precio`);

--
-- Indices de la tabla `producto`
--
ALTER TABLE `producto`
  ADD PRIMARY KEY (`id`);

--
-- Indices de la tabla `supermercado`
--
ALTER TABLE `supermercado`
  ADD PRIMARY KEY (`id`);

--
-- AUTO_INCREMENT de las tablas volcadas
--

--
-- AUTO_INCREMENT de la tabla `precio`
--
ALTER TABLE `precio`
  MODIFY `id_precio` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=5;

--
-- AUTO_INCREMENT de la tabla `producto`
--
ALTER TABLE `producto`
  MODIFY `id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=15;

--
-- AUTO_INCREMENT de la tabla `supermercado`
--
ALTER TABLE `supermercado`
  MODIFY `id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=9;
COMMIT;

/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
