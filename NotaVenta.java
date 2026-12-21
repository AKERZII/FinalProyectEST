import java.util.Locale;

// Nota de venta generada a partir de los servicios seleccionados para un cliente.
// Guarda una copia (snapshot) de los servicios y de la preferencia de envío,
// de modo que la nota no cambie si luego se modifica el cliente.
public class NotaVenta {

    // Reglas de negocio
    public static final double IVA = 0.16;
    public static final double DESCUENTO_MONTO_MINIMO = 0.10;
    public static final double DESCUENTO_CANTIDAD_PRENDAS = 0.05;
    public static final double DESCUENTO_TRAJE = 0.20;
    public static final double MONTO_MINIMO_DESCUENTO = 100.0;
    public static final int CANTIDAD_MINIMA_PRENDAS = 3; // se aplica con más de 3 prendas
    public static final double COSTO_ENVIO = 10.0;

    private static int siguienteFolio = 1;

    private final int folio;
    private final Cliente cliente;
    private final Fecha fecha;
    private final ListaServicios servicios;
    private final boolean entregaDomicilio;

    private final double subtotal;
    private final double descuentoMontoMinimo;
    private final double descuentoCantidadPrendas;
    private final double descuentoTraje;
    private final double descuentoTotal;
    private final double costoEnvio;
    private final double iva;
    private final double total;

    public NotaVenta(Cliente cliente, Fecha fecha, ListaServicios servicios) {
        this.folio = siguienteFolio++;
        this.cliente = cliente;
        this.fecha = fecha;
        this.servicios = servicios.copiar();
        this.entregaDomicilio = cliente.isEntregaDomicilio();

        // Subtotal calculado con suma recursiva (UtilRecursividad)
        Servicio[] arrServicios = this.servicios.toArray();
        double subtotalCalc = UtilRecursividad.sumaPreciosRecursiva(arrServicios, arrServicios.length);

        double dMonto = subtotalCalc >= MONTO_MINIMO_DESCUENTO
                ? redondear(subtotalCalc * DESCUENTO_MONTO_MINIMO) : 0.0;
        double dCantidad = this.servicios.contarPrendas() > CANTIDAD_MINIMA_PRENDAS
                ? redondear(subtotalCalc * DESCUENTO_CANTIDAD_PRENDAS) : 0.0;

        double dTraje = 0.0;
        for (int i = 0; i < this.servicios.size(); i++) {
            Servicio s = this.servicios.obtener(i);
            if (s.getNombre().equalsIgnoreCase("Traje")) {
                dTraje = redondear(s.getPrecio() * DESCUENTO_TRAJE);
                break;
            }
        }

        double descuentoTotalCalc = redondear(dMonto + dCantidad + dTraje);
        double subtotalConDescuento = redondear(subtotalCalc - descuentoTotalCalc);
        double envio = this.entregaDomicilio ? COSTO_ENVIO : 0.0;
        double ivaCalc = redondear((subtotalConDescuento + envio) * IVA);
        double totalCalc = redondear(subtotalConDescuento + envio + ivaCalc);

        this.subtotal = subtotalCalc;
        this.descuentoMontoMinimo = dMonto;
        this.descuentoCantidadPrendas = dCantidad;
        this.descuentoTraje = dTraje;
        this.descuentoTotal = descuentoTotalCalc;
        this.costoEnvio = envio;
        this.iva = ivaCalc;
        this.total = totalCalc;
    }

    private static double redondear(double valor) {
        return Math.round(valor * 100.0) / 100.0;
    }

    private static String moneda(double valor) {
        return String.format(Locale.US, "$%.2f", valor);
    }

    public int getFolio() { return folio; }
    public Cliente getCliente() { return cliente; }
    public Fecha getFecha() { return fecha; }
    public ListaServicios getServicios() { return servicios; }
    public boolean isEntregaDomicilio() { return entregaDomicilio; }

    public double getSubtotal() { return subtotal; }
    public double getDescuentoMontoMinimo() { return descuentoMontoMinimo; }
    public double getDescuentoCantidadPrendas() { return descuentoCantidadPrendas; }
    public double getDescuentoTraje() { return descuentoTraje; }
    public double getDescuentoTotal() { return descuentoTotal; }
    public double getSubtotalConDescuento() { return redondear(subtotal - descuentoTotal); }
    public double getCostoEnvio() { return costoEnvio; }
    public double getIva() { return iva; }
    public double getTotal() { return total; }

    // Imprime el desglose completo de la nota.
    public void mostrarDetalle() {
        System.out.println("\n=== NOTA DE VENTA #" + folio + " ===");
        System.out.println("Cliente: " + cliente.getNombre() + " (Folio " + cliente.getId() + ")");
        System.out.println("Fecha: " + fecha);
        System.out.println("Servicios:");
        servicios.mostrarRecursivo();
        System.out.println("----------------------------------------");
        System.out.println("Subtotal: " + moneda(subtotal));
        if (descuentoMontoMinimo > 0) {
            System.out.println("Descuento por subtotal >= $100 (10%): -" + moneda(descuentoMontoMinimo));
        }
        if (descuentoCantidadPrendas > 0) {
            System.out.println("Descuento por más de 3 prendas (5%): -" + moneda(descuentoCantidadPrendas));
        }
        if (descuentoTraje > 0) {
            System.out.println("Descuento en Traje (20%): -" + moneda(descuentoTraje));
        }
        System.out.println("Descuentos aplicados: " + (descuentoTotal > 0 ? "-" + moneda(descuentoTotal) : moneda(0)));
        System.out.println("Subtotal con descuentos: " + moneda(getSubtotalConDescuento()));
        System.out.println("Costo de envío: " + moneda(costoEnvio));
        System.out.println("IVA (16%): " + moneda(iva));
        System.out.println("Total a pagar: " + moneda(total));
        System.out.println("========================================");
    }

    @Override
    public String toString() {
        return "Folio: " + folio
                + " | Cliente: " + cliente.getNombre()
                + " | Fecha: " + fecha
                + " | Prendas: " + servicios.size()
                + " | Total: " + moneda(total);
    }
}
