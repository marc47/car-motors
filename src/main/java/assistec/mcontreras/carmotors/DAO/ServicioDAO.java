package assistec.mcontreras.carmotors.DAO;

import java.sql.SQLException;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import static assistec.mcontreras.carmotors.connection.Conexion.getConexion;
import assistec.mcontreras.carmotors.model.Servicio;

public class ServicioDAO implements IServicioDAO {

    @Override
    public List<Servicio> listarServiciosCompletados() {
        List<Servicio> servicios = new ArrayList<>();
        var sql = "SELECT s.*, mt.nombre AS mantenimiento_tipo "
                + "FROM servicios s "
                + "LEFT JOIN mantenimiento_tipos mt ON mt.id = s.mantenimiento_tipo_id "
                + "WHERE s.fecha_recepcion IS NOT NULL AND s.fecha_entrega IS NOT NULL "
                + "ORDER BY mt.id IS NULL, mt.id, s.id";
        try (var con = getConexion()) {
            if (con == null) {
                return servicios; 
            }
            try (var ps = con.prepareStatement(sql); var rs = ps.executeQuery()) {
                while (rs.next()) {
                    var servicio = new Servicio();
                    servicio.setId(rs.getInt("id"));
                    servicio.setVehiculoId(rs.getInt("vehiculos_id"));
                    servicio.setMantenimientoTipoId(rs.getInt("mantenimiento_tipo_id"));
                    servicio.setMantenimientoTipo(rs.getString("mantenimiento_tipo"));
                    servicio.setFechaRecepcion(rs.getObject("fecha_recepcion", LocalDateTime.class));
                    servicio.setFechaEntrega(rs.getObject("fecha_entrega", LocalDateTime.class));
                    servicio.setDescripcionProblema(rs.getString("descripcion_problema"));
                    servicio.setCostoManoObra(rs.getBigDecimal("costo_mano_obra"));
                    servicio.setEstadoId(rs.getInt("estado_id"));
                    servicios.add(servicio);
                }
            }
        } catch (SQLException e) {
            System.out.println("Error al listar servicios completados: " + e.getMessage());
        }
        return servicios;
    }
}
