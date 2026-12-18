package assistec.mcontreras.carmotors.DAO;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import static assistec.mcontreras.carmotors.connection.Conexion.getConexion;
import assistec.mcontreras.carmotors.model.Vehiculo;

// Acceso a datos de la tabla "vehiculos". Solo SQL, sin reglas de negocio.
public class VehiculoDAO implements IVehiculoDAO {

    private static final String SELECT = "SELECT id, cliente_id, placa, marca, modelo FROM vehiculos";

    @Override
    public List<Vehiculo> listarVehiculos() {
        List<Vehiculo> vehiculos = new ArrayList<>();
        var sql = SELECT + " ORDER BY id";
        try (var con = getConexion()) {
            if (con == null) {
                return vehiculos;
            }
            try (var ps = con.prepareStatement(sql); var rs = ps.executeQuery()) {
                while (rs.next()) {
                    var vehiculo = new Vehiculo();
                    llenarVehiculo(vehiculo, rs);
                    vehiculos.add(vehiculo);
                }
            }
        } catch (SQLException e) {
            System.out.println("Error al listar vehiculos: " + e.getMessage());
        }
        return vehiculos;
    }

    @Override
    public boolean buscarVehiculoPorId(Vehiculo vehiculo) {
        var sql = SELECT + " WHERE id = ?";
        try (var con = getConexion()) {
            if (con == null) {
                return false;
            }
            try (var ps = con.prepareStatement(sql)) {
                ps.setInt(1, vehiculo.getId());
                try (var rs = ps.executeQuery()) {
                    if (rs.next()) {
                        llenarVehiculo(vehiculo, rs);
                        return true;
                    }
                }
            }
        } catch (SQLException e) {
            System.out.println("Error al buscar vehiculo por ID: " + e.getMessage());
        }
        return false;
    }

    @Override
    public boolean buscarVehiculoPorPlaca(Vehiculo vehiculo) {
        var sql = SELECT + " WHERE placa = ?";
        try (var con = getConexion()) {
            if (con == null) {
                return false;
            }
            try (var ps = con.prepareStatement(sql)) {
                ps.setString(1, vehiculo.getPlaca());
                try (var rs = ps.executeQuery()) {
                    if (rs.next()) {
                        llenarVehiculo(vehiculo, rs);
                        return true;
                    }
                }
            }
        } catch (SQLException e) {
            System.out.println("Error al buscar vehiculo por placa: " + e.getMessage());
        }
        return false;
    }

    @Override
    public boolean agregarVehiculo(Vehiculo vehiculo) {
        var sql = "INSERT INTO vehiculos (cliente_id, placa, marca, modelo) VALUES (?, ?, ?, ?)";
        try (var con = getConexion()) {
            if (con == null) {
                return false;
            }
            try (var ps = con.prepareStatement(sql)) {
                ps.setInt(1, vehiculo.getClienteId());
                ps.setString(2, vehiculo.getPlaca());
                ps.setString(3, vehiculo.getMarca());
                ps.setString(4, vehiculo.getModelo());
                return ps.executeUpdate() > 0;
            }
        } catch (SQLException e) {
            System.out.println("Error al agregar vehiculo: " + e.getMessage());
        }
        return false;
    }

    @Override
    public boolean modificarVehiculo(Vehiculo vehiculo) {
        var sql = "UPDATE vehiculos SET cliente_id = ?, placa = ?, marca = ?, modelo = ? WHERE id = ?";
        try (var con = getConexion()) {
            if (con == null) {
                return false;
            }
            try (var ps = con.prepareStatement(sql)) {
                ps.setInt(1, vehiculo.getClienteId());
                ps.setString(2, vehiculo.getPlaca());
                ps.setString(3, vehiculo.getMarca());
                ps.setString(4, vehiculo.getModelo());
                ps.setInt(5, vehiculo.getId());
                return ps.executeUpdate() > 0;
            }
        } catch (SQLException e) {
            System.out.println("Error al modificar vehiculo: " + e.getMessage());
        }
        return false;
    }

    @Override
    public boolean eliminarVehiculo(Vehiculo vehiculo) {
        var sql = "DELETE FROM vehiculos WHERE id = ?";
        try (var con = getConexion()) {
            if (con == null) {
                return false;
            }
            try (var ps = con.prepareStatement(sql)) {
                ps.setInt(1, vehiculo.getId());
                return ps.executeUpdate() > 0;
            }
        } catch (SQLException e) {
            // Si el vehiculo ya tiene servicios, la llave foranea no deja borrarlo.
            System.out.println("Error al eliminar vehiculo: " + e.getMessage());
        }
        return false;
    }

    // Copia los datos de la fila actual del ResultSet al objeto vehiculo.
    private void llenarVehiculo(Vehiculo vehiculo, ResultSet rs) throws SQLException {
        vehiculo.setId(rs.getInt("id"));
        vehiculo.setClienteId(rs.getInt("cliente_id"));
        vehiculo.setPlaca(rs.getString("placa"));
        vehiculo.setMarca(rs.getString("marca"));
        vehiculo.setModelo(rs.getString("modelo"));
    }
}
