
public class Main {
    public static void main(String[] args) {
        ControladorCentral controlador = new ControladorCentral();
        
        System.out.println("Bienvenido al Sistema de Dispositivos Inteligentes");
        System.out.println("=================================================");
        
        // Iniciar el menú interactivo
        controlador.mostrarMenu();
    }
}