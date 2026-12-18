package assistec.mcontreras.carmotors.DAO;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import static assistec.mcontreras.carmotors.connection.Conexion.getConexion;
import assistec.mcontreras.carmotors.model.Servicio;

public class ServicioDAO implements IServicioDAO {

    // Une servicios con su tipo de mantenimiento, su estado y la placa del vehiculo.
    private static final String SELECT = "SELECT s.*, mt.nombre AS mantenimiento_tipo, "
            + "se.nombre AS estado, v.placa "
            + "FROM servicios s "
            + "LEFT JOIN mantenimiento_tipos mt ON mt.id = s.mantenimiento_tipo_id "
            + "LEFT JOIN servicio_estados se ON se.id = s.estado_id "
            + "LEFT JOIN vehiculos v ON v.id = s.vehiculos_id ";

    @Override
    public List<Servicio> listarServiciosCompletados() {
        var sql = SELECT
                + "WHERE s.fecha_recepcion IS NOT NULL AND s.fecha_entrega IS NOT NULL "
                + "ORDER BY mt.id IS NULL, mt.id, s.id";
        return consultar(sql, "Error al listar servicios completados: ");
    }

    @Override
    public List<Servicio> listarServicios() {
        return consultar(SELECT + "ORDER BY s.id", "Error al listar servicios: ");
    }

    @Override
    public boolean agregarServicio(Servicio servicio) {
        var sql = "INSERT INTO servicios (vehiculos_id, mantenimiento_tipo_id, fecha_recepcion, fecha_entrega, "
                + "descripcion_problema, costo_mano_obra, estado_id) VALUES (?, ?, ?, ?, ?, ?, ?)";
        try (var con = getConexion()) {
            if (con == null) {
                return false;
            }
            // RETURN_GENERATED_KEYS: pide a MySQL el id que asigno con AUTO_INCREMENT.
            try (var ps = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
                ps.setInt(1, servicio.getVehiculoId());
                ps.setInt(2, servicio.getMantenimientoTipoId());
                ps.setObject(3, servicio.getFechaRecepcion());
                ps.setObject(4, servicio.getFechaEntrega());
                ps.setString(5, servicio.getDescripcionProblema());
                ps.setBigDecimal(6, servicio.getCostoManoObra());
                ps.setInt(7, servicio.getEstadoId());
                ps.executeUpdate();
                try (var llaves = ps.getGeneratedKeys()) {
                    if (llaves.next()) {
                        servicio.setId(llaves.getInt(1));
                    }
                }
                return true;
            }
        } catch (SQLException e) {
            System.out.println("Error al agregar servicio: " + e.getMessage());
        }
        return false;
    }

    // Ejecuta un SELECT de servicios y convierte cada fila en un objeto Servicio.
    private List<Servicio> consultar(String sql, String mensajeError) {
        List<Servicio> servicios = new ArrayList<>();
        try (var con = getConexion()) {
            if (con == null) {
                return servicios;
            }
            try (var ps = con.prepareStatement(sql); var rs = ps.executeQuery()) {
                while (rs.next()) {
                    servicios.add(crearServicio(rs));
                }
            }
        } catch (SQLException e) {
            System.out.println(mensajeError + e.getMessage());
        }
        return servicios;
    }

    private Servicio crearServicio(ResultSet rs) throws SQLException {
        var servicio = new Servicio();
        servicio.setId(rs.getInt("id"));
        servicio.setVehiculoId(rs.getInt("vehiculos_id"));
        servicio.setPlaca(rs.getString("placa"));
        servicio.setMantenimientoTipoId(rs.getInt("mantenimiento_tipo_id"));
        servicio.setMantenimientoTipo(rs.getString("mantenimiento_tipo"));
        servicio.setFechaRecepcion(rs.getObject("fecha_recepcion", LocalDateTime.class));
        servicio.setFechaEntrega(rs.getObject("fecha_entrega", LocalDateTime.class));
        servicio.setDescripcionProblema(rs.getString("descripcion_problema"));
        servicio.setCostoManoObra(rs.getBigDecimal("costo_mano_obra"));
        servicio.setEstadoId(rs.getInt("estado_id"));
        servicio.setEstado(rs.getString("estado"));
        return servicio;
    }
}
