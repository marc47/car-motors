

package assistec.mcontreras.carmotors.model;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Objects;


public class Lote {

    private int id;
    private String codigo;
    private int repuestoId;
    private int proveedorId;
    private int cantidad;
    private LocalDateTime fechaIngreso;
    private LocalDate fechaCaducidad; 

    public Lote() {
    }

    public Lote(int id) {
        this.id = id;
    }

    
    public Lote(int id, String codigo, int repuestoId, int proveedorId, int cantidad, LocalDateTime fechaIngreso, LocalDate fechaCaducidad) {
        this.id = id;
        this.codigo = codigo;
        this.repuestoId = repuestoId;
        this.proveedorId = proveedorId;
        this.cantidad = cantidad;
        this.fechaIngreso = fechaIngreso;
        this.fechaCaducidad = fechaCaducidad;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public int getRepuestoId() {
        return repuestoId;
    }

    public void setRepuestoId(int repuestoId) {
        this.repuestoId = repuestoId;
    }

    public int getProveedorId() {
        return proveedorId;
    }

    public void setProveedorId(int proveedorId) {
        this.proveedorId = proveedorId;
    }

    public int getCantidad() {
        return cantidad;
    }

    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }

    public LocalDateTime getFechaIngreso() {
        return fechaIngreso;
    }

    public void setFechaIngreso(LocalDateTime fechaIngreso) {
        this.fechaIngreso = fechaIngreso;
    }

    public LocalDate getFechaCaducidad() {
        return fechaCaducidad;
    }

    public void setFechaCaducidad(LocalDate fechaCaducidad) {
        this.fechaCaducidad = fechaCaducidad;
    }

    @Override
    public String toString() {
        return "Lote{" + "id=" + id + ", codigo=" + codigo + ", repuestoId=" + repuestoId + ", proveedorId=" + proveedorId + ", cantidad=" + cantidad + ", fechaIngreso=" + fechaIngreso + ", fechaCaducidad=" + fechaCaducidad + '}';
    }

    @Override
    public int hashCode() {
        int hash = 7;
        hash = 61 * hash + this.id;
        hash = 61 * hash + Objects.hashCode(this.codigo);
        hash = 61 * hash + this.repuestoId;
        hash = 61 * hash + this.proveedorId;
        hash = 61 * hash + this.cantidad;
        hash = 61 * hash + Objects.hashCode(this.fechaIngreso);
        hash = 61 * hash + Objects.hashCode(this.fechaCaducidad);
        return hash;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null) {
            return false;
        }
        if (getClass() != obj.getClass()) {
            return false;
        }
        final Lote other = (Lote) obj;
        if (this.id != other.id) {
            return false;
        }
        if (this.repuestoId != other.repuestoId) {
            return false;
        }
        if (this.proveedorId != other.proveedorId) {
            return false;
        }
        if (this.cantidad != other.cantidad) {
            return false;
        }
        if (!Objects.equals(this.codigo, other.codigo)) {
            return false;
        }
        if (!Objects.equals(this.fechaIngreso, other.fechaIngreso)) {
            return false;
        }
        return Objects.equals(this.fechaCaducidad, other.fechaCaducidad);
    }
    
    
    
    
}

