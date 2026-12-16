
package assistec.mcontreras.carmotors.DAO;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import assistec.mcontreras.carmotors.connection.Conexion;
import static assistec.mcontreras.carmotors.connection.Conexion.getConexion;
import assistec.mcontreras.carmotors.model.Cliente;



public class ClienteDAO implements IClienteDAO{

    @Override
    public List<Cliente> listarClientes() {
        List<Cliente> clientes = new ArrayList<>();
        PreparedStatement ps;
        ResultSet rs;
        Connection con = Conexion.getConexion();
        String sql = "SELECT * FROM clientes ORDER BY id";
        try{
            ps = con.prepareStatement(sql);
            rs = ps.executeQuery();
            while(rs.next()){
                var cliente = new Cliente();
                cliente.setId(rs.getInt("id"));
                cliente.setNombre(rs.getString("nombre"));
                cliente.setDocumentoIdentidad(rs.getString("documento_identidad"));
                cliente.setTelefono(rs.getString("telefono"));
                cliente.setEmail(rs.getString("email"));
                clientes.add(cliente);
            }
        }catch (Exception e){
            System.out.println("Error al listar clientes: " + e.getMessage());
        }
        finally {
            try{
                con.close();
            } catch (Exception e){
                System.out.println("Error al cerrar la conexion: " + e.getMessage());
            }
            
        }
        return clientes;
    }

    @Override
    public boolean buscarClientePorId(Cliente cliente) {
        PreparedStatement ps;
        ResultSet rs;
        var con = getConexion();
        var sql = "SELECT * FROM clientes WHERE id = ?";
        try {
            ps = con.prepareStatement(sql);
            ps.setInt(1, cliente.getId());
            rs = ps.executeQuery();
            if(rs.next()){
                cliente.setNombre(rs.getString("nombre"));
                cliente.setDocumentoIdentidad(rs.getString("documento_identidad"));
                cliente.setTelefono(rs.getString("telefono"));
                cliente.setEmail(rs.getString("email"));
                return true;
            }
        }catch (Exception e){
            System.out.println("Error al recuperar cliente por ID: " + e.getMessage());
        }
        finally {
            try{
                con.close();
            }catch (Exception e) {
                System.out.println("Error al cerrar la conexion: " + e.getMessage());
            }
        }
        return false;
    }

    @Override
    public boolean agregarCliente(Cliente cliente) {
        PreparedStatement ps;
        Connection con = getConexion();
        String sql = "INSERT INTO clientes(nombre, documento_identidad, telefono, email) "
                    + "VALUES(?, ?, ?, ?)"; 
        try {
            ps = con.prepareStatement(sql);
            ps.setString(1, cliente.getNombre());
            ps.setString(2, cliente.getDocumentoIdentidad());
            ps.setString(3, cliente.getTelefono());
            ps.setString(4, cliente.getEmail());
            ps.execute();
            return true;
            
        }catch (Exception e){
            System.out.println("Error al agregar al cliente: " + e.getMessage());
        }
        finally {
            try{
                con.close();
            }catch (Exception e) {
                System.out.println("Error al cerrar la conexion: " + e.getMessage());
            }
        }
        return false;

    }

    @Override
    public boolean modificarCliente(Cliente cliente) {
        PreparedStatement ps;
        Connection con = getConexion();
        String sql = "UPDATE clientes SET nombre = ?, documento_identidad = ?, telefono = ?, email = ? WHERE id = ?";
        try {
            ps = con.prepareStatement(sql);
            ps.setString(1, cliente.getNombre());
            ps.setString(2, cliente.getDocumentoIdentidad());
            ps.setString(3, cliente.getTelefono());
            ps.setString(4, cliente.getEmail());
            ps.setInt(5, cliente.getId());
            ps.execute();
            return true;
        }catch (Exception e){
            System.out.println("Error al modificar cliente: " + e.getMessage());
        }
        finally {
            try{
                con.close();
            }catch (Exception e) {
                System.out.println("Error al cerrar la conexion: " + e.getMessage());
            }
        }
        return false;
    }

    @Override
    public boolean eliminarCliente(Cliente cliente) {
        PreparedStatement ps;
        Connection con = getConexion();
        String sql = "DELETE FROM clientes WHERE id = ?";
        try {
            ps = con.prepareStatement(sql);
            ps.setInt(1, cliente.getId());
            ps.execute();
            return true;
        }catch (Exception e){
            System.out.println("Error al eliminar cliente: " + e.getMessage());
        }
        finally {
            try{
                con.close();
            }catch (Exception e) {
                System.out.println("Error al cerrar la conexion: " + e.getMessage());
            }
        }
        return false;
    }
    
    
    public static void main(String[] args) {
       IClienteDAO clienteDao = new ClienteDAO();
        
     // buscar Cliente por ID P2
     
     /** var cliente1 = new Cliente(2);
        System.out.println("Cliente antes de la usqueda: " + cliente1);
        var encontrado = clienteDao.buscarClientePorId(cliente1);
        if(encontrado)
            System.out.println("Cliente encontrado: " + cliente1);
        else
            System.out.println("No se encontro cliente: " + cliente1);*/
        
     var nuevoCliente = new Cliente("Marco", "82188", "33197954", "marco@gmail.com");
     var agregado = clienteDao.agregarCliente(nuevoCliente);
        if(agregado)
            System.out.println("Cliente agregado: " + nuevoCliente);
        else
            System.out.println("No se agregò  el cliente: " + nuevoCliente);
      
    // listar clientes P1
    System.out.println("Listar clientes");
    var clientes = clienteDao.listarClientes();
    clientes.forEach(System.out::println);  //usar lambda
    
    }
    
    
}
