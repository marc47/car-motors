# ProyectoMainJava

By Marco, December 7, 2026

## Summary

CarMotors Taller Automotriz.



---


# CarMotors
Actualmente el taller lleva un control manual:
- agendas de papel. 
- facturas a mano.
- Inventario sin documentación.
---
### Se busca evitar:
---
- Fugas de efectivo en repuestos a raíz de la falta de control de inventario preciso.
	- Recompra de repuestos existentes.
	- Atrazos en reparaciones por la falta de información.
- Falta de profesionalismo en el servicio al cliente.
	- Facturas a mano.
	- Presupuestos manuales.
	- Carecimiento de historial de servicio formal.
- Planificación ineficiente.
	- Falta de asignación de trabajos a técnicos.
	- Falta de orden con los vehículos en espera.
	- Falta de status de las órdenes como EN ESPERA, EN PROCESO O LISTO PARA ENTREGA.
- Carecimiento de visión de negocio. Responder preguntas como:
	- Cuál es el servicio más rentable?
	- Qué técnico es el más productivo?
	- Qué proveedores nos ofrecen los mejores productos y precios?
----
# MODERNIZACIÓN

Creación de un Sistema de Gestión de Taller (SGT).
---
## OBJETIVOS
- Modernización en la operación.
- Digitalizar y optimizar la operación.

# Módulos y Funcionalidades del sistema

## 1. Módulo de gestión de inventario.
----
| **Registro detallado de repuestos** | **Trazabilidad de lotes** | **Alertas Automáticas** |
| :--- | :--- | :--- |
|Ficha Completa para cada repuesto | Identificador único | Generador de alertas |
| Incluye nombre, tipo, marca, proveedor asociado, cantidad en stock y un stock mínimo para alertas. | Vinculado a su proveedor y fecha de ingreso, permitiendo un seguimiento completo | Para repuestos que estén por debajo de su stock mínimo o cercanos a su fecha de caducidad |  |


## 2. Módulo de gestión de Servicios.
---
| **Registro de órdenes de Servicio** | **Asignación de Repuestos y Técnicos** | **Regla de Negocio Crítica** | **Seguimiento de estado** |
| :--- | :--- | :--- | :--- |
Creación de una orden por cada vehículo que ingresa, detallando el cliente, datos del vehículo (marca, modelo, placa), tipo de mantenimiento (preventivo o correctivo) y una descripción del problema. |  El sistema permitirá asignar a la orden de servicio los técnicos responsables y los repuestos necesarios. | Al asignar un repuesto a una orden de servicio, su estado en inventario debe cambiar a "Reservado". Cuando el servicio se marca como "Completado", el stock del repuesto debe deducirse permanentemente del inventario. | Cada orden de servicio tendrá un estado claro en su ciclo de vida: Pendiente, en Proceso, Completado, Facturado, Entregado. |
## 3. Módulo de Gestión de clientes.
---
| **Perfil del cliente** | **Recordatorios Automáticos** |
| :--- | :--- |
| Registro de datos de contacto y un historial completo de todos los vehículos que ha traído al taller y los servicios que se le han realizado. | El sistema debe ser capaz de generar un reporte de clientes a quienes se les deba notificar sobre su próximo mantenimiento |
## 4. Módulo de Facturación y Reportes.
---
| **Generación de factura en texto plano** | **Reportes Gerenciales** |
| :--- | :--- |
| Al completar un servicio, el sistema debe generar una factura detallada en formato de texto. La factura debe incluir los datos del cliente y el vehículo, y un desglose completo de los costos: repuestos utilizados con su precio y costo de la mano de obra. | - Servicios más solicitados. - Productividad por técnico. - Análisis de consumo de repuestos |
## 5. Módulo de Gestión de Proveedores.
---
| **Base de Datos de Proveedores** | **Catálogos de {productos [pr {proveedor** | **Evaluación de Desempeño** |
| :--- | :--- | :--- |
| Registro de información de contacto de cada proveedor | Un registro de qué repuestos suministró cada proveedor y a qué costo | Sistema para calificar a los proveedores basado en la calidad de sus productos y la puntualidad de sus entregas |

---
# Modelo de Datis (Base de Datos) SQL

### -- Tablas de Consulta (Lookup Tables)

````sql
CREATE TABLE repuesto_tipos (id INT AUTO_INCREMENT PRIMARY KEY, nombre VARCHAR(100) UNIQUE NOT NULL);
````
````sql
CREATE TABLE servicio_estados (id INT AUTO_INCREMENT PRIMARY KEY, nombre VARCHAR(100) UNIQUE NOT NULL);
````
````sql
CREATE TABLE mantenimiento_tipos (id INT AUTO_INCREMENT PRIMARY KEY, nombre VARCHAR(100) UNIQUE NOT NULL);
````

### --- Tablas Operacionales

````sql
CREATE TABLE clientes (
    id INT AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(255) NOT NULL,
    documento_identidad VARCHAR(20) UNIQUE NOT NULL,
    telefono VARCHAR(20),
    email VARCHAR(100) UNIQUE NOT NULL
);
````
````sql
CREATE TABLE vehiculos (
    id INT AUTO_INCREMENT PRIMARY KEY,
    cliente_id INT,
    placa VARCHAR(10) UNIQUE NOT NULL,
    marca VARCHAR(50),
    modelo VARCHAR(50),
    FOREIGN KEY (cliente_id) REFERENCES clientes(id)
);
````
````sql
CREATE TABLE proveedores (
    id INT AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(255) NOT NULL,
    contacto VARCHAR(255)
);
````
````sql
CREATE TABLE repuestos (
    id INT AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(255) NOT NULL,
    repuesto_tipo_id INT,
    proveedor_id INT,
    precio_compra DECIMAL(10, 2),
    precio_venta DECIMAL(10, 2),
    cantidad_stock INT NOT NULL,
    stock_minimo INT NOT NULL,
    FOREIGN KEY (repuesto_tipo_id) REFERENCES repuesto_tipos(id),
    FOREIGN KEY (proveedor_id) REFERENCES proveedores(id)
);
````
````sql
​
CREATE TABLE servicios (
    id INT AUTO_INCREMENT PRIMARY KEY,
    vehiculo_id INT,
    mantenimiento_tipo_id INT,
    fecha_recepcion DATETIME NOT NULL,
    fecha_entrega DATETIME,
    descripcion_problema TEXT,
    costo_mano_obra DECIMAL(10, 2),
    estado_id INT,
    FOREIGN KEY (vehiculo_id) REFERENCES vehiculos(id),
    FOREIGN KEY (mantenimiento_tipo_id) REFERENCES mantenimiento_tipos(id),
    FOREIGN KEY (estado_id) REFERENCES servicio_estados(id)
);
````
````sql
​
CREATE TABLE servicios_repuestos ( -- Tabla de unión para la relación muchos-a-muchos
    servicio_id INT,
    repuesto_id INT,
    cantidad_usada INT NOT NULL,
    precio_unitario_venta DECIMAL(10, 2) NOT NULL,
    PRIMARY KEY (servicio_id, repuesto_id),
    FOREIGN KEY (servicio_id) REFERENCES servicios(id),
    FOREIGN KEY (repuesto_id) REFERENCES repuestos(id)
);
````
````sql
​
CREATE TABLE facturas (
    id INT AUTO_INCREMENT PRIMARY KEY,
    servicio_id INT,
    fecha_emision DATETIME NOT NULL,
    total_repuestos DECIMAL(10, 2),
    total_mano_obra DECIMAL(10, 2),
    impuestos DECIMAL(10, 2),
    total_final DECIMAL(10, 2) NOT NULL,
    FOREIGN KEY (servicio_id) REFERENCES servicios(id)
);
````


# Arquitectura evaluada según modelo esperado:


```java
carmotors-sgt/
├── pom.xml                 → Java 17, mysql-connector-j, exec-maven-plugin
├── .gitignore              → VisualStudioCode, JAVA,  NetBeans. 
├── README.md               → todas las secciones obligatorias
├── database/schema.sql     → tablas existentes más las que se agregarán basadas en el enfoque del servicio.
├── database/data.sql       → dataset
├── docs/                   → diagrama.png
└── src/main/java/com/carmotors/
    ├── Main.java           → crea los objetos y los conecta
    ├── config/             → Conexión
    ├── model/              → entidades, enums
    ├── dao/ + dao/impl/    → GenericDAO, AbstractJdbcDAO, DAOFactory
    ├── service/            → 6 servicios + estado/ factura/ observer/
    ├── controller/         → 5 controladores (uno por módulo)
    └── view/               → menús de consola con métodos de acuerdo a lo requerido.

````
