
package assistec.mcontreras.carmotors;


public class Main {

    public static void main(String[] args) {
        System.out.println("Projecto CarrMotors Taller!");
    }
    
    
    public static void Menu(){
        
        int option = 0;
        
        System.out.println("1. Inventario");
        // registo detallado de repuestos, lotes, alertas automaticas
        System.out.println("2. Servicios");
        /** Registro de Ordenes, asignacion de repuestos y tecnicos, estado de reserva y deduccion al completar entrega, 
        seguimiento de estados en proceso, completado, facturado y entregado.*/
        System.out.println("3. Clientes");
        System.out.println("4. Facturación");
        // Este modulo ademas de generar facturas debe llevar la seccion de reporteria General 
        System.out.println("5. Proveedores");
        System.out.println("6. Salir");
        
    }
    
    
    
}
