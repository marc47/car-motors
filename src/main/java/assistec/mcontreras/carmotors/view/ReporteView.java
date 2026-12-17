package assistec.mcontreras.carmotors.view;

import java.time.Duration;
import java.util.Map;
import java.util.Scanner;

// Vista reportes administrativos.

public class ReporteView {

    private static final String dobleLinea = "=".repeat(61);
    private static final String unaLinea = "-".repeat(61);
    private static final String formato = "%-21s | %s%n";

    private final Scanner scanner;

    public ReporteView(Scanner scanner) {
        this.scanner = scanner;
    }

    public int mostrarMenu() {
        System.out.println();
        System.out.println("*** Reportes Administrador ***");
        System.out.println("1. Ver Tiempos Promedio de Reparación");
        System.out.println("2. Volver al menu principal");
        return pedirEntero("Elige una opcion: ");
    }

    public void mostrarTiemposPromedio(Map<String, Duration> promedios) {
        System.out.println();
        System.out.println(dobleLinea);
        System.out.println("        INFORME DE TIEMPOS PROMEDIO DE REPARACIÓN");
        System.out.println(dobleLinea);
        System.out.println();
        System.out.printf(formato, "Tipo de Mantenimiento", "Tiempo Promedio de Finalización");
        System.out.println(unaLinea);
        if (promedios.isEmpty()) {
            System.out.println("No hay servicios completados para mostrar.");
        }
        promedios.forEach((tipo, promedio) ->
                System.out.printf(formato, tipo, formatearDuracion(promedio)));
        System.out.println(unaLinea);
    }

    public void mostrarMensaje(String mensaje) {
        System.out.println(mensaje);
    }

    private String formatearDuracion(Duration duracion) {
        return String.format("%d Días, %d Horas, %d Minutos",
                duracion.toDays(), duracion.toHoursPart(), duracion.toMinutesPart());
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
}
