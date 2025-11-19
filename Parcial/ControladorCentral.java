import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class ControladorCentral {
    private List<SmartDevice> dispositivos;
    private Scanner scanner;

    public ControladorCentral() {
        this.dispositivos = new ArrayList<>();
        this.scanner = new Scanner(System.in);
    }

    public void agregarDispositivo(SmartDevice dispositivo) {
        dispositivos.add(dispositivo);
        System.out.println("Dispositivo agregado: " + dispositivo.getNombre());
    }

    public void crearDispositivoDesdeConsola() {
        System.out.println("\n--- Crear Dispositivo ---");
        System.out.println("1. Luz");
        System.out.println("2. Termostato");
        System.out.println("3. Camara");
        System.out.print("Elige el tipo: ");
        
        int opcion = scanner.nextInt();
        scanner.nextLine();
        
        System.out.print("ID: ");
        String id = scanner.nextLine();
        
        System.out.print("Nombre: ");
        String nombre = scanner.nextLine();
        
        switch (opcion) {
            case 1:
                SmartLight luz = new SmartLight(id, nombre);
                agregarDispositivo(luz);
                break;
                
            case 2:
                SmartThermostat termo = new SmartThermostat(id, nombre);
                System.out.print("Temperatura inicial: ");
                double temp = scanner.nextDouble();
                termo.cambiarTemperatura(temp);
                agregarDispositivo(termo);
                break;
                
            case 3:
                SmartCamera camara = new SmartCamera(id, nombre);
                agregarDispositivo(camara);
                break;
                
            default:
                System.out.println("Opción no válida");
        }
    }

    public void eliminarDispositivo() {
        System.out.print("Ingresa el ID del dispositivo a eliminar: ");
        String id = scanner.nextLine();
        
        SmartDevice dispositivoEncontrado = null;
        for (SmartDevice d : dispositivos) {
            if (d.getId().equals(id)) {
                dispositivoEncontrado = d;
                break;
            }
        }
        
        if (dispositivoEncontrado != null) {
            dispositivos.remove(dispositivoEncontrado);
            System.out.println("Dispositivo eliminado: " + dispositivoEncontrado.getNombre());
        } else {
            System.out.println("No se encontró dispositivo con ID: " + id);
        }
    }

    public void listarDispositivos() {
        System.out.println("\n--- Lista ---");
        if (dispositivos.isEmpty()) {
            System.out.println("No hay dispositivos");
        } else {
            for (int i = 0; i < dispositivos.size(); i++) {
                System.out.print((i + 1) + ". ");
                dispositivos.get(i).mostrarEstado();
            }
        }
    }

    public void controlarDispositivo() {
        listarDispositivos();
        if (dispositivos.isEmpty()) return;
        
        System.out.print("Elige el número del dispositivo: ");
        int index = scanner.nextInt() - 1;
        scanner.nextLine();
        
        if (index >= 0 && index < dispositivos.size()) {
            SmartDevice dispositivo = dispositivos.get(index);
            
            System.out.println("\nControlando: " + dispositivo.getNombre());
            System.out.println("1. Encender");
            System.out.println("2. Apagar");
            System.out.println("3. Cambiar config");
            System.out.print("Elige accion: ");
            
            int accion = scanner.nextInt();
            scanner.nextLine();
            
            switch (accion) {
                case 1:
                    dispositivo.encender();
                    break;
                case 2:
                    dispositivo.apagar();
                    break;
                case 3:
                    cambiarConfiguracion(dispositivo);
                    break;
                default:
                    System.out.println("Acción no válida");
            }
        } else {
            System.out.println("Numero invalido");
        }
    }
    
    private void cambiarConfiguracion(SmartDevice dispositivo) {
        if (dispositivo instanceof SmartLight) {
            System.out.print("Nuevo brillo (0-100): ");
            int brillo = scanner.nextInt();
            ((SmartLight) dispositivo).ajustarBrillo(brillo);
            
        } else if (dispositivo instanceof SmartThermostat) {
            System.out.print("Nueva temperatura: ");
            double temp = scanner.nextDouble();
            ((SmartThermostat) dispositivo).cambiarTemperatura(temp);
            
        } else if (dispositivo instanceof SmartCamera) {
            scanner.nextLine();
            System.out.print("Nueva resolucion: ");
            String resolucion = scanner.nextLine();
            ((SmartCamera) dispositivo).cambiarCalidad(resolucion);
        }
    }

    public void encenderTodos() {
        System.out.println("Encendiendo todos...");
        for (SmartDevice d : dispositivos) {
            d.encender();
        }
    }

    public void apagarTodos() {
        System.out.println("Apagando todos...");
        for (SmartDevice d : dispositivos) {
            d.apagar();
        }
    }

    public void mostrarMenu() {
        while (true) {
            System.out.println("\n=== MENU PRINCIPAL ===");
            System.out.println("1. Crear");
            System.out.println("2. Listar");
            System.out.println("3. Controlar uno");
            System.out.println("4. Encender todos");
            System.out.println("5. Apagar todos");
            System.out.println("6. Eliminar");
            System.out.println("7. Salir");
            System.out.print("Opcion: ");
            
            if (scanner.hasNextInt()) {
                int opcion = scanner.nextInt();
                
                switch (opcion) {
                    case 1:
                        crearDispositivoDesdeConsola();
                        break;
                    case 2:
                        listarDispositivos();
                        break;
                    case 3:
                        controlarDispositivo();
                        break;
                    case 4:
                        encenderTodos();
                        break;
                    case 5:
                        apagarTodos();
                        break;
                    case 6:
                        eliminarDispositivo();
                        break;
                    case 7:
                        System.out.println("Adios.");
                        return;
                    default:
                        System.out.println("Opcion no valida");
                }
            } else {
                System.out.println("Entrada invalida. Intenta de nuevo.");
                scanner.next();
            }
        }
    }
}