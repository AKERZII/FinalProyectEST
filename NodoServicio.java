// Representa un nodo de la lista enlazada simple de servicios.
class NodoServicio {
    Servicio servicio;
    NodoServicio sig;

    public NodoServicio(Servicio s) {
        this.servicio = s;
        this.sig = null;
    }
}
