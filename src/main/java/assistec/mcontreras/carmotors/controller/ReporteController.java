package assistec.mcontreras.carmotors.controller;

import assistec.mcontreras.carmotors.service.ServicioService;
import assistec.mcontreras.carmotors.view.ReporteView;

// Conecta la vista de reportes con la capa de servicio. */
public class ReporteController {

    private final ReporteView vista;
    private final ServicioService servicioService;

    public ReporteController(ReporteView vista, ServicioService servicioService) {
        this.vista = vista;
        this.servicioService = servicioService;
    }

    public void iniciar() {
        int opcion;
        do {
            opcion = vista.mostrarMenu();
            switch (opcion) {
                case 1 -> vista.mostrarTiemposPromedio(servicioService.calcularTiemposPromedio());
                case 2 -> vista.mostrarMensaje("Volviendo al menu principal...");
                default -> vista.mostrarMensaje("Opcion no valida.");
            }
        } while (opcion != 2);
    }
}
