package assistec.mcontreras.carmotors.service;

import java.time.Duration;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.stream.Collectors;

import assistec.mcontreras.carmotors.DAO.IServicioDAO;
import assistec.mcontreras.carmotors.model.Servicio;


public class ServicioService {

    private final IServicioDAO servicioDao;

    public ServicioService(IServicioDAO servicioDao) {
        this.servicioDao = servicioDao;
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
