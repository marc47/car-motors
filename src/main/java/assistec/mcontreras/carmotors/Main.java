
package assistec.mcontreras.carmotors;

import java.util.Scanner;

import assistec.mcontreras.carmotors.DAO.ClienteDAO;
import assistec.mcontreras.carmotors.DAO.MantenimientoTipoDAO;
import assistec.mcontreras.carmotors.DAO.ServicioDAO;
import assistec.mcontreras.carmotors.DAO.VehiculoDAO;
import assistec.mcontreras.carmotors.controller.ClienteController;
import assistec.mcontreras.carmotors.controller.ReporteController;
import assistec.mcontreras.carmotors.controller.ServicioController;
import assistec.mcontreras.carmotors.controller.VehiculoController;
import assistec.mcontreras.carmotors.model.Rol;
import assistec.mcontreras.carmotors.service.ServicioService;
import assistec.mcontreras.carmotors.service.VehiculoService;
import assistec.mcontreras.carmotors.view.ClienteView;
import assistec.mcontreras.carmotors.view.ReporteView;
import assistec.mcontreras.carmotors.view.ServicioView;
import assistec.mcontreras.carmotors.view.VehiculoView;


public class Main {

    public static void main(String[] args) {
        System.out.println("Projecto CarrMotors Taller!");
        Menu();
    }
    
    
    public static void Menu(){
        
        var scanner = new Scanner(System.in);

        // DAO: acceso a datos
        var clienteDao = new ClienteDAO();
        var vehiculoDao = new VehiculoDAO();
        var servicioDao = new ServicioDAO();
        var mantenimientoTipoDao = new MantenimientoTipoDAO();

        // Servicios: reglas de negocio
        var vehiculoService = new VehiculoService(vehiculoDao, clienteDao);
        var servicioService = new ServicioService(servicioDao, vehiculoDao, mantenimientoTipoDao);

        // Controladores: unen cada vista con su servicio
        var clienteController = new ClienteController(new ClienteView(scanner), clienteDao);
        var vehiculoController = new VehiculoController(new VehiculoView(scanner), vehiculoService);
        var servicioController = new ServicioController(new ServicioView(scanner), servicioService, vehiculoController);
        var reporteController = new ReporteController(new ReporteView(scanner), servicioService);
        var rol = pedirRol(scanner);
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
            if (rol == Rol.ADMINISTRADOR) {
                // Reportes administrativos: tiempos promedio de reparacion por tipo de mantenimiento
                System.out.println("6. Reportes (Administrador)");
            }
            System.out.println("7. Salir");
            System.out.print("Elige una opcion: ");
            option = scanner.nextLine().trim();
            
            switch (option) {
                case "2" -> servicioController.iniciar();
                case "3" -> clienteController.iniciar();
                case "1", "4", "5" -> System.out.println("Modulo no disponible todavia.");
                case "6" -> {
                    if (rol == Rol.ADMINISTRADOR) {
                        reporteController.iniciar();
                    } else {
                        System.out.println("Opcion no valida.");
                    }
                }
                case "7" -> System.out.println("Hasta luego!");
                default -> System.out.println("Opcion no valida.");
            }
        } while (!option.equals("7"));
        
    }

    // Solo decide que opciones se muestran; la base de datos no tiene usuarios ni contrasenas.
    private static Rol pedirRol(Scanner scanner) {
        while (true) {
            System.out.print("Rol (1. Administrador, 2. Empleado): ");
            switch (scanner.nextLine().trim()) {
                case "1" -> { return Rol.ADMINISTRADOR; }
                case "2" -> { return Rol.EMPLEADO; }
                default -> System.out.println("Opcion no valida.");
            }
        }
    }
    
    
    
}
