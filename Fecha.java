//En este archivo se verán cosas simples como la declaración int de día, mes y año
// Fecha.java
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