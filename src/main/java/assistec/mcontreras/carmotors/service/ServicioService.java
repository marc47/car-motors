package assistec.mcontreras.carmotors.service;

import java.math.BigDecimal;
import java.time.Duration;
import java.time.LocalDateTime;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.stream.Collectors;

import assistec.mcontreras.carmotors.DAO.IMantenimientoTipoDAO;
import assistec.mcontreras.carmotors.DAO.IServicioDAO;
import assistec.mcontreras.carmotors.DAO.IVehiculoDAO;
import assistec.mcontreras.carmotors.model.MantenimientoTipo;
import assistec.mcontreras.carmotors.model.Servicio;
import assistec.mcontreras.carmotors.model.Vehiculo;


public class ServicioService {

    // Id del estado "Pendiente" en la tabla servicio_estados (ver data.sql).
    public static final int ESTADO_PENDIENTE = 1;

    private final IServicioDAO servicioDao;
    private final IVehiculoDAO vehiculoDao;
    private final IMantenimientoTipoDAO mantenimientoTipoDao;

    public ServicioService(IServicioDAO servicioDao, IVehiculoDAO vehiculoDao,
                           IMantenimientoTipoDAO mantenimientoTipoDao) {
        this.servicioDao = servicioDao;
        this.vehiculoDao = vehiculoDao;
        this.mantenimientoTipoDao = mantenimientoTipoDao;
    }

    public List<Servicio> listarServicios() {
        return servicioDao.listarServicios();
    }

    public List<MantenimientoTipo> listarTiposMantenimiento() {
        return mantenimientoTipoDao.listarTipos();
    }

    // Filtra con Stream las ordenes de un tipo de mantenimiento (Preventivo, Correctivo...).
    public List<Servicio> listarServiciosPorTipo(int mantenimientoTipoId) {
        return servicioDao.listarServicios().stream()
                .filter(servicio -> servicio.getMantenimientoTipoId() == mantenimientoTipoId)
                .toList();
    }

    // Devuelve el vehiculo con esa placa, o null si no existe.
    public Vehiculo buscarVehiculoPorPlaca(String placa) {
        var vehiculo = new Vehiculo();
        vehiculo.setPlaca(placa == null ? "" : placa.trim().toUpperCase().replace("-", "").replace(" ", ""));
        if (vehiculoDao.buscarVehiculoPorPlaca(vehiculo)) {
            return vehiculo;
        }
        return null;
    }

    // Registro de nueva orden de servicio.
    // Validador de datos.
    public boolean registrarServicio(Servicio servicio) {
        if (!vehiculoDao.buscarVehiculoPorId(new Vehiculo(servicio.getVehiculoId()))) {
            throw new IllegalArgumentException("No existe un vehiculo con ID " + servicio.getVehiculoId() + ".");
        }
        var tipo = new MantenimientoTipo(servicio.getMantenimientoTipoId());
        if (!mantenimientoTipoDao.buscarTipoPorId(tipo)) {
            throw new IllegalArgumentException("No existe un tipo de mantenimiento con ID "
                    + servicio.getMantenimientoTipoId() + ".");
        }
        if (servicio.getDescripcionProblema() == null || servicio.getDescripcionProblema().isBlank()) {
            throw new IllegalArgumentException("La descripcion del problema es obligatoria.");
        }
        if (servicio.getCostoManoObra() == null || servicio.getCostoManoObra().compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("El costo de mano de obra no puede ser negativo.");
        }

        servicio.setMantenimientoTipo(tipo.getNombre());
        servicio.setFechaRecepcion(LocalDateTime.now().withNano(0));
        servicio.setFechaEntrega(null);             // se llena cuando se entrega el vehiculo
        servicio.setEstadoId(ESTADO_PENDIENTE);     // Estado por defecto.
        return servicioDao.agregarServicio(servicio);
    }

    
    public Map<String, Duration> calcularTiemposPromedio() {
        return servicioDao.listarServiciosCompletados().stream()
                .filter(servicio -> !calcularDuracion(servicio).isNegative())
                .collect(Collectors.groupingBy(
                        servicio -> Objects.requireNonNullElse(servicio.getMantenimientoTipo(), "Sin clasificar"),
                        LinkedHashMap::new, 
                        Collectors.collectingAndThen(
                                Collectors.averagingLong(servicio -> calcularDuracion(servicio).toSeconds()),
                                segundos -> Duration.ofMinutes(Math.round(segundos / 60)))));
    }

    private Duration calcularDuracion(Servicio servicio) {
        return Duration.between(servicio.getFechaRecepcion(), servicio.getFechaEntrega());
    }
}
