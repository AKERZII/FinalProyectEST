//En este archivo se verán datos del cliente como lo serán: Nombre, Fecha de Registro, Dirección, boolean entregaDomicilio y una lista propia de servicios
// Cliente.java
public class Cliente {
    private static int siguienteId = 0;

    private int id;
    private String nombre;
    private Fecha fechaRegistro;
    private String direccion;
    private boolean entregaDomicilio;
    private ListaServicios servicios; // lista propia de servicios

    public Cliente(String nombre, Fecha fechaRegistro, String direccion) {
        this.id = siguienteId++;
        this.nombre = nombre;
        this.fechaRegistro = fechaRegistro;
        this.direccion = direccion;
        this.entregaDomicilio = false;
        this.servicios = new ListaServicios();
    }

    public int getId() { return id; }
    public String getNombre() { return nombre; }
    public Fecha getFechaRegistro() { return fechaRegistro; }
    public String getDireccion() { return direccion; }
    public boolean isEntregaDomicilio() { return entregaDomicilio; }
    public ListaServicios getServicios() { return servicios; }

    public void setNombre(String nombre) { this.nombre = nombre; }
    public void setFechaRegistro(Fecha fechaRegistro) { this.fechaRegistro = fechaRegistro; }
    public void setDireccion(String direccion) { this.direccion = direccion; }
    public void setEntregaDomicilio(boolean entrega) { this.entregaDomicilio = entrega; }

    @Override
    public String toString() {
        return "Folio: " + id + " | " + nombre + " | Fecha: " + fechaRegistro + " | Dir: " + direccion
                + (entregaDomicilio ? " | Entrega: Sí" : " | Entrega: No");
    }
}

