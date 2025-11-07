//En este archivo se manejaran ordenamientos por burbuja o inserción para ordenar a los clientes por nombre
// UtilOrdenamiento.java
public class UtilOrdenamiento {

    // insertion sort por nombre (alfabético, A-Z)
    public static void ordenarPorNombre(Cliente[] arr) {
        for (int i = 1; i < arr.length; i++) {
            Cliente key = arr[i];
            int j = i - 1;
            while (j >= 0 && arr[j].getNombre().compareToIgnoreCase(key.getNombre()) > 0) {
                arr[j+1] = arr[j];
                j--;
            }
            arr[j+1] = key;
        }
    }

    // insertion sort por fecha (más antiguo primero)
    public static void ordenarPorFecha(Cliente[] arr) {
        for (int i = 1; i < arr.length; i++) {
            Cliente key = arr[i];
            int j = i - 1;
            while (j >= 0 && compararFechas(arr[j].getFechaRegistro(), key.getFechaRegistro()) > 0) {
                arr[j+1] = arr[j];
                j--;
            }
            arr[j+1] = key;
        }
    }

    private static int compararFechas(Fecha a, Fecha b) {
        return a.compareTo(b);
    }
}
