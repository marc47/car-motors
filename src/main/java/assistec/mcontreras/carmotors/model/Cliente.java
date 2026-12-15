
package assistec.mcontreras.carmotors.model;

import java.util.Objects;


public class Cliente {
    private int id;
    private String nombre;
    private double documentoIdentidad;
    private double telefono;
    private String email;
    
    public Cliente(){}
    
    public Cliente(int id) {
        this.id = id;
    }

    public Cliente(int id, String nombre, double documentoIdentidad, double telefono, String email) {
        this.id = id;
        this.nombre = nombre;
        this.documentoIdentidad = documentoIdentidad;
        this.telefono = telefono;
        this.email = email;
    }

    public Cliente(String marco, int i, int i0, String marcogmailcom) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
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

    public double getDocumentoIdentidad() {
        return documentoIdentidad;
    }

    public void setDocumentoIdentidad(double documento_identidad) {
        this.documentoIdentidad = documento_identidad;
    }

    public double getTelefono() {
        return telefono;
    }

    public void setTelefono(double telefono) {
        this.telefono = telefono;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    @Override
    public String toString() {
        return "Cliente{" + "id=" + id + ", nombre=" + nombre + ", documentoIdentidad=" + documentoIdentidad + ", telefono=" + telefono + ", email=" + email + '}';
    }

    // equels & hashcode ORDENA OBJETOS DE MANERA MAS EFICIENTE
    
    @Override
    public int hashCode() {
        int hash = 3;
        hash = 23 * hash + this.id;
        hash = 23 * hash + Objects.hashCode(this.nombre);
        hash = 23 * hash + (int) (Double.doubleToLongBits(this.documentoIdentidad) ^ (Double.doubleToLongBits(this.documentoIdentidad) >>> 32));
        hash = 23 * hash + (int) (Double.doubleToLongBits(this.telefono) ^ (Double.doubleToLongBits(this.telefono) >>> 32));
        hash = 23 * hash + Objects.hashCode(this.email);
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
        final Cliente other = (Cliente) obj;
        if (this.id != other.id) {
            return false;
        }
        if (Double.doubleToLongBits(this.documentoIdentidad) != Double.doubleToLongBits(other.documentoIdentidad)) {
            return false;
        }
        if (Double.doubleToLongBits(this.telefono) != Double.doubleToLongBits(other.telefono)) {
            return false;
        }
        if (!Objects.equals(this.nombre, other.nombre)) {
            return false;
        }
        return Objects.equals(this.email, other.email);
    }
    
    
    

}
