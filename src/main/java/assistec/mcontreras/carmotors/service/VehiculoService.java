package assistec.mcontreras.carmotors.service;

import java.util.List;

import assistec.mcontreras.carmotors.DAO.IClienteDAO;
import assistec.mcontreras.carmotors.DAO.IVehiculoDAO;
import assistec.mcontreras.carmotors.model.Cliente;
import assistec.mcontreras.carmotors.model.Vehiculo;

// Reglas de negocio de los vehiculos: validaciones antes de guardar en la base de datos.
public class VehiculoService {

    // Placa guatemalteca: letra(s) del tipo + 3 numeros + 3 letras (ej. P-123ABC).
    // Tipos: P = Particular, M = Moto, C = Comercial, A = Alquiler, U = Urbano,
    //        O = Oficial, TC = Transporte de carga, CD = Cuerpo diplomatico, MI = Mision internacional.
    // Se guarda sin guion: P123ABC.
    private static final String FORMATO_PLACA = "(P|M|C|A|U|O|TC|CD|MI)[0-9]{3}[A-Z]{3}";

    private final IVehiculoDAO vehiculoDao;
    private final IClienteDAO clienteDao;

    public VehiculoService(IVehiculoDAO vehiculoDao, IClienteDAO clienteDao) {
        this.vehiculoDao = vehiculoDao;
        this.clienteDao = clienteDao;
    }

    public List<Vehiculo> listarVehiculos() {
        return vehiculoDao.listarVehiculos();
    }

    // Devuelve el vehiculo con la placa, o null si no existe.
    public Vehiculo buscarPorPlaca(String placa) {
        var vehiculo = new Vehiculo();
        vehiculo.setPlaca(normalizarPlaca(placa));
        if (vehiculoDao.buscarVehiculoPorPlaca(vehiculo)) {
            return vehiculo;
        }
        return null;
    }

    public boolean agregarVehiculo(Vehiculo vehiculo) {
        validar(vehiculo);
        if (buscarPorPlaca(vehiculo.getPlaca()) != null) {
            throw new IllegalArgumentException("Ya existe un vehiculo con la placa " + vehiculo.getPlaca() + ".");
        }
        return vehiculoDao.agregarVehiculo(vehiculo);
    }

    // Metodo validador de placa y vehiculo.
    public boolean modificarVehiculo(Vehiculo vehiculo) {
        validar(vehiculo);
        var otro = buscarPorPlaca(vehiculo.getPlaca());
        if (otro != null && otro.getId() != vehiculo.getId()) {
            throw new IllegalArgumentException("La placa " + vehiculo.getPlaca() + " ya pertenece a otro vehiculo.");
        }
        return vehiculoDao.modificarVehiculo(vehiculo);
    }

    public boolean eliminarVehiculo(Vehiculo vehiculo) {
        return vehiculoDao.eliminarVehiculo(vehiculo);
    }

    // Manejo de ecepcion.
    private void validar(Vehiculo vehiculo) {
        vehiculo.setPlaca(normalizarPlaca(vehiculo.getPlaca()));
        if (!vehiculo.getPlaca().matches(FORMATO_PLACA)) {
            throw new IllegalArgumentException("Placa invalida. Usa el formato P-123ABC (particular), M-123ABC (moto) o C-123ABC (comercial).");
        }
        if (vehiculo.getMarca() == null || vehiculo.getMarca().isBlank()) {
            throw new IllegalArgumentException("La marca es obligatoria.");
        }
        if (!clienteDao.buscarClientePorId(new Cliente(vehiculo.getClienteId()))) {
            throw new IllegalArgumentException("No existe un cliente con ID " + vehiculo.getClienteId() + ".");
        }
    }

    // muestra la placa en mayusculas, sin guiones ni espacios.
    private String normalizarPlaca(String placa) {
        if (placa == null) {
            return "";
        }
        return placa.trim().toUpperCase().replace("-", "").replace(" ", "");
    }
}
