package assistec.mcontreras.carmotors.DAO;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import static assistec.mcontreras.carmotors.connection.Conexion.getConexion;
import assistec.mcontreras.carmotors.model.MantenimientoTipo;

// Acceso a datos de la tabla de consulta "mantenimiento_tipos". Solo lectura.
public class MantenimientoTipoDAO implements IMantenimientoTipoDAO {

    @Override
    public List<MantenimientoTipo> listarTipos() {
        List<MantenimientoTipo> tipos = new ArrayList<>();
        var sql = "SELECT id, nombre FROM mantenimiento_tipos ORDER BY id";
        try (var con = getConexion()) {
            if (con == null) {
                return tipos;
            }
            try (var ps = con.prepareStatement(sql); var rs = ps.executeQuery()) {
                while (rs.next()) {
                    tipos.add(new MantenimientoTipo(rs.getInt("id"), rs.getString("nombre")));
                }
            }
        } catch (SQLException e) {
            System.out.println("Error al listar tipos de mantenimiento: " + e.getMessage());
        }
        return tipos;
    }

    @Override
    public boolean buscarTipoPorId(MantenimientoTipo tipo) {
        var sql = "SELECT id, nombre FROM mantenimiento_tipos WHERE id = ?";
        try (var con = getConexion()) {
            if (con == null) {
                return false;
            }
            try (var ps = con.prepareStatement(sql)) {
                ps.setInt(1, tipo.getId());
                try (var rs = ps.executeQuery()) {
                    if (rs.next()) {
                        tipo.setNombre(rs.getString("nombre"));
                        return true;
                    }
                }
            }
        } catch (SQLException e) {
            System.out.println("Error al buscar tipo de mantenimiento: " + e.getMessage());
        }
        return false;
    }
}
