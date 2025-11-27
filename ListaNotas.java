import java.util.ArrayList;

public class ListaNotas {

    private ArrayList<NotaVenta> notas;

    public ListaNotas() {
        notas = new ArrayList<>();
    }

    public void agregar(NotaVenta n) {
        notas.add(n);
    }

    public int size() {
        return notas.size();
    }

    public boolean estaVacia() {
        return notas.isEmpty();
    }

    // =========================================
    //        MOSTRAR TODAS LAS NOTAS
    // =========================================
    public void mostrar() {
        if (notas.isEmpty()) {
            System.out.println("No hay notas registradas.");
            return;
        }

        for (NotaVenta n : notas) {
            System.out.println(n);
            System.out.println();
        }
    }

    // =========================================
    //        BUSCAR POR FOLIO
    // =========================================
    public NotaVenta buscarPorFolio(int folio) {
        for (NotaVenta n : notas) {
            if (n.getFolio() == folio) return n;
        }
        return null;
    }

    // =========================================
    //     MARCAR UNA NOTA COMO ENTREGADA
    // =========================================
    public boolean marcarComoEntregada(int folio) {
        NotaVenta n = buscarPorFolio(folio);
        if (n == null) {
            System.out.println("No se encontró una nota con ese folio.");
            return false;
        }

        if (n.isEntregada()) {
            System.out.println("La nota ya está marcada como entregada.");
            return false;
        }

        n.marcarComoEntregada();
        return true;
    }

    // =========================================
    //        MOSTRAR SOLO PENDIENTES
    // =========================================
    public void mostrarPendientes() {
        boolean hay = false;

        for (NotaVenta n : notas) {
            if (!n.isEntregada()) {
                System.out.println(n);
                System.out.println();
                hay = true;
            }
        }

        if (!hay) {
            System.out.println("No hay notas pendientes.");
        }
    }

    // =========================================
    //        MOSTRAR SOLO ENTREGADAS
    // =========================================
    public void mostrarEntregadas() {
        boolean hay = false;

        for (NotaVenta n : notas) {
            if (n.isEntregada()) {
                System.out.println(n);
                System.out.println();
                hay = true;
            }
        }

        if (!hay) {
            System.out.println("No hay notas entregadas.");
        }
    }

    // =========================================
    //           ESTADÍSTICAS ÚTILES
    // =========================================
    public int contarPendientes() {
        int c = 0;
        for (NotaVenta n : notas) {
            if (!n.isEntregada()) c++;
        }
        return c;
    }

    public int contarEntregadas() {
        int c = 0;
        for (NotaVenta n : notas) {
            if (n.isEntregada()) c++;
        }
        return c;
    }
}
