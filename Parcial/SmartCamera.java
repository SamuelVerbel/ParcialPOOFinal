public class SmartCamera extends SmartDevice {
    private String resolucion;

    public SmartCamera(String id, String nombre) {
        super(id, nombre);
        this.resolucion = "1080p";
    }

    @Override
    public void encender() {
        estadoActivo = true;
        System.out.println("Cámara " + nombre + " encendida - Grabando en " + resolucion);
    }

    @Override
    public void apagar() {
        estadoActivo = false;
        System.out.println("Cámara " + nombre + " apagada - Ya no graba");
    }

    @Override
    public void mostrarEstado() {
        if (estadoActivo) {
            System.out.println("Cámara " + nombre + " - GRABANDO - Calidad: " + resolucion);
        } else {
            System.out.println("Cámara " + nombre + " - APAGADA");
        }
    }

    public void cambiarCalidad(String nuevaResolucion) {
        this.resolucion = nuevaResolucion;
        System.out.println("Calidad de video cambiada a " + nuevaResolucion + " en cámara " + nombre);
        
        if (estadoActivo) {
            System.out.println("Grabando con la nueva calidad!");
        }
    }
}