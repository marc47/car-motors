package assistec.mcontreras.carmotors.DAO;

import java.util.List;

import assistec.mcontreras.carmotors.model.Servicio;

public interface IServicioDAO {

    // Servicios existentes por entregar.
    List<Servicio> listarServiciosCompletados();

}
