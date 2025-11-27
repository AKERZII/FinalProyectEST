//En este archivo se verá la lista de los clientes, utilizando métodos CRUD como lo son: agregarCliente(), eliminarCliente(), buscarClientePorID(), mostrarClientes() y obtenerCliente(int idx)
//recursivo en la línea 79-88
public class ListaClientes {
    private NodoCliente inicio;
    private int size;

    public ListaClientes() {
        inicio = null;
        size = 0;
    }

    public void agregar(Cliente c) {
        NodoCliente nuevo = new NodoCliente(c);
        if (inicio == null)
            inicio = nuevo;
        else {
            NodoCliente aux = inicio;
            while (aux.sig != null)
                aux = aux.sig;
            aux.sig = nuevo;
        }
        size++;
    }

    public boolean eliminarPorId(int id) {
        NodoCliente prev = null;
        NodoCliente cur = inicio;
        while (cur != null) {
            if (cur.cliente.getId() == id) {
                if (prev == null)
                    inicio = cur.sig;
                else
                    prev.sig = cur.sig;
                size--;
                return true;
            }
            prev = cur;
            cur = cur.sig;
        }
        return false;
    }

    public Cliente buscarPorId(int id) {
        NodoCliente aux = inicio;
        while (aux != null) {
            if (aux.cliente.getId() == id)
                return aux.cliente;
            aux = aux.sig;
        }
        return null;
    }

    public int buscarIndicePorNombre(String nombre) {
        NodoCliente aux = inicio;
        int i = 0;
        while (aux != null) {
            if (aux.cliente.getNombre().equalsIgnoreCase(nombre))
                return i;
            aux = aux.sig;
            i++;
        }
        return -1;
    }

    public Cliente obtener(int index) {
        if (index < 0 || index >= size)
            return null;
        NodoCliente aux = inicio;
        for (int i = 0; i < index; i++)
            aux = aux.sig;
        return aux.cliente;
    }

    public void mostrar() {
        NodoCliente aux = inicio;
        while (aux != null) {
            System.out.println(aux.cliente.toString());
            System.out.println("Servicios:");
            if (aux.cliente.getServicios().size() > 0)
                aux.cliente.getServicios().mostrar();
            else
                System.out.println("(No tiene servicios)");
            System.out.println("--------------------------------");
            aux = aux.sig;
        }
    }

    // ========================================================================================
    public void mostrarRecursivo() {
        mostrarRecursivo(inicio);
    }

    private void mostrarRecursivo(NodoCliente nodo) {
        if (nodo == null)
            return;
        System.out.println(nodo.cliente.toString());
        System.out.println("Servicios:");
        if (nodo.cliente.getServicios().size() > 0)
            nodo.cliente.getServicios().mostrar();
        else
            System.out.println("(No tiene servicios)");
        System.out.println("--------------------------------");
        mostrarRecursivo(nodo.sig);
    }
    // ========================================================================================

    public Cliente[] toArray() {
        Cliente[] arr = new Cliente[size];
        NodoCliente aux = inicio;
        int i = 0;
        while (aux != null) {
            arr[i++] = aux.cliente;
            aux = aux.sig;
        }
        return arr;
    }

    public void fromArray(Cliente[] arr) {
        inicio = null;
        size = 0;
        for (Cliente c : arr)
            agregar(c);
    }

    public void intercambiar(int i, int j) {
        if (i < 0 || j < 0 || i >= size || j >= size)
            return;
        Cliente c1 = obtener(i);
        Cliente c2 = obtener(j);

        NodoCliente aux = inicio;
        int idx = 0;
        while (aux != null) {
            if (idx == i)
                aux.cliente = c2;
            else if (idx == j)
                aux.cliente = c1;
            aux = aux.sig;
            idx++;
        }
    }

    public int size() {
        return size;
    }
}

class NodoCliente {
    Cliente cliente;
    NodoCliente sig;

    public NodoCliente(Cliente c) {
        cliente = c;
        sig = null;
    }
}
