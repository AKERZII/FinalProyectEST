//En este archivo se manejaran la lista de servicios asociados a un cliente
public class ListaServicios {
    private NodoServicio inicio;
    private int size;

    public ListaServicios() {
        inicio = null;
        size = 0;
    }

    public void agregar(Servicio s) {
        NodoServicio nuevo = new NodoServicio(s);
        if (inicio == null) inicio = nuevo;
        else {
            NodoServicio aux = inicio;
            while (aux.sig != null) aux = aux.sig;
            aux.sig = nuevo;
        }
        size++;
    }

    public boolean eliminar(int index) {
        if (index < 0 || index >= size) return false;
        if (index == 0) {
            inicio = inicio.sig;
            size--;
            return true;
        }
        NodoServicio aux = inicio;
        for (int i = 0; i < index - 1; i++) aux = aux.sig;
        aux.sig = aux.sig.sig;
        size--;
        return true;
    }

    public int buscarPorNombre(String nombre) {
        NodoServicio aux = inicio;
        int idx = 0;
        while (aux != null) {
            if (aux.servicio.getNombre().equalsIgnoreCase(nombre)) return idx;
            aux = aux.sig;
            idx++;
        }
        return -1;
    }

    public void mostrar() {
        NodoServicio aux = inicio;
        int i = 0;
        while (aux != null) {
            System.out.println(i + ") " + aux.servicio);
            aux = aux.sig;
            i++;
        }
    }

    public void mostrarRecursivo() { mostrarRecursivo(inicio, 0); }
    private void mostrarRecursivo(NodoServicio nodo, int index) {
        if (nodo == null) return;
        System.out.println(index + ") " + nodo.servicio);
        mostrarRecursivo(nodo.sig, index + 1);
    }

    public Servicio obtener(int index) {
        if (index < 0 || index >= size) return null;
        NodoServicio aux = inicio;
        for (int i = 0; i < index; i++) aux = aux.sig;
        return aux.servicio;
    }

    public int totalPrecio() {
        int total = 0;
        NodoServicio aux = inicio;
        while (aux != null) {
            total += aux.servicio.getPrecio();
            aux = aux.sig;
        }
        return total;
    }

    public int contarPrendas() {
        return size;
    }

    public Servicio[] toArray() {
        Servicio[] arr = new Servicio[size];
        NodoServicio aux = inicio;
        int i = 0;
        while (aux != null) { arr[i++] = aux.servicio; aux = aux.sig; }
        return arr;
    }

    public void fromArray(Servicio[] arr) {
        inicio = null;
        size = 0;
        for (Servicio s : arr) agregar(s);
    }

    public int size() { return size; }

    // Devuelve una copia independiente de la lista (los servicios son inmutables).
    public ListaServicios copiar() {
        ListaServicios copia = new ListaServicios();
        NodoServicio aux = inicio;
        while (aux != null) {
            copia.agregar(aux.servicio);
            aux = aux.sig;
        }
        return copia;
    }
}
