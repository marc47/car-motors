package assistec.mcontreras.carmotors.model;

import java.math.BigDecimal;


public class ServicioTecnico {
    private int servicioId;
    private int tecnicoid;
    private BigDecimal horasTrabajadas;

    public ServicioTecnico() {
    }

    public ServicioTecnico(int servicioId, int tecnicoid, BigDecimal horasTrabajadas) {
        this.servicioId = servicioId;
        this.tecnicoid = tecnicoid;
        this.horasTrabajadas = horasTrabajadas;
    }

    public int getServicioId() {
        return servicioId;
    }

    public void setServicioId(int servicioId) {
        this.servicioId = servicioId;
    }

    public int getTecnicoid() {
        return tecnicoid;
    }

    public void setTecnicoid(int tecnicoid) {
        this.tecnicoid = tecnicoid;
    }

    public BigDecimal getHorasTrabajadas() {
        return horasTrabajadas;
    }

    public void setHorasTrabajadas(BigDecimal horasTrabajadas) {
        this.horasTrabajadas = horasTrabajadas;
    }
    
    
    
}
