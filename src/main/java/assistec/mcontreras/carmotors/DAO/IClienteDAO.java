
package assistec.mcontreras.carmotors.DAO;

import java.util.List;
import assistec.mcontreras.carmotors.model.Cliente;

public interface IClienteDAO {
    
    List<Cliente> listarClientes();
    boolean buscarClientePorId(Cliente cliente);
    boolean agregarCliente(Cliente cliente);
    boolean modificarCliente(Cliente cliente);
    boolean eliminarCliente(Cliente cliente);
    
}
