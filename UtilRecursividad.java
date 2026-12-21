//En este archivo se manejara alguna función recursiva

public class UtilRecursividad {

    // suma recursiva de precios en un arreglo de servicios
    public static int sumaPreciosRecursiva(Servicio[] arr, int n) {
        if (arr == null || n <= 0) return 0;
        int limite = Math.min(n, arr.length);
        if (limite == 0) return 0;
        return arr[limite - 1].getPrecio() + sumaPreciosRecursiva(arr, limite - 1);
    }

    // búsqueda recursiva lineal en arreglo de clientes por nombre
    public static int busquedaRecursivaPorNombre(Cliente[] arr, String nombre, int index) {
        if (arr == null || nombre == null || index < 0 || index >= arr.length) return -1;
        if (arr[index].getNombre().equalsIgnoreCase(nombre)) return index;
        return busquedaRecursivaPorNombre(arr, nombre, index + 1);
    }

    // sobrecarga que inicia la búsqueda desde el primer elemento
    public static int busquedaRecursivaPorNombre(Cliente[] arr, String nombre) {
        return busquedaRecursivaPorNombre(arr, nombre, 0);
    }
}
