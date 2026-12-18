# ProyectoMainJava

By Marco, December 7, 2026

## Summary

CarMotors Taller Automotriz.



---


# CarMotors
Actualmente el taller lleva un control manual:
- agendas de papel. 
- facturas a mano.
- Inventario sin documentacion.
---
### Se busca evitar:
---
- Fugas de efectivo en repuestos a raiz de la falta de control de iventario preciso.
	- Recompra de repuestos existentes.
	- Atrazo en reparaciones por la falta de informacion.
- Falta de profesionalismo en el servicio al cliente.
	- Facturas a mano.
	- Presupuestos manuales.
	- Carecimiento de historial de servicio formal.
- Planificacion ineficiente.
	- Falta de asignacion de trabajaos a tecnicos.
	- Falta de orden con los vehiculos en espera.
	- falta de status de las ordenes como EN ESPERA, EN PROCESO O LISTO PARA ENTREGA.
- Carecimiento de vision de negocio. Responder preguntas como:
	- Cual es el servicio mas rentable?
	- Que tecnico es el mas productivo?
	- Que proveedores nos ofrecen los mejores productos y precios?
----
# MODERNIZACIÓN

Creación de un Sistema de Gestión de Taller (SGT).
---
## OBJETIVOS
- Modernización en la operación.
- Digitalizar y optimizar la operacion.

# Modulos y Funcionalidades del sistema

## 1. Modulo de gestión de inventario.
----
| **Registro detallado de repuestos** | **Trazabilidad de lotes** | **Alertas Automáticas** |
| :--- | :--- | :--- |
|Ficha Completa para cada repuesto | Identificador único | Generador de alertas |
| Incluye nombre, tipo, marca, proveedor asociado, cantidad en stock y un stock mínimo para alertas. | Vinvulado a su proveedor y fecha de ingreso permitiendo un seguimiento completo | Para repuestos que esten por debajo de su stock mínimo o cercanos a su fecha de caducidad |  |


## 2. Modulo de gestión de Servicios.
---
| **Registro de órdenes de Servicio** | **Asignación de Rpuestos y Técnicos** | **Regla de Negocio Crítica** | **Seguimiento de estado** |
| :--- | :--- | :--- | :--- |
Creación de una orden por cada vehículo que ingresa, detallando el cliente, datos del vehículo (Marca, Modelo, Placa), Tipo de Mantenimiento (Preventivo o Correctivo) Y una descripcion del problema. |  El sistema permitirá asignar a la orden de servicio los técnicos responsables y los repuestos necesarios. | Al Asignar un repuesto a una orden de servicio, su estado en inventario debe cambiar a "Reservado". Cuando el servicio se marca como "Completado", el stock del repuesto debe deducirse permanentemente del inventario. | Cada ordende servicio tendrá un estado claro en su ciclo de vida: Pendiente, en Proceso, Completado, Facturado, Entregado. |
## 3. Móduo de Gestión de clientes.
---
| **Perfil del cliente** | **Recordatorios Automátios** |
| :--- | :--- |
| Registro de datos de contacto y un historial completo de todos los vehículos que ha traído al taller y los servicios que se le han realizado. | El sistema debe ser capaz de generar un reporte de clientes a quienes se les deba notificar sobre su próximo mantenimiento |
## 4. Módulo de Facturación y Reportes.
---
| **Generación de factura en texto Plano** | **Reportes Gerenciales** |
| :--- | :--- |
| Al completar unn servicio, el sistema debe generar ua factura etallada en formato de texto. La factura debe incluir los datos del cliente y el vehículo, y un desglose completo de los costos: repuestos utilizados con su precio y costo de la mano de obra. | - Servicios mase solicitados. - Productividad po técnico. - Analisis de consumo de repuestos|
## 5. Módulo de Gestión de Proveedores.
---
| **Base de Datos de Proveedores** | **Catálogos de {rpductos [pr {rpveedor** | **Evaluación de Desempeño** |
| :--- | :--- | :--- |
| Registro de información de contacto de cada proveedor | Un registro de que repuestos suministro cada proveedor y a qué costo | Soste,a[araca;ofocar a los proveedores nasado en la calidad de sus productos y la puntualidad de sus entregas |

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
├── .gitignore              → target, *.class, *.log, IDEs, NetBeans, db.properties
├── README.md
├── database/               → todas las secciones obligatorias
    ├── database/schema.sql     → tus tablas + las que faltaban
    ├── database/data.sql       → datos de ejemplo
├── docs/                   → aquí va el diagrama-er.png
└── src/main/java/com/carmotors/
    ├── Main.java           → crea los objetos y los conecta
    ├── config/             → ConexionBD (Singleton), TransactionManager
    ├── model/              → entidades, enums, DTOs
    ├── dao/ + dao/impl/    → GenericDAO, AbstractJdbcDAO, DAOFactory, 12 DAOs
    ├── service/            → 6 servicios + estado/ factura/ observer/
    ├── controller/         → 5 controladores (uno por módulo)
    └── view/               → menús de consola```

````


# Aplicación de la lógica de negocio en código.

| - Base de datos | - config = connection | - lógica DAO | - dominio/model | ORM | CRUD |
| --- | --- | --- | --- | --- | --- |

## Clientes

El módulo de clientes es un CRUD de consola separado en capas. Se abre con la opción `3. Clientes` del menú principal.

| Capa | Clase | Responsabilidad |
| :--- | :--- | :--- |
| Modelo | [`Cliente`](src/main/java/assistec/mcontreras/carmotors/model/Cliente.java) | Representa una fila de la tabla `clientes`. |
| Vista | [`ClienteView`](src/main/java/assistec/mcontreras/carmotors/view/ClienteView.java) | Muestra el menú y los resultados, pide los datos y valida lo que se escribe. |
| Controlador | [`ClienteController`](src/main/java/assistec/mcontreras/carmotors/controller/ClienteController.java) | Recibe la opción elegida y coordina la vista con el DAO. |
| Contrato DAO | [`IClienteDAO`](src/main/java/assistec/mcontreras/carmotors/DAO/IClienteDAO.java) | Define las operaciones disponibles sobre clientes. |
| DAO | [`ClienteDAO`](src/main/java/assistec/mcontreras/carmotors/DAO/ClienteDAO.java) | Ejecuta el SQL con JDBC y convierte los resultados en objetos `Cliente`. |
| Conexión | [`Conexion`](src/main/java/assistec/mcontreras/carmotors/connection/Conexion.java) | Abre la conexión a la base de datos MySQL `car_motors`. |

### Flujo

```text
Main → ClienteController ─┬─→ ClienteView (pide y muestra datos)
                          └─→ IClienteDAO / ClienteDAO → Conexion → MySQL
```

`Main` crea la vista y el DAO y se los pasa al controlador por el constructor. El controlador depende de la interfaz `IClienteDAO`, no de `ClienteDAO`, por lo que se puede cambiar la implementación sin modificarlo. La vista no accede a la base de datos y el DAO no conoce el menú.

### Operaciones

| Opción | Método del DAO | Lógica |
| :--- | :--- | :--- |
| 1. Listar | `listarClientes` | Obtiene todos los clientes ordenados por ID. |
| 2. Buscar por ID | `buscarClientePorId` | Recibe un `Cliente` que solo tiene el ID, completa sus demás datos y devuelve `true` si existe. |
| 3. Agregar | `agregarCliente` | Pide todos los datos e inserta el cliente. El ID lo genera la base de datos. |
| 4. Modificar | `modificarCliente` | Busca el cliente, muestra sus valores actuales y guarda los cambios. Enter conserva el valor actual. |
| 5. Eliminar | `eliminarCliente` | Busca el cliente, lo muestra y pide confirmación (`s/n`) antes de borrarlo. |
| 6. Volver | No aplica | Termina el ciclo y regresa al menú principal. |

Modificar y eliminar siempre buscan primero el cliente. Si el ID no existe, se muestra un aviso y la operación no continúa.


### Pendiente

Todavía no están implementados el historial de vehículos y servicios del cliente ni el reporte de próximos mantenimientos.

## Servicios y vehículos

Permite registrar **órdenes de servicio** para vehículos existentes, con su **tipo de mantenimiento** (Preventivo o Correctivo), y administrar los **vehículos** de cada cliente. Se abre con la opción `2. Servicios` del menú principal; la gestión de vehículos está en `2. Servicios` → `4. Vehículos`.

> 🇬🇹 Los datos están adaptados a Guatemala: placas con el formato `P-123ABC`, montos en quetzales (`Q`), DPI de 13 dígitos y teléfonos de 8 dígitos.

### Clases

| Capa | Clase | Estado | Responsabilidad |
| :--- | :--- | :---: | :--- |
| Modelo | [`MantenimientoTipo`](src/main/java/assistec/mcontreras/carmotors/model/MantenimientoTipo.java) | 🆕 Nueva | Representa la tabla de consulta `mantenimiento_tipos` (Preventivo, Correctivo). |
| Modelo | [`Vehiculo`](src/main/java/assistec/mcontreras/carmotors/model/Vehiculo.java) | 🔧 Corregida | Representa la tabla `vehiculos`. Sus atributos dejaron de ser `static`, `modelo` pasó a `String` y se agregó `clienteId`. |
| Modelo | [`Servicio`](src/main/java/assistec/mcontreras/carmotors/model/Servicio.java) | ✏️ Actualizada | Orden de servicio. Agrega `placa` y `estado`, que llegan por `JOIN` para mostrar el listado legible. |
| Contrato DAO | [`IMantenimientoTipoDAO`](src/main/java/assistec/mcontreras/carmotors/DAO/IMantenimientoTipoDAO.java) | 🆕 Nueva | Define la consulta de tipos de mantenimiento. |
| DAO | [`MantenimientoTipoDAO`](src/main/java/assistec/mcontreras/carmotors/DAO/MantenimientoTipoDAO.java) | 🆕 Nueva | Lista los tipos y busca uno por ID (solo lectura). |
| Contrato DAO | [`IVehiculoDAO`](src/main/java/assistec/mcontreras/carmotors/DAO/IVehiculoDAO.java) | 🆕 Nueva | Define el CRUD de vehículos. |
| DAO | [`VehiculoDAO`](src/main/java/assistec/mcontreras/carmotors/DAO/VehiculoDAO.java) | 🆕 Nueva | Lista, busca (por ID y placa), agrega, modifica y elimina vehículos. |
| Contrato DAO | [`IServicioDAO`](src/main/java/assistec/mcontreras/carmotors/DAO/IServicioDAO.java) | ✏️ Actualizada | Agrega `listarServicios` y `agregarServicio`. |
| DAO | [`ServicioDAO`](src/main/java/assistec/mcontreras/carmotors/DAO/ServicioDAO.java) | ✏️ Actualizada | Lista órdenes con placa, tipo y estado; guarda órdenes nuevas y recupera el ID generado. |
| Servicio | [`VehiculoService`](src/main/java/assistec/mcontreras/carmotors/service/VehiculoService.java) | 🆕 Nueva | Valida la placa guatemalteca, evita placas repetidas y verifica que el cliente exista. |
| Servicio | [`ServicioService`](src/main/java/assistec/mcontreras/carmotors/service/ServicioService.java) | ✏️ Actualizada | Valida la orden, asigna fecha de recepción y estado **Pendiente**, y filtra órdenes por tipo con Streams. |
| Controlador | [`VehiculoController`](src/main/java/assistec/mcontreras/carmotors/controller/VehiculoController.java) | 🆕 Nueva | Atiende el menú de vehículos y conecta la vista con `VehiculoService`. |
| Controlador | [`ServicioController`](src/main/java/assistec/mcontreras/carmotors/controller/ServicioController.java) | 🆕 Nueva | Atiende el menú de servicios y guía el registro de una orden paso a paso. |
| Vista | [`VehiculoView`](src/main/java/assistec/mcontreras/carmotors/view/VehiculoView.java) | 🆕 Nueva | Muestra el menú de vehículos y pide sus datos. |
| Vista | [`ServicioView`](src/main/java/assistec/mcontreras/carmotors/view/ServicioView.java) | 🆕 Nueva | Muestra el listado de órdenes en tabla y pide los datos de una orden nueva. |
| Principal | [`Main`](src/main/java/assistec/mcontreras/carmotors/Main.java) | ✏️ Actualizada | Crea DAO, servicios y controladores, y activa la opción `2. Servicios`. |
| Base de datos | [`data.sql`](database/data.sql) | ✏️ Actualizada | Carga estados, tipos de mantenimiento, clientes, vehículos y órdenes de ejemplo. |

### Flujo

```text
Main → ServicioController ─┬─→ ServicioView
                           ├─→ ServicioService ─┬─→ ServicioDAO ─────────→ servicios
                           │                    ├─→ VehiculoDAO ─────────→ vehiculos
                           │                    └─→ MantenimientoTipoDAO ─→ mantenimiento_tipos
                           └─→ VehiculoController ─┬─→ VehiculoView
                                                   └─→ VehiculoService ─┬─→ VehiculoDAO → vehiculos
                                                                        └─→ ClienteDAO ──→ clientes
```

La vista solo habla con su controlador, el controlador con su servicio, y el servicio usa los DAO. Todos reciben sus dependencias por constructor desde `Main` y dependen de interfaces (`IVehiculoDAO`, `IServicioDAO`…).

### Operaciones de servicios

| Opción | Lógica |
| :--- | :--- |
| 1. Listar órdenes | Muestra todas las órdenes con placa, tipo, estado, fecha de recepción y mano de obra en quetzales. |
| 2. Registrar orden | Pide la placa y verifica que el vehículo exista, muestra los tipos de mantenimiento, pide descripción y mano de obra, y guarda la orden en estado **Pendiente**. |
| 3. Listar por tipo | Filtra las órdenes de un tipo de mantenimiento con `stream().filter()`. |
| 4. Vehículos | Abre el CRUD de vehículos. |
| 5. Volver | Regresa al menú principal. |

### Operaciones de vehículos

| Opción | Lógica |
| :--- | :--- |
| 1. Listar | Muestra todos los vehículos. |
| 2. Buscar por placa | Busca el vehículo por su placa. |
| 3. Agregar | Valida la placa, que no esté repetida, la marca y que el cliente exista. |
| 4. Modificar | Busca por placa, muestra los valores actuales y guarda los cambios. Enter conserva el valor actual. |
| 5. Eliminar | Pide confirmación (`s/n`). No se puede eliminar un vehículo que tenga servicios registrados. |
| 6. Volver | Regresa al menú de servicios. |

### Reglas de negocio

- **Fecha y estado automáticos:** al registrar una orden, la fecha de recepción es la actual y el estado es **Pendiente** (`ESTADO_PENDIENTE = 1`); `fecha_entrega` queda vacía hasta la entrega.
- **Validaciones de la orden:** el vehículo y el tipo de mantenimiento deben existir, la descripción es obligatoria y la mano de obra no puede ser negativa.
- **Placa guatemalteca:** tipo + 3 números + 3 letras. Se acepta con guion, espacios o minúsculas (`p-512dfg`) y se guarda normalizada (`P512DFG`).

| Tipo | Significado | Tipo | Significado |
| :---: | :--- | :---: | :--- |
| `P` | Particular | `O` | Oficial |
| `M` | Moto | `TC` | Transporte de carga |
| `C` | Comercial | `CD` | Cuerpo diplomático |
| `A` | Alquiler | `MI` | Misión internacional |
| `U` | Urbano | | |

### Preparar la base de datos

1. Ejecuta [`database/schema.sql`](database/schema.sql) y luego [`database/data.sql`](database/data.sql).
2. `data.sql` carga los ids fijos de `servicio_estados` y `mantenimiento_tipos` que usa el código. Sin ellos, al registrar una orden aparece *"No hay tipos de mantenimiento registrados"*.

> ⚠️ `schema.sql` borra y vuelve a crear la base `car_motors`.

## Reporte de tiempos promedio de reparación

Muestra cuánto tarda el taller en completar un servicio y compara el mantenimiento preventivo con el correctivo. Al iniciar el programa, elige el rol **Administrador** y abre `6. Reportes (Administrador)` → `1. Ver Tiempos Promedio de Reparación`.

El rol solo controla qué opciones se muestran: todavía no hay usuarios ni contraseñas.

| Capa | Clase | Responsabilidad |
| :--- | :--- | :--- |
| DAO | [`ServicioDAO`](src/main/java/assistec/mcontreras/carmotors/DAO/ServicioDAO.java) | Devuelve los servicios con `fecha_recepcion` y `fecha_entrega`. |
| Servicio | [`ServicioService`](src/main/java/assistec/mcontreras/carmotors/service/ServicioService.java) | Calcula cada duración con `Duration` y la promedia por tipo con `Collectors.groupingBy` y `Collectors.averagingLong`. |
| Controlador | [`ReporteController`](src/main/java/assistec/mcontreras/carmotors/controller/ReporteController.java) | Atiende el menú de reportes y conecta la vista con el servicio. |
| Vista | [`ReporteView`](src/main/java/assistec/mcontreras/carmotors/view/ReporteView.java) | Muestra el informe en días, horas y minutos. |

### Reglas del cálculo

- La duración es tiempo de calendario: incluye noches y fines de semana.
- Los servicios sin entrega no se incluyen, y los que tienen una entrega anterior a la recepción se descartan.
- Los servicios sin tipo de mantenimiento se agrupan como `Sin clasificar`.

### Cambios en esta etapa

- `ServicioDAO` reutiliza la misma consulta con `JOIN` (tipo, estado y placa) para el reporte y para el listado de órdenes.
- `ReporteController` usa la misma instancia de `ServicioService` que el módulo de servicios; se crea una sola vez en `Main`.
- Las órdenes entregadas de `data.sql` alimentan el reporte. Con esos datos el resultado es:

| Tipo de mantenimiento | Tiempo promedio |
| :--- | :--- |
| Preventivo | 0 días, 8 horas, 15 minutos |
| Correctivo | 2 días, 14 horas, 15 minutos |

