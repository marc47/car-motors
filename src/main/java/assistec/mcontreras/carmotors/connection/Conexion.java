
package assistec.mcontreras.carmotors.connection;

import java.sql.Connection;
import java.sql.DriverManager;

public class Conexion {
    public static Connection getConexion() {
        Connection conexion = null;
        var database = "car_motors";
        var url = "jdbc:mysql://localhost:3306/" + database;
        var user = "campus2023";
        var password = "campus2023";
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            conexion = DriverManager.getConnection(url, user, password);
            
        }catch (Exception e){
            System.out.println("Error al tratar de conectar a la base de datos" + e.getMessage());
        }
        return conexion;
    }
    
    public static void main(String[] args) {
        var conexion = Conexion.getConexion();
        if(conexion != null)
            System.out.println("Conexion exitosa" + conexion);
        else
            System.out.println("Error al conectarse. Revise los metodos de conexión incluyendo las credenciales.");
        
    }
    
}
