
package assistec.mcontreras.carmotors;

import java.util.Scanner;

import assistec.mcontreras.carmotors.DAO.ClienteDAO;
import assistec.mcontreras.carmotors.controller.ClienteController;
import assistec.mcontreras.carmotors.view.ClienteView;


public class Main {

    public static void main(String[] args) {
        System.out.println("Projecto CarrMotors Taller!");
        Menu();
    }
    
    
    public static void Menu(){
        
        var scanner = new Scanner(System.in);
        var clienteController = new ClienteController(new ClienteView(scanner), new ClienteDAO());
        String option;
        
        do {
        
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
            System.out.print("Elige una opcion: ");
            option = scanner.nextLine().trim();
            
            switch (option) {
                case "3" -> clienteController.iniciar();
                case "1", "2", "4", "5" -> System.out.println("Modulo no disponible todavia.");
                case "6" -> System.out.println("Hasta luego!");
                default -> System.out.println("Opcion no valida.");
            }
        } while (!option.equals("6"));
        
    }
    
    
    
}
