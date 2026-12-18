package assistec.mcontreras.carmotors.view;

import java.util.List;
import java.util.Scanner;

import assistec.mcontreras.carmotors.model.Vehiculo;

// Vista de consola del modulo de vehiculos: solo muestra y pide datos.
public class VehiculoView {

    private final Scanner scanner;

    public VehiculoView(Scanner scanner) {
        this.scanner = scanner;
    }

    public int mostrarMenu() {
        System.out.println();
        System.out.println("=== Vehiculos ===");
        System.out.println("1. Listar vehiculos");
        System.out.println("2. Buscar vehiculo por placa");
        System.out.println("3. Agregar vehiculo");
        System.out.println("4. Modificar vehiculo");
        System.out.println("5. Eliminar vehiculo");
        System.out.println("6. Volver");
        return pedirEntero("Elige una opcion: ");
    }

    public String pedirPlaca() {
        return pedirTexto("Placa del vehiculo: ", null);
    }

    public Vehiculo pedirDatosNuevos() {
        var vehiculo = new Vehiculo();
        vehiculo.setClienteId(pedirEntero("ID del cliente propietario: "));
        vehiculo.setPlaca(pedirTexto("Placa (ej. P-123ABC): ", null));
        vehiculo.setMarca(pedirTexto("Marca: ", null));
        vehiculo.setModelo(pedirTexto("Modelo: ", null));
        return vehiculo;
    }

    // Actualiza el vehiculo recibido; Enter conserva el valor actual.
    public void pedirCambios(Vehiculo vehiculo) {
        System.out.println("Presiona Enter para conservar el valor actual.");
        var clienteId = pedirTexto("ID del cliente [" + vehiculo.getClienteId() + "]: ",
                String.valueOf(vehiculo.getClienteId()));
        try {
            vehiculo.setClienteId(Integer.parseInt(clienteId));
        } catch (NumberFormatException e) {
            System.out.println("ID no valido, se conserva el actual.");
        }
        vehiculo.setPlaca(pedirTexto("Placa [" + vehiculo.getPlaca() + "]: ", vehiculo.getPlaca()));
        vehiculo.setMarca(pedirTexto("Marca [" + vehiculo.getMarca() + "]: ", vehiculo.getMarca()));
        vehiculo.setModelo(pedirTexto("Modelo [" + vehiculo.getModelo() + "]: ", vehiculo.getModelo()));
    }

    public boolean confirmar(String pregunta) {
        System.out.print(pregunta + " (s/n): ");
        return scanner.nextLine().trim().equalsIgnoreCase("s");
    }

    public void mostrarVehiculo(Vehiculo vehiculo) {
        System.out.printf("ID: %d | Placa: %s | Marca: %s | Modelo: %s | Cliente ID: %d%n",
                vehiculo.getId(), vehiculo.getPlaca(), vehiculo.getMarca(),
                vehiculo.getModelo(), vehiculo.getClienteId());
    }

    public void mostrarVehiculos(List<Vehiculo> vehiculos) {
        if (vehiculos.isEmpty()) {
            System.out.println("No hay vehiculos para mostrar.");
            return;
        }
        vehiculos.forEach(this::mostrarVehiculo);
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

    // Si valorActual es null, el dato es obligatorio.
    private String pedirTexto(String etiqueta, String valorActual) {
        while (true) {
            System.out.print(etiqueta);
            var texto = scanner.nextLine().trim();
            if (!texto.isEmpty()) {
                return texto;
            }
            if (valorActual != null) {
                return valorActual;
            }
            System.out.println("Este dato es obligatorio.");
        }
    }
}
