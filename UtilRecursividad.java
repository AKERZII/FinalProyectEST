//En este archivo se manejara alguna función recursiva
// UtilRecursividad.java
public class UtilRecursividad {

    // suma recursiva de precios en un arreglo de servicios
    public static int sumaPreciosRecursiva(Servicio[] arr, int n) {
        if (n <= 0) return 0;
        return arr[n-1].getPrecio() + sumaPreciosRecursiva(arr, n-1);
    }

    // búsqueda recursiva lineal en arreglo de clientes por nombre
    public static int busquedaRecursivaPorNombre(Cliente[] arr, String nombre, int index) {
        if (index >= arr.length) return -1;
        if (arr[index].getNombre().equalsIgnoreCase(nombre)) return index;
        return busquedaRecursivaPorNombre(arr, nombre, index + 1);
    }

    // ejemplo recursivo sobre ListaClientes (muestra recursiva ya está en ListaClientes)
}
