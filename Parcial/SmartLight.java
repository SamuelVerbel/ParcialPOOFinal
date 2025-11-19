public class SmartLight extends SmartDevice {
    private int brillo;

    public SmartLight(String id, String nombre) {
        super(id, nombre);
        this.brillo = 50;
    }

    @Override
    public void encender() {
        estadoActivo = true;
        System.out.println("Luz " + nombre + " encendida - Brillo al " + brillo + "%");
    }

    @Override
    public void apagar() {
        estadoActivo = false;
        System.out.println("Luz " + nombre + " apagada");
    }

    @Override
    public void mostrarEstado() {
        if (estadoActivo) {
            System.out.println("Luz " + nombre + " - ENCENDIDA - Brillo: " + brillo + "%");
        } else {
            System.out.println("Luz " + nombre + " - APAGADA");
        }
    }

    public void ajustarBrillo(int nuevoBrillo) {
        if (nuevoBrillo >= 0 && nuevoBrillo <= 100) {
            this.brillo = nuevoBrillo;
            System.out.println("Brillo ajustado al " + nuevoBrillo + "% en luz " + nombre);
            
            if (estadoActivo) {
                System.out.println("Cambio de brillo aplicado!");
            }
        } else {
            System.out.println("Error: Brillo debe ser 0-100.");
        }
    }
}