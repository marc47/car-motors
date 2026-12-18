
package assistec.mcontreras.carmotors.model;

import java.util.Objects;

public class Vehiculo {
    private int id;
    private int clienteId;
    private String placa;
    private String marca;
    private String modelo;

    public Vehiculo() {
    }

    public Vehiculo(int id) {
        this.id = id;
    }

    public Vehiculo(int clienteId, String placa, String marca, String modelo) {
        this.clienteId = clienteId;
        this.placa = placa;
        this.marca = marca;
        this.modelo = modelo;
    }

    public Vehiculo(int id, int clienteId, String placa, String marca, String modelo) {
        this.id = id;
        this.clienteId = clienteId;
        this.placa = placa;
        this.marca = marca;
        this.modelo = modelo;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getClienteId() {
        return clienteId;
    }

    public void setClienteId(int clienteId) {
        this.clienteId = clienteId;
    }

    public String getPlaca() {
        return placa;
    }

    public void setPlaca(String placa) {
        this.placa = placa;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    @Override
    public String toString() {
        return "Vehiculo{" + "id=" + id + ", clienteId=" + clienteId + ", placa=" + placa + ", marca=" + marca + ", modelo=" + modelo + '}';
    }

    @Override
    public int hashCode() {
        int hash = 5;
        hash = 59 * hash + this.id;
        hash = 59 * hash + Objects.hashCode(this.placa);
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
        final Vehiculo other = (Vehiculo) obj;
        if (this.id != other.id) {
            return false;
        }
        return Objects.equals(this.placa, other.placa);
    }
}
