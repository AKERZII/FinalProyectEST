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

    public void mostrar() {
        for (NotaVenta n : notas) {
            System.out.println(n);
        }
    }

    public NotaVenta buscarPorFolio(int folio) {
        for (NotaVenta n : notas) {
            if (n.getFolio() == folio) {
                return n;
            }
        }
        return null;
    }

    public boolean eliminarPorFolio(int folio) {
        for (int i = 0; i < notas.size(); i++) {
            if (notas.get(i).getFolio() == folio) {
                notas.remove(i);
                return true;
            }
        }
        return false;
    }
}
