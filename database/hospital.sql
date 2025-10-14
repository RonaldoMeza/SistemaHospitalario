-- phpMyAdmin SQL Dump
-- version 5.2.1
-- https://www.phpmyadmin.net/
--
-- Servidor: 127.0.0.1
-- Tiempo de generación: 14-10-2025 a las 23:21:56
-- Versión del servidor: 10.4.32-MariaDB
-- Versión de PHP: 8.2.12

SET SQL_MODE = "NO_AUTO_VALUE_ON_ZERO";
START TRANSACTION;
SET time_zone = "+00:00";


/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!40101 SET NAMES utf8mb4 */;

--
-- Base de datos: `hospital`
--

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `administrador`
--

CREATE TABLE `administrador` (
  `id` bigint(20) NOT NULL,
  `email` varchar(255) NOT NULL,
  `fecha_creacion` datetime(6) DEFAULT NULL,
  `nombre` varchar(255) NOT NULL,
  `password` varchar(255) NOT NULL,
  `rol` varchar(255) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Volcado de datos para la tabla `administrador`
--

INSERT INTO `administrador` (`id`, `email`, `fecha_creacion`, `nombre`, `password`, `rol`) VALUES
(1, 'admin@gmail.com', NULL, 'Administrador', 'admin123', NULL);

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `antecedentemedico`
--

CREATE TABLE `antecedentemedico` (
  `fechaDiagnostico` date DEFAULT NULL,
  `idAntecedente` int(11) NOT NULL,
  `idHistoria` int(11) NOT NULL,
  `fechaRegistro` datetime(6) DEFAULT NULL,
  `descripcion` text NOT NULL,
  `estado` enum('ACTIVO','CRONICO','RESUELTO') DEFAULT NULL,
  `gravedad` enum('GRAVE','LEVE','MODERADO') DEFAULT NULL,
  `tipo` enum('ALERGIA','CIRUGIA','ENFERMEDAD_PREVIO','OTRO') NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Volcado de datos para la tabla `antecedentemedico`
--

INSERT INTO `antecedentemedico` (`fechaDiagnostico`, `idAntecedente`, `idHistoria`, `fechaRegistro`, `descripcion`, `estado`, `gravedad`, `tipo`) VALUES
('2025-10-14', 1, 1, NULL, 'alergia leve', 'RESUELTO', 'LEVE', 'ALERGIA'),
('2025-10-01', 2, 2, NULL, 'cirugia leve hecha', 'RESUELTO', 'LEVE', 'CIRUGIA'),
('2015-08-11', 3, 1, NULL, 'Apendicectomía laparoscópica', 'RESUELTO', 'MODERADO', 'CIRUGIA'),
('2018-03-15', 4, 2, NULL, 'Hipertensión arterial esencial', 'CRONICO', 'MODERADO', 'ENFERMEDAD_PREVIO'),
('2019-06-20', 5, 2, NULL, 'Hipercolesterolemia', 'ACTIVO', 'LEVE', 'ENFERMEDAD_PREVIO'),
('2020-02-10', 6, 2, NULL, 'Extracción de muelas del juicio', 'RESUELTO', 'LEVE', 'CIRUGIA'),
('2012-09-05', 7, 3, NULL, 'Alergia a la penicilina', 'ACTIVO', 'GRAVE', 'ALERGIA'),
('1998-04-15', 8, 3, NULL, 'Varicela en la infancia', 'RESUELTO', 'LEVE', 'ENFERMEDAD_PREVIO'),
('2021-01-10', 9, 3, NULL, 'Intolerancia a la lactosa leve', 'ACTIVO', 'LEVE', 'OTRO');

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `historiaclinica`
--

CREATE TABLE `historiaclinica` (
  `idHistoria` int(11) NOT NULL,
  `idPaciente` int(11) NOT NULL,
  `fechaApertura` datetime(6) NOT NULL,
  `observaciones` text DEFAULT NULL,
  `estado` enum('ACTIVA','ARCHIVADA') NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Volcado de datos para la tabla `historiaclinica`
--

INSERT INTO `historiaclinica` (`idHistoria`, `idPaciente`, `fechaApertura`, `observaciones`, `estado`) VALUES
(1, 1, '2024-01-15 09:30:00.000000', 'Paciente con antecedentes de alergias estacionales. Control anual.', 'ACTIVA'),
(2, 2, '2024-01-16 10:15:00.000000', 'Paciente con hipertensión controlada. Seguimiento trimestral.', 'ACTIVA'),
(3, 3, '2024-01-17 11:00:00.000000', 'Paciente sana, sin antecedentes relevantes. Chequeo rutinario.', 'ACTIVA'),
(4, 11, '2025-10-08 07:07:05.000000', 'Historia clínica creada automáticamente al registrar al paciente', 'ACTIVA');

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `paciente`
--

CREATE TABLE `paciente` (
  `fechaNacimiento` date NOT NULL,
  `idPaciente` int(11) NOT NULL,
  `fechaActualizacion` datetime(6) DEFAULT NULL,
  `fechaRegistro` datetime(6) DEFAULT NULL,
  `telefono` varchar(15) DEFAULT NULL,
  `dni` varchar(20) NOT NULL,
  `apellidos` varchar(100) NOT NULL,
  `correo` varchar(100) DEFAULT NULL,
  `nombres` varchar(100) NOT NULL,
  `direccion` varchar(200) DEFAULT NULL,
  `estado` enum('ACTIVO','INACTIVO') NOT NULL,
  `sexo` enum('F','M','OTRO') NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Volcado de datos para la tabla `paciente`
--

INSERT INTO `paciente` (`fechaNacimiento`, `idPaciente`, `fechaActualizacion`, `fechaRegistro`, `telefono`, `dni`, `apellidos`, `correo`, `nombres`, `direccion`, `estado`, `sexo`) VALUES
('2025-10-01', 1, '2025-10-14 21:18:58.000000', '2025-10-15 01:26:45.000000', '600111222', '12345678B', 'González López', 'maria.gonzalez@email.com', 'María', 'Calle Principal 123, Ciudad', 'INACTIVO', 'F'),
('2012-01-07', 2, '2025-10-08 03:10:47.000000', '2025-09-01 01:27:24.000000', '600333444', '87654321B', 'Rodríguez Pérez', 'carlos.rodriguez@email.com', 'Carlos Ruiz', 'Avenida Central 456, Pueblo', 'ACTIVO', 'M'),
('2019-06-15', 3, '2025-10-14 21:18:43.000000', '2025-10-04 01:27:40.000000', '600555666', '11223344C', 'Martínez Sánchez', 'ana.martinez@email.com', 'Ana Maria', 'Plaza Mayor 789, Villa', 'ACTIVO', 'F'),
('2017-02-01', 11, '2025-10-08 07:07:05.000000', '2025-10-08 07:07:05.000000', '981888555', '20048833', 'MEZA', 'ronaldo@gmail.com', 'RONALDO', 'Asociación Monterrey\r\nSanta Anita', 'ACTIVO', 'M');

-- --------------------------------------------------------

--
-- Estructura Stand-in para la vista `vistapacientecompleto`
-- (Véase abajo para la vista actual)
--
CREATE TABLE `vistapacientecompleto` (
`idPaciente` int(11)
,`dni` varchar(20)
,`nombres` varchar(100)
,`apellidos` varchar(100)
,`fechaNacimiento` date
,`sexo` enum('F','M','OTRO')
,`direccion` varchar(200)
,`telefono` varchar(15)
,`correo` varchar(100)
,`estado` enum('ACTIVO','INACTIVO')
,`fechaRegistro` datetime(6)
,`fechaActualizacion` datetime(6)
,`idHistoria` int(11)
,`fechaApertura` datetime(6)
,`totalAntecedentes` bigint(21)
);

-- --------------------------------------------------------

--
-- Estructura para la vista `vistapacientecompleto`
--
DROP TABLE IF EXISTS `vistapacientecompleto`;

CREATE ALGORITHM=UNDEFINED DEFINER=`root`@`localhost` SQL SECURITY DEFINER VIEW `vistapacientecompleto`  AS SELECT `p`.`idPaciente` AS `idPaciente`, `p`.`dni` AS `dni`, `p`.`nombres` AS `nombres`, `p`.`apellidos` AS `apellidos`, `p`.`fechaNacimiento` AS `fechaNacimiento`, `p`.`sexo` AS `sexo`, `p`.`direccion` AS `direccion`, `p`.`telefono` AS `telefono`, `p`.`correo` AS `correo`, `p`.`estado` AS `estado`, `p`.`fechaRegistro` AS `fechaRegistro`, `p`.`fechaActualizacion` AS `fechaActualizacion`, `h`.`idHistoria` AS `idHistoria`, `h`.`fechaApertura` AS `fechaApertura`, count(`a`.`idAntecedente`) AS `totalAntecedentes` FROM ((`paciente` `p` left join `historiaclinica` `h` on(`p`.`idPaciente` = `h`.`idPaciente`)) left join `antecedentemedico` `a` on(`h`.`idHistoria` = `a`.`idHistoria`)) GROUP BY `p`.`idPaciente` ;

--
-- Índices para tablas volcadas
--

--
-- Indices de la tabla `administrador`
--
ALTER TABLE `administrador`
  ADD PRIMARY KEY (`id`),
  ADD UNIQUE KEY `UKh121ki47maojpkmvdvqf87ybo` (`email`);

--
-- Indices de la tabla `antecedentemedico`
--
ALTER TABLE `antecedentemedico`
  ADD PRIMARY KEY (`idAntecedente`),
  ADD KEY `FKd8j64n8y4vfoynbu2b30ek6d1` (`idHistoria`);

--
-- Indices de la tabla `historiaclinica`
--
ALTER TABLE `historiaclinica`
  ADD PRIMARY KEY (`idHistoria`),
  ADD UNIQUE KEY `UK9jryc10cfapornqy03k4hwyj2` (`idPaciente`);

--
-- Indices de la tabla `paciente`
--
ALTER TABLE `paciente`
  ADD PRIMARY KEY (`idPaciente`),
  ADD UNIQUE KEY `UKwr6kxhpayd3jdludsytbn8ag` (`dni`);

--
-- AUTO_INCREMENT de las tablas volcadas
--

--
-- AUTO_INCREMENT de la tabla `administrador`
--
ALTER TABLE `administrador`
  MODIFY `id` bigint(20) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=2;

--
-- AUTO_INCREMENT de la tabla `antecedentemedico`
--
ALTER TABLE `antecedentemedico`
  MODIFY `idAntecedente` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=10;

--
-- AUTO_INCREMENT de la tabla `historiaclinica`
--
ALTER TABLE `historiaclinica`
  MODIFY `idHistoria` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=5;

--
-- AUTO_INCREMENT de la tabla `paciente`
--
ALTER TABLE `paciente`
  MODIFY `idPaciente` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=12;

--
-- Restricciones para tablas volcadas
--

--
-- Filtros para la tabla `antecedentemedico`
--
ALTER TABLE `antecedentemedico`
  ADD CONSTRAINT `FKd8j64n8y4vfoynbu2b30ek6d1` FOREIGN KEY (`idHistoria`) REFERENCES `historiaclinica` (`idHistoria`);

--
-- Filtros para la tabla `historiaclinica`
--
ALTER TABLE `historiaclinica`
  ADD CONSTRAINT `FKsnx8ko1axgfyoylcxf5fwd2uq` FOREIGN KEY (`idPaciente`) REFERENCES `paciente` (`idPaciente`);
COMMIT;

/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
