
package assistec.mcontreras.carmotors.model;

import java.util.Objects;


public class Repuesto {
    private int id;
    private String nombre;
    private double precio_compra;
    private double precio_venta; 
    private int cantidad_stock;
    private int stock_minimo; 

    public Repuesto() {
        
    }
    
    public Repuesto(int id) {
        this.id = id;
    }

    public Repuesto(int id, String nombre, double precio_compra, double precio_venta, int cantidad_stock, int stock_minimo) {
        this.id = id;
        this.nombre = nombre;
        this.precio_compra = precio_compra;
        this.precio_venta = precio_venta;
        this.cantidad_stock = cantidad_stock;
        this.stock_minimo = stock_minimo;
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

    public double getPrecio_compra() {
        return precio_compra;
    }

    public void setPrecio_compra(double precio_compra) {
        this.precio_compra = precio_compra;
    }

    public double getPrecio_venta() {
        return precio_venta;
    }

    public void setPrecio_venta(double precio_venta) {
        this.precio_venta = precio_venta;
    }

    public int getCantidad_stock() {
        return cantidad_stock;
    }

    public void setCantidad_stock(int cantidad_stock) {
        this.cantidad_stock = cantidad_stock;
    }

    public int getStock_minimo() {
        return stock_minimo;
    }

    public void setStock_minimo(int stock_minimo) {
        this.stock_minimo = stock_minimo;
    }

    @Override
    public String toString() {
        return "Repuesto{" + "id=" + id + ", nombre=" + nombre + ", precio_compra=" + precio_compra + ", precio_venta=" + precio_venta + ", cantidad_stock=" + cantidad_stock + ", stock_minimo=" + stock_minimo + '}';
    }

    @Override
    public int hashCode() {
        int hash = 7;
        hash = 73 * hash + this.id;
        hash = 73 * hash + Objects.hashCode(this.nombre);
        hash = 73 * hash + (int) (Double.doubleToLongBits(this.precio_compra) ^ (Double.doubleToLongBits(this.precio_compra) >>> 32));
        hash = 73 * hash + (int) (Double.doubleToLongBits(this.precio_venta) ^ (Double.doubleToLongBits(this.precio_venta) >>> 32));
        hash = 73 * hash + this.cantidad_stock;
        hash = 73 * hash + this.stock_minimo;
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
        final Repuesto other = (Repuesto) obj;
        if (this.id != other.id) {
            return false;
        }
        if (Double.doubleToLongBits(this.precio_compra) != Double.doubleToLongBits(other.precio_compra)) {
            return false;
        }
        if (Double.doubleToLongBits(this.precio_venta) != Double.doubleToLongBits(other.precio_venta)) {
            return false;
        }
        if (this.cantidad_stock != other.cantidad_stock) {
            return false;
        }
        if (this.stock_minimo != other.stock_minimo) {
            return false;
        }
        return Objects.equals(this.nombre, other.nombre);
    }
    
    
    
    
    
    
}

