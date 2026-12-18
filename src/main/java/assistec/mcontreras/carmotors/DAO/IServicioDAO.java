package assistec.mcontreras.carmotors.DAO;

import java.util.List;

import assistec.mcontreras.carmotors.model.Servicio;

public interface IServicioDAO {

    // Servicios existentes por entregar.
    List<Servicio> listarServiciosCompletados();

    // Todas las ordenes de servicio, (placa, tipo de mantenimiento, estado)
    List<Servicio> listarServicios();

    // Guarda una orden nueva y le asigna al objeto el id generado por la base de datos.
    boolean agregarServicio(Servicio servicio);

}
