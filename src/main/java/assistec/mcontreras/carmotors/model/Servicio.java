package assistec.mcontreras.carmotors.model;

import java.math.BigDecimal;
import java.time.LocalDateTime;


public class Servicio {

    private int id;
    private int vehiculoId;
    private int mantenimientoTipoId;
    private String mantenimientoTipo; 
    private LocalDateTime fechaRecepcion;
    private LocalDateTime fechaEntrega;
    private String descripcionProblema;
    private BigDecimal costoManoObra;
    private int estadoId;
    private String estado;      // nombre del estado (viene del JOIN con servicio_estados)
    private String placa;       // placa del vehiculo (viene del JOIN con vehiculos)

    public Servicio() {
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getVehiculoId() {
        return vehiculoId;
    }

    public void setVehiculoId(int vehiculoId) {
        this.vehiculoId = vehiculoId;
    }

    public int getMantenimientoTipoId() {
        return mantenimientoTipoId;
    }

    public void setMantenimientoTipoId(int mantenimientoTipoId) {
        this.mantenimientoTipoId = mantenimientoTipoId;
    }

    public String getMantenimientoTipo() {
        return mantenimientoTipo;
    }

    public void setMantenimientoTipo(String mantenimientoTipo) {
        this.mantenimientoTipo = mantenimientoTipo;
    }

    public LocalDateTime getFechaRecepcion() {
        return fechaRecepcion;
    }

    public void setFechaRecepcion(LocalDateTime fechaRecepcion) {
        this.fechaRecepcion = fechaRecepcion;
    }

    public LocalDateTime getFechaEntrega() {
        return fechaEntrega;
    }

    public void setFechaEntrega(LocalDateTime fechaEntrega) {
        this.fechaEntrega = fechaEntrega;
    }

    public String getDescripcionProblema() {
        return descripcionProblema;
    }

    public void setDescripcionProblema(String descripcionProblema) {
        this.descripcionProblema = descripcionProblema;
    }

    public BigDecimal getCostoManoObra() {
        return costoManoObra;
    }

    public void setCostoManoObra(BigDecimal costoManoObra) {
        this.costoManoObra = costoManoObra;
    }

    public int getEstadoId() {
        return estadoId;
    }

    public void setEstadoId(int estadoId) {
        this.estadoId = estadoId;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public String getPlaca() {
        return placa;
    }

    public void setPlaca(String placa) {
        this.placa = placa;
    }

    @Override
    public String toString() {
        return "Servicio{id=" + id + ", placa=" + placa + ", mantenimientoTipo=" + mantenimientoTipo
                + ", estado=" + estado + ", fechaRecepcion=" + fechaRecepcion + ", fechaEntrega=" + fechaEntrega + '}';
    }
}
