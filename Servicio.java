//En este archivo se verán datos de los servicios como los nomnbres y sus respectivos precios
// Servicio.java
public class Servicio {
    private String nombre;
    private int precio;

    public Servicio(String nombre, int precio) {
        this.nombre = nombre;
        this.precio = precio;
    }

    public String getNombre() { return nombre; }
    public int getPrecio() { return precio; }

    @Override
    public String toString() {
        return nombre + " - $" + precio;
    }
}
