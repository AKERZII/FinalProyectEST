import java.util.Scanner;
import java.time.LocalDate;

public class Main {

    private static final double COSTO_ENVIO = 10;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ListaClientes lista = new ListaClientes();
        ListaNotas listaNotas = new ListaNotas();

        // catálogo fijo
        Servicio[] catalogo = new Servicio[4];
        catalogo[0] = new Servicio("Camisa", 50);
        catalogo[1] = new Servicio("Pantalón", 60);
        catalogo[2] = new Servicio("Vestido básico", 70);
        catalogo[3] = new Servicio("Traje", 120);

        int opcion;
        do {
            System.out.println("\n==== TINTORERÍA - MENÚ PRINCIPAL ====");
            System.out.println("1) Clientes (CRUD)");
            System.out.println("2) Servicios / Notas de venta");
            System.out.println("3) Buscar");
            System.out.println("4) Ordenar clientes");
            System.out.println("5) Consultas / Mostrar");
            System.out.println("6) Salir");
            System.out.print("Opción: ");
            opcion = sc.nextInt(); sc.nextLine();

            switch (opcion) {
                case 1: menuClientes(lista, sc); break;
                case 2: menuServicios(lista, catalogo, sc, listaNotas); break;
                case 3: menuBusqueda(lista, sc); break;
                case 4: menuOrdenamiento(lista, sc); break;
                case 5: menuConsultas(lista, listaNotas, sc); break;
                case 6: System.out.println("Saliendo..."); break;
                default: System.out.println("Opción inválida.");
            }
        } while (opcion != 6);

        sc.close();
    }

    // =========================
    //      SUBMENÚ CONSULTAS
    // =========================
    private static void menuConsultas(ListaClientes lista, ListaNotas listaNotas, Scanner sc) {
        int op;
        do {
            System.out.println("\n--- CONSULTAS / MOSTRAR ---");
            System.out.println("1) Mostrar clientes (iterativo)");
            System.out.println("2) Mostrar clientes (recursivo)");
            System.out.println("3) Mostrar TODAS las notas de venta");
            System.out.println("4) Buscar nota por folio");
            System.out.println("5) Marcar nota como ENTREGADA (Dar de alta)");
            System.out.println("6) Mostrar notas PENDIENTES");
            System.out.println("7) Mostrar notas ENTREGADAS");
            System.out.println("8) Volver");
            System.out.print("Opción: ");
            op = sc.nextInt(); sc.nextLine();

            switch (op) {
                case 1:
                    if (lista.size() == 0) System.out.println("No hay clientes registrados.");
                    else lista.mostrar();
                    break;

                case 2:
                    if (lista.size() == 0) System.out.println("No hay clientes registrados.");
                    else lista.mostrarRecursivo();
                    break;

                case 3:
                    listaNotas.mostrar();
                    break;

                case 4:
                    buscarNotaIndividual(listaNotas, sc);
                    break;

                case 5:
                    marcarNotaEntregada(listaNotas, sc);
                    break;

                case 6:
                    listaNotas.mostrarPendientes();
                    break;

                case 7:
                    listaNotas.mostrarEntregadas();
                    break;

                case 8:
                    System.out.println("Volviendo...");
                    break;

                default:
                    System.out.println("Opción inválida.");
            }

        } while (op != 8);
    }

    // =========================
    //  BUSCAR NOTA INDIVIDUAL
    // =========================
    private static void buscarNotaIndividual(ListaNotas listaNotas, Scanner sc) {
        if (listaNotas.size() == 0) {
            System.out.println("No hay notas registradas.");
            return;
        }

        System.out.print("Ingrese el folio de la nota a buscar: ");
        int folio = sc.nextInt(); sc.nextLine();

        NotaVenta nota = listaNotas.buscarPorFolio(folio);

        if (nota == null) System.out.println("No existe una nota con ese folio.");
        else System.out.println(nota);
    }

    // =========================
    //  MARCAR NOTA COMO ENTREGADA
    // =========================
    private static void marcarNotaEntregada(ListaNotas listaNotas, Scanner sc) {
        if (listaNotas.size() == 0) {
            System.out.println("No hay notas registradas.");
            return;
        }

        System.out.print("Ingrese folio de la nota que desea marcar como ENTREGADA: ");
        int folio = sc.nextInt(); sc.nextLine();

        NotaVenta n = listaNotas.buscarPorFolio(folio);

        if (n == null) {
            System.out.println("No existe una nota con ese folio.");
            return;
        }

        if (n.isEntregada()) {
            System.out.println("La nota YA estaba marcada como entregada.");
            return;
        }

        n.marcarComoEntregada();
        System.out.println(" Nota marcada como ENTREGADA.");
    }

    // =========================
    //        MENU CLIENTES
    // =========================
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
                    System.out.print("Nombre: ");
                    String nombre = sc.nextLine();
                    System.out.print("==FECHA REGISTRO==\n");
                    System.out.print("Día: "); int d = sc.nextInt();
                    System.out.print("Mes: "); int m = sc.nextInt();
                    System.out.print("Año: "); int a = sc.nextInt(); sc.nextLine();
                    System.out.print("Dirección del cliente: ");
                    String dir = sc.nextLine();
                    Cliente c = new Cliente(nombre, new Fecha(d,m,a), dir);
                    lista.agregar(c);
                    System.out.println("Cliente registrado. Folio: " + c.getId());
                    break;

                case 2:
                    lista.mostrar();
                    break;

                case 3:
                    System.out.print("Ingrese folio a modificar: ");
                    int id = sc.nextInt(); sc.nextLine();
                    Cliente mod = lista.buscarPorId(id);
                    if (mod == null) { System.out.println("No encontrado"); break; }

                    System.out.print("Nuevo nombre (enter = mantener): ");
                    String nn = sc.nextLine();
                    if (!nn.isEmpty()) mod.setNombre(nn);

                    System.out.print("Nueva dirección (enter = mantener): ");
                    String nd = sc.nextLine();
                    if (!nd.isEmpty()) mod.setDireccion(nd);

                    System.out.println("Modificación completa.");
                    break;

                case 4:
                    System.out.print("Folio a eliminar: ");
                    int del = sc.nextInt(); sc.nextLine();
                    if (lista.eliminarPorId(del)) System.out.println("Cliente eliminado.");
                    else System.out.println("No existe.");
                    break;

                case 5:
                    break;
            }
        } while (op != 5);
    }

    // =========================
    // MENU SERVICIOS / NOTAS
    // =========================
    private static void menuServicios(ListaClientes lista, Servicio[] catalogo, Scanner sc, ListaNotas listaNotas) {

        if (lista.size() == 0) {
            System.out.println("No hay clientes registrados.");
            return;
        }

        System.out.println("\n--- Catálogo de servicios ---");
        for (int i = 0; i < catalogo.length; i++)
            System.out.println((i+1) + ") " + catalogo[i]);

        System.out.print("Seleccione folio de cliente: ");
        Cliente[] arrBrief = lista.toArray();
        for (Cliente c : arrBrief)
            System.out.println(c.getId() + ") " + c.getNombre());

        int folio = sc.nextInt(); sc.nextLine();
        Cliente cliente = lista.buscarPorId(folio);
        if (cliente == null) { System.out.println("Folio inválido."); return; }

        ListaServicios listaTemp = new ListaServicios();

        System.out.println("\nSeleccione servicios: (0 para terminar)");
        int s = -1;
        while (s != 0) {
            System.out.print("Servicio #: ");
            if (!sc.hasNextInt()) { sc.nextLine(); continue; }
            s = sc.nextInt(); sc.nextLine();
            if (s == 0) break;
            if (s < 1 || s > catalogo.length) continue;

            listaTemp.agregar(catalogo[s - 1]);
        }

        if (listaTemp.size() == 0) return;

        System.out.print("¿Entrega a domicilio? (1=Sí, 0=No): ");
        cliente.setEntregaDomicilio(sc.nextInt() == 1); sc.nextLine();

        // fecha emisión
        LocalDate hoy = LocalDate.now();
        Fecha fechaNota = new Fecha(hoy.getDayOfMonth(), hoy.getMonthValue(), hoy.getYear());

        System.out.print("¿Fecha de entrega? (s/n): ");
        Fecha fechaEntrega = null;
        if (sc.nextLine().equalsIgnoreCase("s")) {
            System.out.print("Día: "); int de = sc.nextInt();
            System.out.print("Mes: "); int me = sc.nextInt();
            System.out.print("Año: "); int ae = sc.nextInt(); sc.nextLine();
            fechaEntrega = new Fecha(de, me, ae);
        }

        NotaVenta nota = new NotaVenta(cliente, fechaNota, listaTemp, fechaEntrega, COSTO_ENVIO);
        listaNotas.agregar(nota);

        System.out.println("Nota generada. Folio: " + nota.getFolio());
    }

    // =========================
    //  BÚSQUEDA
    // =========================
    private static void menuBusqueda(ListaClientes lista, Scanner sc) {
        System.out.println("\n--- Búsqueda ---");
        System.out.println("1) Lineal por nombre");
        System.out.println("2) Binaria por nombre");
        System.out.print("Opción: ");
        int op = sc.nextInt(); sc.nextLine();

        Cliente[] arr = lista.toArray();
        System.out.print("Nombre a buscar: ");
        String nombre = sc.nextLine();

        if (op == 1) {
            int idx = UtilBusqueda.busquedaLinealPorNombre(arr, nombre);
            if (idx == -1) System.out.println("No encontrado.");
            else System.out.println(arr[idx]);
        } else if (op == 2) {
            UtilOrdenamiento.ordenarPorNombre(arr);
            int idx = UtilBusqueda.busquedaBinariaPorNombre(arr, nombre);
            if (idx == -1) System.out.println("No encontrado.");
            else System.out.println(arr[idx]);
        }
    }

    // =========================
    //  ORDENAMIENTO
    // =========================
    private static void menuOrdenamiento(ListaClientes lista, Scanner sc) {
        if (lista.size() == 0) return;

        System.out.println("\n--- Ordenamiento ---");
        System.out.println("1) Por nombre");
        System.out.println("2) Por fecha registro");
        int op = sc.nextInt(); sc.nextLine();

        Cliente[] arr = lista.toArray();

        if (op == 1) UtilOrdenamiento.ordenarPorNombre(arr);
        if (op == 2) UtilOrdenamiento.ordenarPorFecha(arr);

        lista.fromArray(arr);
    }
}
