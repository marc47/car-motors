package assistec.mcontreras.carmotors.DAO;

import java.util.List;

import assistec.mcontreras.carmotors.model.MantenimientoTipo;

public interface IMantenimientoTipoDAO {

    List<MantenimientoTipo> listarTipos();
    boolean buscarTipoPorId(MantenimientoTipo tipo);

}
