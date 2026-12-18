package assistec.mcontreras.carmotors.DAO;

import java.util.List;

import assistec.mcontreras.carmotors.model.Vehiculo;

public interface IVehiculoDAO {

    List<Vehiculo> listarVehiculos();
    boolean buscarVehiculoPorId(Vehiculo vehiculo);
    boolean buscarVehiculoPorPlaca(Vehiculo vehiculo);
    boolean agregarVehiculo(Vehiculo vehiculo);
    boolean modificarVehiculo(Vehiculo vehiculo);
    boolean eliminarVehiculo(Vehiculo vehiculo);

}
