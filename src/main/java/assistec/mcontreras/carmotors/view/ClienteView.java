package assistec.mcontreras.carmotors.view;

import java.util.List;
import java.util.Scanner;

import assistec.mcontreras.carmotors.model.Cliente;

/** Vista de consola del modulo de clientes: solo muestra y pide datos. */
public class ClienteView {

    private final Scanner scanner;

    public ClienteView(Scanner scanner) {
        this.scanner = scanner;
    }

    public int mostrarMenu() {
        System.out.println();
        System.out.println("=== Clientes ===");
        System.out.println("1. Listar clientes");
        System.out.println("2. Buscar cliente por ID");
        System.out.println("3. Agregar cliente");
        System.out.println("4. Modificar cliente");
        System.out.println("5. Eliminar cliente");
        System.out.println("6. Volver al menu principal");
        return pedirEntero("Elige una opcion: ");
    }

    public int pedirId() {
        return pedirEntero("ID del cliente: ");
    }

    public Cliente pedirDatosNuevos() {
        var cliente = new Cliente();
        cliente.setNombre(pedirTexto("Nombre: ", null));
        cliente.setDocumentoIdentidad(pedirTexto("Documento de identidad: ", null));
        cliente.setTelefono(pedirTexto("Telefono: ", null));
        cliente.setEmail(pedirTexto("Email: ", null));
        return cliente;
    }

    /** Actualiza el cliente recibido; Enter conserva el valor actual. */
    public void pedirCambios(Cliente cliente) {
        System.out.println("Presiona Enter para conservar el valor actual.");
        cliente.setNombre(pedirTexto("Nombre [" + cliente.getNombre() + "]: ", cliente.getNombre()));
        cliente.setDocumentoIdentidad(pedirTexto(
                "Documento de identidad [" + cliente.getDocumentoIdentidad() + "]: ",
                cliente.getDocumentoIdentidad()));
        cliente.setTelefono(pedirTexto(
                "Telefono [" + cliente.getTelefono() + "]: ", cliente.getTelefono()));
        cliente.setEmail(pedirTexto("Email [" + cliente.getEmail() + "]: ", cliente.getEmail()));
    }

    public boolean confirmar(String pregunta) {
        System.out.print(pregunta + " (s/n): ");
        return scanner.nextLine().trim().equalsIgnoreCase("s");
    }

    public void mostrarCliente(Cliente cliente) {
        System.out.printf("ID: %d | Nombre: %s | Documento: %s | Telefono: %s | Email: %s%n",
                cliente.getId(), cliente.getNombre(), cliente.getDocumentoIdentidad(),
                cliente.getTelefono(), cliente.getEmail());
    }

    public void mostrarClientes(List<Cliente> clientes) {
        if (clientes.isEmpty()) {
            System.out.println("No hay clientes para mostrar.");
            return;
        }
        clientes.forEach(this::mostrarCliente);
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
