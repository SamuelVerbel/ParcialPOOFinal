public abstract class SmartDevice {
    protected String id;
    protected String nombre;
    protected boolean estadoActivo;

    public SmartDevice(String id, String nombre) {
        this.id = id;
        this.nombre = nombre;
        this.estadoActivo = false;
    }

    public String getId() { 
        return id; 
    }
    
    public String getNombre() { 
        return nombre; 
    }

    public abstract void encender();
    public abstract void apagar();
    public abstract void mostrarEstado();
}