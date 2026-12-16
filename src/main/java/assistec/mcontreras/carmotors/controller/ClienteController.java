package assistec.mcontreras.carmotors.controller;

import assistec.mcontreras.carmotors.DAO.IClienteDAO;
import assistec.mcontreras.carmotors.model.Cliente;
import assistec.mcontreras.carmotors.view.ClienteView;

/** Conecta la vista de clientes con el acceso a datos. */
public class ClienteController {

    private final ClienteView vista;
    private final IClienteDAO clienteDao;

    public ClienteController(ClienteView vista, IClienteDAO clienteDao) {
        this.vista = vista;
        this.clienteDao = clienteDao;
    }

    public void iniciar() {
        int opcion;
        do {
            opcion = vista.mostrarMenu();
            switch (opcion) {
                case 1 -> vista.mostrarClientes(clienteDao.listarClientes());
                case 2 -> buscar();
                case 3 -> agregar();
                case 4 -> modificar();
                case 5 -> eliminar();
                case 6 -> vista.mostrarMensaje("Volviendo al menu principal...");
                default -> vista.mostrarMensaje("Opcion no valida.");
            }
        } while (opcion != 6);
    }

    private void buscar() {
        var cliente = buscarPorId();
        if (cliente != null) {
            vista.mostrarCliente(cliente);
        }
    }

    private void agregar() {
        var agregado = clienteDao.agregarCliente(vista.pedirDatosNuevos());
        vista.mostrarMensaje(agregado ? "Cliente agregado." : "No se pudo agregar el cliente.");
    }

    private void modificar() {
        var cliente = buscarPorId();
        if (cliente == null) {
            return;
        }
        vista.pedirCambios(cliente);
        var modificado = clienteDao.modificarCliente(cliente);
        vista.mostrarMensaje(modificado ? "Cliente modificado." : "No se pudo modificar el cliente.");
    }

    private void eliminar() {
        var cliente = buscarPorId();
        if (cliente == null) {
            return;
        }
        vista.mostrarCliente(cliente);
        if (!vista.confirmar("Eliminar este cliente?")) {
            vista.mostrarMensaje("Operacion cancelada.");
            return;
        }
        var eliminado = clienteDao.eliminarCliente(cliente);
        vista.mostrarMensaje(eliminado ? "Cliente eliminado." : "No se pudo eliminar el cliente.");
    }

    private Cliente buscarPorId() {
        var cliente = new Cliente(vista.pedirId());
        if (clienteDao.buscarClientePorId(cliente)) {
            return cliente;
        }
        vista.mostrarMensaje("No se encontro un cliente con ID " + cliente.getId() + ".");
        return null;
    }
}
