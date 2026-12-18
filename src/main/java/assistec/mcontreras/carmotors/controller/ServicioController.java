package assistec.mcontreras.carmotors.controller;

import assistec.mcontreras.carmotors.service.ServicioService;
import assistec.mcontreras.carmotors.view.ServicioView;

// Conecta la vista de servicios con la capa de servicio.
public class ServicioController {

    private final ServicioView vista;
    private final ServicioService servicioService;
    private final VehiculoController vehiculoController;

    public ServicioController(ServicioView vista, ServicioService servicioService,
                              VehiculoController vehiculoController) {
        this.vista = vista;
        this.servicioService = servicioService;
        this.vehiculoController = vehiculoController;
    }

    public void iniciar() {
        int opcion;
        do {
            opcion = vista.mostrarMenu();
            switch (opcion) {
                case 1 -> vista.mostrarServicios(servicioService.listarServicios());
                case 2 -> registrar();
                case 3 -> listarPorTipo();
                case 4 -> vehiculoController.iniciar();
                case 5 -> vista.mostrarMensaje("Volviendo al menu principal...");
                default -> vista.mostrarMensaje("Opcion no valida.");
            }
        } while (opcion != 5);
    }

    private void registrar() {
        // 1. El vehiculo debe existir antes de crear la orden.
        var placa = vista.pedirPlaca();
        var vehiculo = servicioService.buscarVehiculoPorPlaca(placa);
        if (vehiculo == null) {
            vista.mostrarMensaje("No existe un vehiculo con placa " + placa
                    + ". Registralo primero en la opcion 4 (Vehiculos).");
            return;
        }
        vista.mostrarVehiculo(vehiculo);

        // 2. Se muestran los tipos de mantenimiento guardados en la base de datos.
        var tipos = servicioService.listarTiposMantenimiento();
        if (tipos.isEmpty()) {
            vista.mostrarMensaje("No hay tipos de mantenimiento registrados. Ejecuta database/data.sql.");
            return;
        }
        vista.mostrarTiposMantenimiento(tipos);

        // 3. Se piden los datos de la orden y el servicio valida y guarda.
        var servicio = vista.pedirDatosServicio();
        servicio.setVehiculoId(vehiculo.getId());
        try {
            if (servicioService.registrarServicio(servicio)) {
                vista.mostrarMensaje("Orden #" + servicio.getId() + " registrada (" + servicio.getMantenimientoTipo()
                        + ") en estado Pendiente.");
            } else {
                vista.mostrarMensaje("No se pudo registrar la orden de servicio.");
            }
        } catch (IllegalArgumentException e) {
            vista.mostrarMensaje(e.getMessage());
        }
    }

    private void listarPorTipo() {
        var tipos = servicioService.listarTiposMantenimiento();
        if (tipos.isEmpty()) {
            vista.mostrarMensaje("No hay tipos de mantenimiento registrados.");
            return;
        }
        vista.mostrarTiposMantenimiento(tipos);
        vista.mostrarServicios(servicioService.listarServiciosPorTipo(vista.pedirTipoMantenimiento()));
    }
}
