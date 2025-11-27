public class NotaVenta {
    private static int siguienteFolio = 1;

    private int folio;
    private Cliente cliente;
    private Fecha fechaEmision;
    private Fecha fechaEntrega;
    private ListaServicios servicios;

    private double subtotal;
    private double descuento;
    private double iva;
    private double envio;
    private double total;

    private boolean entregada = false;

    private static final double IVA_RATE = 0.16;
    private static final double DESCUENTO_MONTO_MINIMO = 0.10;
    private static final double DESCUENTO_CANTIDAD_PRENDAS = 0.05;
    private static final double DESCUENTO_TRAJE = 0.20;
    private static final double MONTO_MINIMO_DESCUENTO = 100;
    private static final int CANTIDAD_MINIMA_PRENDAS = 3;

    public NotaVenta(Cliente cliente, Fecha fechaEmision, ListaServicios servicios, Fecha fechaEntrega, double costoEnvio) {
        this.folio = siguienteFolio++;
        this.cliente = cliente;
        this.fechaEmision = fechaEmision;
        this.fechaEntrega = fechaEntrega;
        this.servicios = servicios;
        calcularTotales(costoEnvio);
    }

    private void calcularTotales(double costoEnvio) {
        subtotal = servicios.totalPrecio();
        descuento = 0.0;

        if (subtotal >= MONTO_MINIMO_DESCUENTO) descuento += subtotal * DESCUENTO_MONTO_MINIMO;

        int cantidadPrendas = servicios.contarPrendas();
        if (cantidadPrendas > CANTIDAD_MINIMA_PRENDAS) descuento += subtotal * DESCUENTO_CANTIDAD_PRENDAS;

        for (Servicio s : servicios.toArray()) {
            if (s.getNombre().equalsIgnoreCase("Traje")) {
                descuento += s.getPrecio() * DESCUENTO_TRAJE;
                break;
            }
        }

        descuento = Math.round(descuento * 100.0) / 100.0;
        double subtotalConDescuento = Math.round((subtotal - descuento) * 100.0) / 100.0;

        envio = cliente.isEntregaDomicilio() ? costoEnvio : 0;
        iva = Math.round(((subtotalConDescuento + envio) * IVA_RATE) * 100.0) / 100.0;
        total = Math.round((subtotalConDescuento + envio + iva) * 100.0) / 100.0;
    }

    public void marcarComoEntregada() { this.entregada = true; }
    public boolean isEntregada() { return entregada; }

    public int getFolio() { return folio; }
    public Cliente getCliente() { return cliente; }
    public Fecha getFechaEmision() { return fechaEmision; }
    public Fecha getFechaEntrega() { return fechaEntrega; }
    public ListaServicios getServicios() { return servicios; }
    public double getSubtotal() { return subtotal; }
    public double getDescuento() { return descuento; }
    public double getIva() { return iva; }
    public double getEnvio() { return envio; }
    public double getTotal() { return total; }

@Override
public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("----------------------------------------\n");
    sb.append("NOTA DE VENTA - FOLIO: ").append(String.format("%04d", folio)).append("\n");
    sb.append("Estado: ").append(entregada ? "ENTREGADA" : "PENDIENTE").append("\n");
    sb.append("Fecha emisión: ").append(fechaEmision).append("\n");
    if (fechaEntrega != null) sb.append("Fecha entrega: ").append(fechaEntrega).append("\n");
    sb.append("Cliente: ").append(cliente.getNombre()).append("\n\n");

    sb.append("Prendas / Servicios:\n");
    for (Servicio s : servicios.toArray()) {
        sb.append(" - ")
          .append(s.getNombre())
          .append("  ")
          .append(String.format("$%.2f", (double) s.getPrecio()))  // ← CORREGIDO
          .append("\n");
    }

    sb.append("\nSubtotal: ").append(String.format("$%.2f", subtotal)).append("\n");
    sb.append("Descuento total: ").append(String.format("-$%.2f", descuento)).append("\n");
    sb.append("Subtotal final: ").append(String.format("$%.2f", subtotal - descuento)).append("\n");
    sb.append("Costo de envío: ").append(String.format("$%.2f", envio)).append("\n");
    sb.append("IVA (16%): ").append(String.format("$%.2f", iva)).append("\n");
    sb.append("TOTAL FINAL: ").append(String.format("$%.2f", total)).append("\n");
    sb.append("----------------------------------------");

    return sb.toString();
}
}
