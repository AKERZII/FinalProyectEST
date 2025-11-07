// Main.java
import java.util.Scanner;

public class Main {

    // constantes de negocio
    private static final double IVA = 0.16;
    private static final double DESCUENTO_MONTO_MINIMO = 0.10;
    private static final double DESCUENTO_CANTIDAD_PRENDAS = 0.05;
    private static final double DESCUENTO_TRAJE = 0.20;
    private static final double MONTO_MINIMO_DESCUENTO = 100;
    private static final int CANTIDAD_MINIMA_PRENDAS = 3;
    private static final double COSTO_ENVIO = 10;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ListaClientes lista = new ListaClientes();

        // catálogo fijo como arreglo convencional
        Servicio[] catalogo = new Servicio[4];
        catalogo[0] = new Servicio("Camisa", 50);
        catalogo[1] = new Servicio("Pantalón", 60);
        catalogo[2] = new Servicio("Vestido básico", 70);
        catalogo[3] = new Servicio("Traje", 120);

        int opcion;
        do {
            System.out.println("\n==== TINTORERÍA - MENÚ PRINCIPAL ====");
            System.out.println("1) Clientes (CRUD)");
            System.out.println("2) Servicios (asignar a cliente / ver nota)");
            System.out.println("3) Buscar");
            System.out.println("4) Ordenar clientes");
            System.out.println("5) Mostrar clientes (iterativo)");
            System.out.println("6) Mostrar clientes (recursivo)");
            System.out.println("7) Salir");
            System.out.print("Opción: ");
            opcion = sc.nextInt(); sc.nextLine();

            switch (opcion) {
                case 1:
                    menuClientes(lista, sc);
                    break;
                case 2:
                    menuServicios(lista, catalogo, sc);
                    break;
                case 3:
                    menuBusqueda(lista, sc);
                    break;
                case 4:
                    menuOrdenamiento(lista, sc);
                    break;
                case 5:
                    System.out.println("\n--- Clientes ---");
                    lista.mostrar();
                    break;
                case 6:
                    System.out.println("\n--- Clientes (recursivo) ---");
                    lista.mostrarRecursivo();
                    break;
                case 7:
                    System.out.println("Saliendo...");
                    break;
                default:
                    System.out.println("Opción inválida.");
            }

        } while (opcion != 7);

        sc.close();
    }

    // MENU DE CLIENTES: CRUD
    private static void menuClientes(ListaClientes lista, Scanner sc) {
        int op;
        do {
            System.out.println("\n--- Clientes (CRUD) ---");
            System.out.println("1) Registrar cliente");
            System.out.println("2) Mostrar clientes");
            System.out.println("3) Modificar cliente");
            System.out.println("4) Eliminar cliente por folio");
            System.out.println("5) Volver");
            System.out.print("Opción: ");
            op = sc.nextInt(); sc.nextLine();

            switch (op) {
                case 1:
                    System.out.print("Nombre: "); String nombre = sc.nextLine();
                    System.out.print("Día: "); int d = sc.nextInt();
                    System.out.print("Mes: "); int m = sc.nextInt();
                    System.out.print("Año: "); int a = sc.nextInt(); sc.nextLine();
                    System.out.print("Dirección: "); String dir = sc.nextLine();
                    Cliente c = new Cliente(nombre, new Fecha(d,m,a), dir);
                    lista.agregar(c);
                    System.out.println("Cliente registrado. Folio: " + c.getId());
                    break;
                case 2:
                    lista.mostrar();
                    break;
                case 3:
                    System.out.print("Ingrese folio del cliente a modificar: ");
                    int folioMod = sc.nextInt(); sc.nextLine();
                    Cliente clienteMod = lista.buscarPorId(folioMod);
                    if (clienteMod == null) {
                        System.out.println("Cliente no encontrado.");
                    } else {
                        System.out.println("Cliente actual: " + clienteMod);
                        System.out.print("Nuevo nombre (enter = mantener): ");
                        String nn = sc.nextLine();
                        if (!nn.isEmpty()) clienteMod.setNombre(nn);

                        System.out.print("Nueva dirección (enter = mantener): ");
                        String nd = sc.nextLine();
                        if (!nd.isEmpty()) clienteMod.setDireccion(nd);

                        System.out.print("Modificar fecha? (s/n): ");
                        String r = sc.nextLine();
                        if (r.equalsIgnoreCase("s")) {
                            System.out.print("Día: "); int ndia = sc.nextInt();
                            System.out.print("Mes: "); int nmes = sc.nextInt();
                            System.out.print("Año: "); int nano = sc.nextInt(); sc.nextLine();
                            clienteMod.setFechaRegistro(new Fecha(ndia, nmes, nano));
                        }
                        System.out.println("Modificación realizada.");
                    }
                    break;
                case 4:
                    System.out.print("Folio a eliminar: ");
                    int folio = sc.nextInt(); sc.nextLine();
                    if (lista.eliminarPorId(folio)) System.out.println("Cliente eliminado.");
                    else System.out.println("No se encontró cliente con ese folio.");
                    break;
                case 5:
                    System.out.println("Volviendo...");
                    break;
                default:
                    System.out.println("Opción inválida.");
            }
        } while (op != 5);
    }

    // MENU SERVICIOS: asignar servicios a cliente y ver nota
    private static void menuServicios(ListaClientes lista, Servicio[] catalogo, Scanner sc) {
        if (lista.size() == 0) {
            System.out.println("No hay clientes registrados. Registra uno antes.");
            return;
        }

        System.out.println("\n--- Catálogo de servicios ---");
        for (int i = 0; i < catalogo.length; i++) {
            System.out.println((i+1) + ") " + catalogo[i]);
        }
        System.out.print("Seleccione folio de cliente: ");
        // mostrar brevemente
        Cliente[] arrBrief = lista.toArray();
        for (Cliente c : arrBrief) System.out.println(c.getId() + ") " + c.getNombre());
        int folio = sc.nextInt(); sc.nextLine();
        Cliente cliente = lista.buscarPorId(folio);
        if (cliente == null) {
            System.out.println("Folio inválido.");
            return;
        }

        System.out.println("Ingrese números de servicio (0 para terminar):");
        while (true) {
            System.out.print("Servicio #: ");
            int s = sc.nextInt(); sc.nextLine();
            if (s == 0) break;
            if (s < 1 || s > catalogo.length) {
                System.out.println("Número inválido.");
            } else {
                cliente.getServicios().agregar(catalogo[s-1]);
                System.out.println(catalogo[s-1].getNombre() + " agregado a " + cliente.getNombre());
            }
        }

        System.out.print("¿Entrega a domicilio? (1=Sí, 0=No): ");
        int ent = sc.nextInt(); sc.nextLine();
        cliente.setEntregaDomicilio(ent == 1);
        if (ent == 1) System.out.println("Se agregó entrega a domicilio (Costo: $" + (int)COSTO_ENVIO + ")");
        System.out.println("Servicios asignados. Consulta la nota con la opción 'Mostrar clientes' o busca por folio.");
    }

    // MENU DE BUSQUEDA
    private static void menuBusqueda(ListaClientes lista, Scanner sc) {
        System.out.println("\n--- Búsqueda ---");
        System.out.println("1) Búsqueda lineal por nombre");
        System.out.println("2) Búsqueda binaria por nombre (requiere ordenar por nombre primero)");
        System.out.print("Opción: ");
        int op = sc.nextInt(); sc.nextLine();
        Cliente[] arr = lista.toArray();
        if (op == 1) {
            System.out.print("Nombre a buscar: ");
            String nombre = sc.nextLine();
            int idx = UtilBusqueda.busquedaLinealPorNombre(arr, nombre);
            if (idx == -1) System.out.println("No encontrado.");
            else {
                Cliente c = arr[idx];
                System.out.println("Encontrado: " + c);
                imprimirNota(c);
            }
        } else if (op == 2) {
            System.out.print("Nombre a buscar: ");
            String nombre = sc.nextLine();
            UtilOrdenamiento.ordenarPorNombre(arr); // ordenar
            int idx = UtilBusqueda.busquedaBinariaPorNombre(arr, nombre);
            if (idx == -1) System.out.println("No encontrado.");
            else {
                Cliente c = arr[idx];
                System.out.println("Encontrado: " + c);
                imprimirNota(c);
            }
            // si queremos mantener orden en la lista, reinsertamos
            lista.fromArray(arr);
        } else {
            System.out.println("Opción inválida.");
        }
    }

    // MENU ORDENAMIENTO: usa toArray/fromArray y UtilOrdenamiento (arreglos convencionales)
    private static void menuOrdenamiento(ListaClientes lista, Scanner sc) {
        if (lista.size() == 0) { System.out.println("No hay clientes para ordenar."); return; }
        System.out.println("\n--- Ordenamiento ---");
        System.out.println("1) Ordenar por nombre (A-Z)");
        System.out.println("2) Ordenar por fecha (más antiguo primero)");
        System.out.print("Opción: ");
        int op = sc.nextInt(); sc.nextLine();
        Cliente[] arr = lista.toArray();
        if (op == 1) {
            UtilOrdenamiento.ordenarPorNombre(arr);
            lista.fromArray(arr);
            System.out.println("Ordenado por nombre.");
        } else if (op == 2) {
            UtilOrdenamiento.ordenarPorFecha(arr);
            lista.fromArray(arr);
            System.out.println("Ordenado por fecha.");
        } else {
            System.out.println("Opción inválida.");
        }
    }

    // imprime la nota / cálculo con descuentos e IVA para un cliente
    private static void imprimirNota(Cliente cliente) {
        System.out.println("\n=== Nota de venta - Cliente: " + cliente.getNombre() + " (Folio " + cliente.getId() + ") ===");
        if (cliente.getServicios().size() == 0) {
            System.out.println("No hay servicios asignados.");
            return;
        }
        cliente.getServicios().mostrar();
        double subtotal = cliente.getServicios().totalPrecio();
        double descuentoMontoMinimo = 0;
        double descuentoCantidadPrendas = 0;
        double descuentoTraje = 0;

        if (subtotal >= MONTO_MINIMO_DESCUENTO) {
            descuentoMontoMinimo = Math.round(subtotal * DESCUENTO_MONTO_MINIMO * 100.0) / 100.0;
            System.out.println("(Descuento 10% por subtotal >= $" + (int)MONTO_MINIMO_DESCUENTO + ")");
        }

        int cantidadPrendas = cliente.getServicios().contarPrendas();
        if (cantidadPrendas > CANTIDAD_MINIMA_PRENDAS) {
            descuentoCantidadPrendas = Math.round(subtotal * DESCUENTO_CANTIDAD_PRENDAS * 100.0) / 100.0;
            System.out.println("(Descuento 5% por más de " + CANTIDAD_MINIMA_PRENDAS + " prendas)");
        }

        // descuento por traje (20% sobre el precio del traje)
        Servicio[] servs = cliente.getServicios().toArray();
        for (int i = 0; i < servs.length; i++) {
            if (servs[i].getNombre().equalsIgnoreCase("Traje")) {
                descuentoTraje = Math.round(servs[i].getPrecio() * DESCUENTO_TRAJE * 100.0) / 100.0;
                System.out.println("(Descuento 20% en 'Traje')");
                break;
            }
        }

        double descuentoTotal = Math.round((descuentoMontoMinimo + descuentoCantidadPrendas + descuentoTraje) * 100.0) / 100.0;
        double totalConDescuento = Math.round((subtotal - descuentoTotal) * 100.0) / 100.0;
        double costoEnvio = cliente.isEntregaDomicilio() ? COSTO_ENVIO : 0;
        double iva = Math.round(((totalConDescuento + costoEnvio) * IVA) * 100.0) / 100.0;
        double total = Math.round((totalConDescuento + costoEnvio + iva) * 100.0) / 100.0;

        System.out.println("------------------------------------------------");
        System.out.println("Subtotal: $" + subtotal);
        System.out.println("Descuentos aplicados: $" + descuentoTotal);
        System.out.println("Subtotal con descuentos: $" + totalConDescuento);
        System.out.println("Costo de envío: $" + costoEnvio);
        System.out.println("IVA (16%): $" + iva);
        System.out.println("Total a pagar: $" + total);
        System.out.println("------------------------------------------------\n");
    }
}
