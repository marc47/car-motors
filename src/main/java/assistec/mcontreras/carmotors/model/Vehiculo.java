
package assistec.mcontreras.carmotors.model;


public class Vehiculo {
    private static int id;
    private static String placa;
    private static String marca;
    private static int modelo;
    
    public Vehiculo() {
    }
    
    public Vehiculo(int id) {
        this.id = id;
    }
    
    public Vehiculo(int id, String placa, String marca, int modelo){
        this.id = id;
        this.placa = placa;
        this.marca = marca;
        this.modelo = modelo;      
    }

    public static int getId() {
        return id;
    }

    public static void setId(int id) {
        Vehiculo.id = id;
    }

    public static String getPlaca() {
        return placa;
    }

    public static void setPlaca(String placa) {
        Vehiculo.placa = placa;
    }

    public static String getMarca() {
        return marca;
    }

    public static void setMarca(String marca) {
        Vehiculo.marca = marca;
    }

    public static int getModelo() {
        return modelo;
    }

    public static void setModelo(int modelo) {
        Vehiculo.modelo = modelo;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Vehiculo{");
        sb.append('}');
        return sb.toString();
    }

    @Override
    protected void finalize() throws Throwable {
        super.finalize(); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/OverriddenMethodBody
    }

    @Override
    protected Object clone() throws CloneNotSupportedException {
        return super.clone(); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/OverriddenMethodBody
    }

    @Override
    public boolean equals(Object obj) {
        return super.equals(obj); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/OverriddenMethodBody
    }

    @Override
    public int hashCode() {
        return super.hashCode(); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/OverriddenMethodBody
    }
    
    

    
    
}

 

