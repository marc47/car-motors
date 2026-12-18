package assistec.mcontreras.carmotors.view;

import java.math.BigDecimal;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Scanner;

import assistec.mcontreras.carmotors.model.MantenimientoTipo;
import assistec.mcontreras.carmotors.model.Servicio;
import assistec.mcontreras.carmotors.model.Vehiculo;

// Vista de consola del modulo de servicios: 
public class ServicioView {

    private static final DateTimeFormatter formatoFecha = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");
    private static final String formato = "%-4s | %-8s | %-11s | %-11s | %-16s | %12s | %s%n";
    private static final String linea = "-".repeat(100);

    private final Scanner scanner;

    public ServicioView(Scanner scanner) {
        this.scanner = scanner;
    }

    public int mostrarMenu() {
        System.out.println();
        System.out.println("=== Servicios ===");
        System.out.println("1. Listar ordenes de servicio");
        System.out.println("2. Registrar nueva orden de servicio");
        System.out.println("3. Listar ordenes por tipo de mantenimiento");
        System.out.println("4. Vehiculos");
        System.out.println("5. Volver al menu principal");
        return pedirEntero("Elige una opcion: ");
    }

    public String pedirPlaca() {
        return pedirTexto("Placa del vehiculo: ");
    }

    public void mostrarVehiculo(Vehiculo vehiculo) {
        System.out.printf("Vehiculo: %s %s | Placa: %s | Cliente ID: %d%n",
                vehiculo.getMarca(), vehiculo.getModelo(), vehiculo.getPlaca(), vehiculo.getClienteId());
    }

    public void mostrarTiposMantenimiento(List<MantenimientoTipo> tipos) {
        System.out.println("Tipos de mantenimiento:");
        tipos.forEach(tipo -> System.out.println("  " + tipo.getId() + ". " + tipo.getNombre()));
    }

    public int pedirTipoMantenimiento() {
        return pedirEntero("ID del tipo de mantenimiento: ");
    }

   
    public Servicio pedirDatosServicio() {
        var servicio = new Servicio();
        servicio.setMantenimientoTipoId(pedirTipoMantenimiento());
        servicio.setDescripcionProblema(pedirTexto("Descripcion del problema: "));
        servicio.setCostoManoObra(pedirDecimal("Costo de mano de obra (Q): "));
        return servicio;
    }

    public void mostrarServicios(List<Servicio> servicios) {
        if (servicios.isEmpty()) {
            System.out.println("No hay ordenes de servicio para mostrar.");
            return;
        }
        System.out.println(linea);
        System.out.printf(formato, "ID", "Placa", "Tipo", "Estado", "Recepcion", "Mano de obra", "Descripcion");
        System.out.println(linea);
        servicios.forEach(this::mostrarServicio);
        System.out.println(linea);
    }

    public void mostrarServicio(Servicio servicio) {
        System.out.printf(formato,
                servicio.getId(),
                servicio.getPlaca(),
                servicio.getMantenimientoTipo(),
                servicio.getEstado(),
                servicio.getFechaRecepcion() == null ? "-" : servicio.getFechaRecepcion().format(formatoFecha),
                servicio.getCostoManoObra() == null ? "-" : String.format("Q%,.2f", servicio.getCostoManoObra()),
                servicio.getDescripcionProblema());
    }

    public void mostrarMensaje(String mensaje) {
        System.out.println(mensaje);
    }

    private int pedirEntero(String etiqueta) {
        while (true) {
            System.out.print(etiqueta);
            try {
                return Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Ingresa un numero valido.");
            }
        }
    }

    
    private BigDecimal pedirDecimal(String etiqueta) {
        while (true) {
            System.out.print(etiqueta);
            try {
                return new BigDecimal(scanner.nextLine().trim().replace(",", ""));
            } catch (NumberFormatException e) {
                System.out.println("Ingresa un valor numerico valido (ej. 350.50).");
            }
        }
    }

    private String pedirTexto(String etiqueta) {
        while (true) {
            System.out.print(etiqueta);
            var texto = scanner.nextLine().trim();
            if (!texto.isEmpty()) {
                return texto;
            }
            System.out.println("Este dato es obligatorio.");
        }
    }
}
