-- =========================================================
-- CarMotors - data.sql
-- Datos iniciales. Ejecutar DESPUES de schema.sql.
-- IMPORTANTE: los ids de las tablas de consulta no deben cambiar,
-- el codigo Java los usa (ej. ServicioService.ESTADO_PENDIENTE = 1).
-- =========================================================
USE car_motors;

-- ---------- Tablas de consulta ----------
INSERT INTO repuesto_tipos (id, nombre) VALUES
 (1, 'Mecanico'),
 (2, 'Electrico'),
 (3, 'Carroceria'),
 (4, 'Consumible');

INSERT INTO servicio_estados (id, nombre) VALUES
 (1, 'Pendiente'),
 (2, 'En Proceso'),
 (3, 'Completado'),
 (4, 'Facturado'),
 (5, 'Entregado');

INSERT INTO mantenimiento_tipos (id, nombre) VALUES
 (1, 'Preventivo'),
 (2, 'Correctivo');

-- ---------- Clientes ----------
-- documento_identidad = DPI (13 digitos), telefono = 8 digitos (Guatemala, +502).
INSERT INTO clientes (id, nombre, documento_identidad, telefono, email) VALUES
 (1, 'Laura Gomez',     '2547896320101', '55123456', 'laura.gomez@example.com'),
 (2, 'Carlos Ruiz',     '1987654320108', '42234567', 'carlos.ruiz@example.com'),
 (3, 'Andrea Martinez', '3012456780901', '30345678', 'andrea.martinez@example.com'),
 (4, 'Jorge Herrera',   '2233445560301', '22456789', 'jorge.herrera@example.com'),
 (5, 'Sofia Castro',    '2876543211601', '58567890', 'sofia.castro@example.com');

-- ---------- Vehiculos (cada uno pertenece a un cliente) ----------
-- Placas guatemaltecas sin guion: P = particular, M = moto, C = comercial.
INSERT INTO vehiculos (id, cliente_id, placa, marca, modelo) VALUES
 (1, 1, 'P512DFG', 'Toyota',    'Corolla'),
 (2, 2, 'P738HJK', 'Nissan',    'Sentra'),
 (3, 3, 'P904BCD', 'Mazda',     '3 Touring'),
 (4, 4, 'C215LMN', 'Toyota',    'Hilux'),
 (5, 5, 'P367QRS', 'Kia',       'Picanto'),
 (6, 1, 'M481TVW', 'Honda',     'XR150L');

-- ---------- Ordenes de servicio ----------
-- Costos en quetzales (Q). Las que tienen fecha_entrega alimentan el reporte de tiempos promedio.
INSERT INTO servicios (id, vehiculos_id, mantenimiento_tipo_id, fecha_recepcion, fecha_entrega,
                       descripcion_problema, costo_mano_obra, estado_id) VALUES
 (1, 1, 1, '2026-06-10 08:00:00', '2026-06-10 16:30:00', 'Cambio de aceite y filtro',    150.00, 5),
 (2, 2, 2, '2026-07-02 09:30:00', '2026-07-04 17:00:00', 'Ruido al frenar',              350.00, 5),
 (3, 3, 1, '2026-09-15 10:00:00', '2026-09-15 18:00:00', 'Servicio de 20,000 km',        450.00, 5),
 (4, 4, 2, '2026-11-20 14:00:00', '2026-11-23 11:00:00', 'No enciende, posible bateria', 200.00, 4),
 (5, 5, 1, '2026-12-05 08:15:00', NULL,                  'Cambio de aceite',             150.00, 2),
 (6, 6, 2, '2026-12-12 11:45:00', NULL,                  'Falla en el sistema de luces', 125.00, 1);
