package assistec.mcontreras.carmotors.controller;

import assistec.mcontreras.carmotors.model.Vehiculo;
import assistec.mcontreras.carmotors.service.VehiculoService;
import assistec.mcontreras.carmotors.view.VehiculoView;

// Conecta la vista de vehiculos con la capa de servicio.
public class VehiculoController {

    private final VehiculoView vista;
    private final VehiculoService vehiculoService;

    public VehiculoController(VehiculoView vista, VehiculoService vehiculoService) {
        this.vista = vista;
        this.vehiculoService = vehiculoService;
    }

    public void iniciar() {
        int opcion;
        do {
            opcion = vista.mostrarMenu();
            switch (opcion) {
                case 1 -> vista.mostrarVehiculos(vehiculoService.listarVehiculos());
                case 2 -> buscar();
                case 3 -> agregar();
                case 4 -> modificar();
                case 5 -> eliminar();
                case 6 -> vista.mostrarMensaje("Volviendo...");
                default -> vista.mostrarMensaje("Opcion no valida.");
            }
        } while (opcion != 6);
    }

    private void buscar() {
        var vehiculo = buscarPorPlaca();
        if (vehiculo != null) {
            vista.mostrarVehiculo(vehiculo);
        }
    }

    private void agregar() {
        try {
            var agregado = vehiculoService.agregarVehiculo(vista.pedirDatosNuevos());
            vista.mostrarMensaje(agregado ? "Vehiculo agregado." : "No se pudo agregar el vehiculo.");
        } catch (IllegalArgumentException e) {
            vista.mostrarMensaje(e.getMessage());
        }
    }

    private void modificar() {
        var vehiculo = buscarPorPlaca();
        if (vehiculo == null) {
            return;
        }
        vista.pedirCambios(vehiculo);
        try {
            var modificado = vehiculoService.modificarVehiculo(vehiculo);
            vista.mostrarMensaje(modificado ? "Vehiculo modificado." : "No se pudo modificar el vehiculo.");
        } catch (IllegalArgumentException e) {
            vista.mostrarMensaje(e.getMessage());
        }
    }

    private void eliminar() {
        var vehiculo = buscarPorPlaca();
        if (vehiculo == null) {
            return;
        }
        vista.mostrarVehiculo(vehiculo);
        if (!vista.confirmar("Eliminar este vehiculo?")) {
            vista.mostrarMensaje("Operacion cancelada.");
            return;
        }
        var eliminado = vehiculoService.eliminarVehiculo(vehiculo);
        vista.mostrarMensaje(eliminado ? "Vehiculo eliminado."
                : "No se pudo eliminar el vehiculo (puede tener servicios registrados).");
    }

    private Vehiculo buscarPorPlaca() {
        var placa = vista.pedirPlaca();
        var vehiculo = vehiculoService.buscarPorPlaca(placa);
        if (vehiculo == null) {
            vista.mostrarMensaje("No se encontro un vehiculo con placa " + placa + ".");
        }
        return vehiculo;
    }
}
