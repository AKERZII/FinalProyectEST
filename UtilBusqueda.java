//En este archivo se implementará la búsqueda lineal y binaria para realizar las diferentes búsquedas requeridas
// UtilBusqueda.java
public class UtilBusqueda {

    // búsqueda lineal por nombre en arreglo
    public static int busquedaLinealPorNombre(Cliente[] arr, String nombre) {
        for (int i = 0; i < arr.length; i++) {
            if (arr[i].getNombre().equalsIgnoreCase(nombre)) return i;
        }
        return -1;
    }

    // búsqueda lineal por nombre en lista
    public static int busquedaLinealPorNombre(ListaClientes lista, String nombre) {
        Cliente[] arr = lista.toArray();
        return busquedaLinealPorNombre(arr, nombre);
    }

    // búsqueda binaria por nombre en arreglo (debe estar ordenado por nombre)
    public static int busquedaBinariaPorNombre(Cliente[] arr, String nombre) {
        int lo = 0, hi = arr.length - 1;
        while (lo <= hi) {
            int mid = (lo + hi) / 2;
            int cmp = arr[mid].getNombre().compareToIgnoreCase(nombre);
            if (cmp == 0) return mid;
            else if (cmp < 0) lo = mid + 1;
            else hi = mid - 1;
        }
        return -1;
    }
}
