import java.util.Scanner;

public class Main {

    // Valor centinela que devuelven los lectores cuando ya no hay más entrada (EOF).
    private static final int FIN = Integer.MIN_VALUE;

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
            System.out.println("5) Mostrar clientes (iterativo)");
            System.out.println("6) Mostrar clientes (recursivo)");
            System.out.println("7) Notas de venta (listar / ver / eliminar)");
            System.out.println("8) Salir");
            opcion = leerEntero(sc, "Opción: ");

            if (opcion == FIN) {
                System.out.println("\nSaliendo...");
                break;
            }

            switch (opcion) {
                case 1:
                    menuClientes(lista, sc);
                    break;

                case 2:
                    menuServicios(lista, catalogo, sc, listaNotas);
                    break;

                case 3:
                    menuBusqueda(lista, sc);
                    break;

                case 4:
                    menuOrdenamiento(lista, sc);
                    break;

                case 5:
                    if (lista.size() == 0) {
                        System.out.println("No hay clientes registrados.");
                    } else {
                        lista.mostrar();
                    }
                    break;

                case 6:
                    if (lista.size() == 0) {
                        System.out.println("No hay clientes registrados.");
                    } else {
                        lista.mostrarRecursivo();
                    }
                    break;

                case 7:
                    menuNotas(listaNotas, sc);
                    break;

                case 8:
                    System.out.println("Saliendo...");
                    break;

                default:
                    System.out.println("Opción inválida.");
            }

        } while (opcion != 8);

        sc.close();
    }

    // ===================== LECTORES SEGUROS DE ENTRADA =====================

    // Lee un entero por línea; repite hasta recibir uno válido o EOF.
    private static int leerEntero(Scanner sc, String mensaje) {
        while (true) {
            System.out.print(mensaje);
            if (!sc.hasNextLine()) {
                System.out.println();
                return FIN;
            }
            String linea = sc.nextLine().trim();
            if (linea.isEmpty()) {
                System.out.println("Entrada vacía. Ingrese un número entero.");
                continue;
            }
            try {
                return Integer.parseInt(linea);
            } catch (NumberFormatException e) {
                System.out.println("Entrada inválida. Ingrese un número entero.");
            }
        }
    }

    // Lee una línea completa. Devuelve null si se alcanzó el fin de la entrada.
    private static String leerLinea(Scanner sc, String mensaje) {
        System.out.print(mensaje);
        if (!sc.hasNextLine()) {
            System.out.println();
            return null;
        }
        return sc.nextLine().trim();
    }

    // Lee un texto obligatorio (no vacío). Devuelve null en EOF.
    private static String leerTextoObligatorio(Scanner sc, String mensaje) {
        while (true) {
            String texto = leerLinea(sc, mensaje);
            if (texto == null) return null;
            if (!texto.isEmpty()) return texto;
            System.out.println("El campo no puede estar vacío.");
        }
    }

    // Lee una fecha validada. Devuelve null en EOF.
    private static Fecha leerFecha(Scanner sc) {
        while (true) {
            int d = leerEntero(sc, "Día: ");
            if (d == FIN) return null;
            int m = leerEntero(sc, "Mes: ");
            if (m == FIN) return null;
            int a = leerEntero(sc, "Año: ");
            if (a == FIN) return null;
            if (Fecha.esValida(d, m, a)) {
                return new Fecha(d, m, a);
            }
            System.out.println("Fecha inválida. Intente de nuevo.");
        }
    }

    // ===================== MENÚ CLIENTES (CRUD) =====================

    private static void menuClientes(ListaClientes lista, Scanner sc) {
        int op;
        do {
            System.out.println("\n--- Clientes (CRUD) ---");
            System.out.println("1) Registrar cliente");
            System.out.println("2) Mostrar clientes");
            System.out.println("3) Modificar cliente");
            System.out.println("4) Eliminar cliente por folio");
            System.out.println("5) Volver");
            op = leerEntero(sc, "Opción: ");

            if (op == FIN) return;

            switch (op) {
                case 1:
                    String nombre = leerTextoObligatorio(sc, "Nombre: ");
                    if (nombre == null) return;
                    System.out.println("== FECHA DE REGISTRO DEL CLIENTE ==");
                    Fecha fecha = leerFecha(sc);
                    if (fecha == null) return;
                    String dir = leerTextoObligatorio(sc, "Dirección del cliente: ");
                    if (dir == null) return;
                    Cliente c = new Cliente(nombre, fecha, dir);
                    lista.agregar(c);
                    System.out.println("Cliente registrado. Folio: " + c.getId());
                    break;

                case 2:
                    if (lista.size() == 0) System.out.println("No hay clientes registrados.");
                    else lista.mostrar();
                    break;

                case 3:
                    if (lista.size() == 0) {
                        System.out.println("No hay clientes registrados.");
                        break;
                    }

                    int folioMod = leerEntero(sc, "Ingrese folio del cliente a modificar: ");
                    if (folioMod == FIN) return;
                    Cliente clienteMod = lista.buscarPorId(folioMod);

                    if (clienteMod == null) {
                        System.out.println("No se encontró un cliente con ese folio.");
                        break;
                    }

                    System.out.println("Cliente actual: " + clienteMod);
                    String nn = leerLinea(sc, "Nuevo nombre (enter = mantener): ");
                    if (nn == null) return;
                    if (!nn.isEmpty()) clienteMod.setNombre(nn);

                    String nd = leerLinea(sc, "Nueva dirección (enter = mantener): ");
                    if (nd == null) return;
                    if (!nd.isEmpty()) clienteMod.setDireccion(nd);

                    String r = leerLinea(sc, "¿Modificar fecha? (s/n): ");
                    if (r == null) return;
                    if (r.equalsIgnoreCase("s")) {
                        Fecha nuevaFecha = leerFecha(sc);
                        if (nuevaFecha == null) return;
                        clienteMod.setFechaRegistro(nuevaFecha);
                    }
                    System.out.println("Modificación realizada.");
                    break;

                case 4:
                    if (lista.size() == 0) {
                        System.out.println("No hay clientes registrados.");
                        break;
                    }

                    int folio = leerEntero(sc, "Folio a eliminar: ");
                    if (folio == FIN) return;

                    if (lista.eliminarPorId(folio)) {
                        System.out.println("Cliente eliminado.");
                    } else {
                        System.out.println("No se encontró cliente con ese folio.");
                    }
                    break;

                case 5:
                    System.out.println("Volviendo...");
                    break;

                default:
                    System.out.println("Opción inválida.");
            }

        } while (op != 5);
    }

    // ===================== MENÚ SERVICIOS / NOTAS =====================

    private static void menuServicios(ListaClientes lista, Servicio[] catalogo, Scanner sc, ListaNotas listaNotas) {
        if (lista.size() == 0) {
            System.out.println("No hay clientes registrados. Registra uno antes de crear una nota.");
            return;
        }

        System.out.println("\n--- Catálogo de servicios ---");
        for (int i = 0; i < catalogo.length; i++) {
            System.out.println((i + 1) + ") " + catalogo[i]);
        }

        System.out.println("--- Clientes registrados ---");
        Cliente[] arrBrief = lista.toArray();
        for (Cliente c : arrBrief) System.out.println(c.getId() + ") " + c.getNombre());

        int folio = leerEntero(sc, "Seleccione folio de cliente: ");
        if (folio == FIN) return;
        Cliente cliente = lista.buscarPorId(folio);

        if (cliente == null) {
            System.out.println("Folio inválido.");
            return;
        }

        System.out.println("\nSeleccione servicios (0 para terminar):");
        ListaServicios serviciosNota = new ListaServicios();

        while (true) {
            int s = leerEntero(sc, "Servicio #: ");
            if (s == FIN) return;
            if (s == 0) break;

            if (s < 1 || s > catalogo.length) {
                System.out.println("Opción inválida.");
                continue;
            }

            Servicio seleccionado = catalogo[s - 1];
            serviciosNota.agregar(seleccionado);
            System.out.println(seleccionado.getNombre() + " agregado.");
        }

        if (serviciosNota.size() == 0) {
            System.out.println("No se seleccionó ningún servicio. No se generó la nota.");
            return;
        }

        int dom;
        while (true) {
            dom = leerEntero(sc, "¿Entrega a domicilio? (1=Sí, 0=No): ");
            if (dom == FIN) return;
            if (dom == 0 || dom == 1) break;
            System.out.println("Opción inválida. Ingrese 1 o 0.");
        }

        cliente.setEntregaDomicilio(dom == 1);

        // La nota guarda una copia de los servicios y de la preferencia de envío.
        NotaVenta nota = new NotaVenta(cliente, Fecha.hoy(), serviciosNota);
        listaNotas.agregar(nota);

        // También se acumulan los servicios en el historial del cliente.
        for (int i = 0; i < serviciosNota.size(); i++) {
            cliente.getServicios().agregar(serviciosNota.obtener(i));
        }

        System.out.println("\nNota de venta generada. Folio: " + nota.getFolio());
        nota.mostrarDetalle();
    }

    // ===================== MENÚ NOTAS DE VENTA =====================

    private static void menuNotas(ListaNotas listaNotas, Scanner sc) {
        int op;
        do {
            System.out.println("\n--- Notas de venta ---");
            System.out.println("1) Mostrar todas las notas");
            System.out.println("2) Ver detalle por folio");
            System.out.println("3) Eliminar nota por folio");
            System.out.println("4) Volver");
            op = leerEntero(sc, "Opción: ");

            if (op == FIN) return;

            switch (op) {
                case 1:
                    if (listaNotas.size() == 0) {
                        System.out.println("No hay notas registradas.");
                    } else {
                        System.out.println("\n=== NOTAS DE VENTA REGISTRADAS ===");
                        listaNotas.mostrar();
                    }
                    break;

                case 2:
                    if (listaNotas.size() == 0) {
                        System.out.println("No hay notas registradas.");
                        break;
                    }
                    int folioVer = leerEntero(sc, "Folio de la nota: ");
                    if (folioVer == FIN) return;
                    NotaVenta encontrada = listaNotas.buscarPorFolio(folioVer);
                    if (encontrada == null) {
                        System.out.println("No se encontró una nota con ese folio.");
                    } else {
                        encontrada.mostrarDetalle();
                    }
                    break;

                case 3:
                    if (listaNotas.size() == 0) {
                        System.out.println("No hay notas registradas.");
                        break;
                    }
                    int folioEliminar = leerEntero(sc, "Folio de la nota a eliminar: ");
                    if (folioEliminar == FIN) return;
                    if (listaNotas.eliminarPorFolio(folioEliminar)) {
                        System.out.println("Nota eliminada.");
                    } else {
                        System.out.println("No se encontró una nota con ese folio.");
                    }
                    break;

                case 4:
                    System.out.println("Volviendo...");
                    break;

                default:
                    System.out.println("Opción inválida.");
            }

        } while (op != 4);
    }

    // ===================== BÚSQUEDA =====================

    private static void menuBusqueda(ListaClientes lista, Scanner sc) {
        if (lista.size() == 0) {
            System.out.println("No hay clientes registrados.");
            return;
        }

        System.out.println("\n--- Búsqueda ---");
        System.out.println("1) Búsqueda lineal por nombre");
        System.out.println("2) Búsqueda binaria por nombre");
        System.out.println("3) Búsqueda recursiva por nombre");
        int op = leerEntero(sc, "Opción: ");
        if (op == FIN) return;

        if (op < 1 || op > 3) {
            System.out.println("Opción inválida.");
            return;
        }

        String nombre = leerLinea(sc, "Nombre a buscar: ");
        if (nombre == null) return;

        Cliente[] arr = lista.toArray();
        int idx;

        if (op == 1) {
            idx = UtilBusqueda.busquedaLinealPorNombre(arr, nombre);
        } else if (op == 2) {
            UtilOrdenamiento.ordenarPorNombre(arr);
            idx = UtilBusqueda.busquedaBinariaPorNombre(arr, nombre);
        } else {
            idx = UtilRecursividad.busquedaRecursivaPorNombre(arr, nombre);
        }

        if (idx == -1) System.out.println("No encontrado.");
        else System.out.println("Encontrado: " + arr[idx]);
    }

    // ===================== ORDENAMIENTO =====================

    private static void menuOrdenamiento(ListaClientes lista, Scanner sc) {
        if (lista.size() == 0) {
            System.out.println("No hay clientes para ordenar.");
            return;
        }

        System.out.println("\n--- Ordenamiento ---");
        System.out.println("1) Ordenar por nombre (A-Z)");
        System.out.println("2) Ordenar por fecha (antiguo primero)");
        int op = leerEntero(sc, "Opción: ");
        if (op == FIN) return;

        Cliente[] arr = lista.toArray();

        if (op == 1) {
            UtilOrdenamiento.ordenarPorNombre(arr);
            lista.fromArray(arr);
            System.out.println("Clientes ordenados por nombre.");
        } else if (op == 2) {
            UtilOrdenamiento.ordenarPorFecha(arr);
            lista.fromArray(arr);
            System.out.println("Clientes ordenados por fecha.");
        } else {
            System.out.println("Opción inválida.");
        }
    }
}
