//En este archivo se verán cosas simples como la declaración int de día, mes y año
import java.time.LocalDate;

public class Fecha implements Comparable<Fecha> {
    private int dia;
    private int mes;
    private int anio;

    public Fecha(int dia, int mes, int anio) {
        this.dia = dia;
        this.mes = mes;
        this.anio = anio;
    }

    public int getDia() { return dia; }
    public int getMes() { return mes; }
    public int getAnio() { return anio; }

    // Fecha del día actual (se usa como fecha de la nota de venta).
    public static Fecha hoy() {
        LocalDate hoy = LocalDate.now();
        return new Fecha(hoy.getDayOfMonth(), hoy.getMonthValue(), hoy.getYear());
    }

    // Valida que la fecha exista en el calendario gregoriano.
    public static boolean esValida(int dia, int mes, int anio) {
        if (anio < 1 || mes < 1 || mes > 12 || dia < 1) return false;
        int[] diasPorMes = {31, 28, 31, 30, 31, 30, 31, 31, 30, 31, 30, 31};
        int maxDias = diasPorMes[mes - 1];
        if (mes == 2 && esBisiesto(anio)) maxDias = 29;
        return dia <= maxDias;
    }

    private static boolean esBisiesto(int anio) {
        return (anio % 4 == 0 && anio % 100 != 0) || (anio % 400 == 0);
    }

    @Override
    public String toString() {
        return String.format("%02d/%02d/%04d", dia, mes, anio);
    }

    @Override
    public int compareTo(Fecha o) {
        if (this.anio != o.anio) return this.anio - o.anio;
        if (this.mes != o.mes) return this.mes - o.mes;
        return this.dia - o.dia;
    }
}
