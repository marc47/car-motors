package assistec.mcontreras.carmotors.model;

// Representa la tabla de consulta "mantenimiento_tipos" (Preventivo, Correctivo).
public class MantenimientoTipo {
    private int id;
    private String nombre;

    public MantenimientoTipo() {
    }

    public MantenimientoTipo(int id) {
        this.id = id;
    }

    public MantenimientoTipo(int id, String nombre) {
        this.id = id;
        this.nombre = nombre;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    @Override
    public String toString() {
        return "MantenimientoTipo{" + "id=" + id + ", nombre=" + nombre + '}';
    }
}
