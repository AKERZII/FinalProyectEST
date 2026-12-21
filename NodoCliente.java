// Representa un nodo de la lista enlazada simple de clientes.
class NodoCliente {
    Cliente cliente;
    NodoCliente sig;

    public NodoCliente(Cliente c) {
        this.cliente = c;
        this.sig = null;
    }
}
