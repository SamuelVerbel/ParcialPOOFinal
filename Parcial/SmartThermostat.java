public class SmartThermostat extends SmartDevice {
    private double temperatura;

    public SmartThermostat(String id, String nombre) {
        super(id, nombre);
        this.temperatura = 20.0;
    }

    @Override
    public void encender() {
        estadoActivo = true;
        System.out.println("Termostato " + nombre + " encendido - Temperatura: " + temperatura + "°C");
    }

    @Override
    public void apagar() {
        estadoActivo = false;
        System.out.println("Termostato " + nombre + " apagado");
    }

    @Override
    public void mostrarEstado() {
        if (estadoActivo) {
            System.out.println("Termostato " + nombre + " - ENCENDIDO - " + temperatura + "°C");
        } else {
            System.out.println("Termostato " + nombre + " - APAGADO");
        }
    }

    public void cambiarTemperatura(double nuevaTemperatura) {
        this.temperatura = nuevaTemperatura;
        System.out.println("Temperatura cambiada a " + nuevaTemperatura + "°C en " + nombre);
        
        if (estadoActivo) {
            System.out.println("Nueva temperatura establecida!");
        }
    }
}