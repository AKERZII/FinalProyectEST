# Tintorería — Sistema de Gestión en Consola (Java)

Aplicación de consola desarrollada en Java para administrar una tintorería: gestiona clientes, asigna servicios del catálogo, genera notas de venta con cálculo de descuentos e IVA y permite consultar y ordenar la información. El proyecto está construido sin dependencias externas y con implementaciones propias de estructuras de datos y algoritmos vistos en un curso de Estructura de Datos.

## Características

- **CRUD de clientes**: registrar, listar (iterativa y recursivamente), modificar y eliminar clientes por folio.
- **Catálogo de servicios**: Camisa ($50), Pantalón ($60), Vestido básico ($70) y Traje ($120).
- **Notas de venta**:
  - Selección de uno o varios servicios para un cliente.
  - Opción de entrega a domicilio.
  - Cálculo de subtotal, descuentos, costo de envío, IVA (16%) y total a pagar.
  - Listado resumido, consulta de detalle por folio y eliminación por folio.
  - Cada nota conserva una copia independiente de sus servicios y de la preferencia de envío, por lo que no cambia si luego se modifica el cliente.
- **Búsqueda de clientes**: lineal, binaria (ordenando previamente una copia) y recursiva, por nombre y sin distinguir mayúsculas/minúsculas.
- **Ordenamiento de clientes**: por nombre (A–Z) y por fecha de registro (más antiguo primero).
- **Validación de entrada**: el menú tolera entradas no numéricas, fechas inexistentes (incluido el año bisiesto), campos vacíos y fin de archivo (EOF) sin lanzar excepciones.
- **Fechas validadas**: se comprueba que la fecha exista en el calendario gregoriano.

## Reglas de negocio de la nota de venta

| Concepto | Regla |
| --- | --- |
| Subtotal | Suma de los precios de los servicios de la nota. |
| Descuento por monto | 10% si el subtotal es mayor o igual a $100.00. |
| Descuento por cantidad | 5% si la nota tiene más de 3 prendas. |
| Descuento en Traje | 20% sobre el precio de un Traje si la nota incluye al menos uno. |
| Envío | $10.00 si el cliente solicitó entrega a domicilio; $0.00 en caso contrario. |
| IVA | 16% sobre (subtotal − descuentos + envío). |
| Total | Subtotal − descuentos + envío + IVA. |

Los importes se redondean a dos decimales.

## Estructuras de datos y algoritmos

| Archivo / clase | Estructura o algoritmo | Detalles |
| --- | --- | --- |
| `ListaClientes` + `NodoCliente` | Lista enlazada simple | Inserción al final, búsqueda y eliminación por folio, recorrido iterativo y recursivo, conversión a/from arreglo e intercambio por índices. |
| `ListaServicios` + `NodoServicio` | Lista enlazada simple | Servicios por cliente/nota: agregar, eliminar por índice, buscar por nombre, recorrido iterativo y recursivo, suma de precios, conteo de prendas y copia independiente. |
| `ListaNotas` | `ArrayList<NotaVenta>` | Almacena las notas de venta; permite agregar, listar, buscar y eliminar por folio. Se usa junto con las listas enlazadas propias para contrastar arreglos dinámicos y listas enlazadas. |
| `UtilBusqueda` | Búsqueda lineal y búsqueda binaria | Búsqueda lineal O(n); búsqueda binaria O(log n) sobre un arreglo ordenado por nombre. |
| `UtilOrdenamiento` | Ordenamiento por inserción (insertion sort) | Ordena por nombre (A–Z) y por fecha (más antiguo primero) usando `Fecha.compareTo`; O(n²) en el peor caso y O(n) en el mejor. |
| `UtilRecursividad` | Recursividad | Suma recursiva de precios y búsqueda recursiva lineal de un cliente por nombre. |
| `Fecha` | Comparación y validación | Implementa `Comparable<Fecha>`, valida fechas reales (incluidos años bisiestos) y obtiene la fecha actual con `LocalDate`. |
| `NotaVenta` | Snapshot + cálculo de totales | Copia los servicios y la preferencia de envío al crear la nota; calcula subtotal (con suma recursiva), descuentos, envío, IVA y total. |
| `Servicio` | Objeto de dominio inmutable | Nombre y precio del servicio. |
| `Cliente` | Objeto de dominio | Folio incremental, nombre, fecha de registro, dirección, entrega a domicilio y lista de servicios. |

## Requisitos

- **JDK 21** (probado con OpenJDK 21.0.8). El código no usa dependencias externas ni herramientas de construcción.
- Terminal o consola con soporte UTF-8 para mostrar correctamente los acentos y signos de interrogación.

## Compilación y ejecución

Desde la raíz del proyecto:

```bash
javac -encoding UTF-8 *.java
java Main
```

Si en Windows los acentos se ven incorrectamente, ejecuta con UTF-8 explícito:

```bash
java "-Dfile.encoding=UTF-8" "-Dstdout.encoding=UTF-8" Main
```

Para limpiar los archivos compilados:

```powershell
# PowerShell (Windows)
Remove-Item *.class
```

```bash
# Linux / macOS / Git Bash
rm *.class
```

## Ejemplo de uso

Menú principal:

```text
==== TINTORERÍA - MENÚ PRINCIPAL ====
1) Clientes (CRUD)
2) Servicios / Notas de venta
3) Buscar
4) Ordenar clientes
5) Mostrar clientes (iterativo)
6) Mostrar clientes (recursivo)
7) Notas de venta (listar / ver / eliminar)
8) Salir
Opción:
```

Flujo típico:

1. En `1) Clientes (CRUD)` → `1) Registrar cliente`, dar de alta a un cliente (nombre, fecha de registro y dirección).
2. En `2) Servicios / Notas de venta`, elegir el folio del cliente, seleccionar servicios del catálogo (por ejemplo `1` Camisa y `4` Traje, terminando con `0`) e indicar si hay entrega a domicilio.
3. La nota se genera y muestra su desglose. Ejemplo con Camisa ($50) + Traje ($120) y entrega a domicilio:

```text
=== NOTA DE VENTA #1 ===
Cliente: Ana López (Folio 0)
Fecha: 20/12/2026
Servicios:
0) Camisa - $50
1) Traje - $120
----------------------------------------
Subtotal: $170.00
Descuento por subtotal >= $100 (10%): -$17.00
Descuento en Traje (20%): -$24.00
Descuentos aplicados: -$41.00
Subtotal con descuentos: $129.00
Costo de envío: $10.00
IVA (16%): $22.24
Total a pagar: $161.24
========================================
```

4. En `7) Notas de venta` se pueden listar todas las notas, ver el detalle de una por folio o eliminarla por folio.
5. En `3) Buscar` se elige búsqueda lineal, binaria o recursiva por nombre; en `4) Ordenar clientes` se ordena por nombre o por fecha.

> La fecha de la nota se toma automáticamente del día en que se genera. Los folios de cliente comienzan en `0` y los de nota en `1`.

## Estructura del proyecto

```text
.
├── Cliente.java           # Datos del cliente y su lista de servicios
├── Fecha.java             # Fecha con comparación y validación
├── ListaClientes.java     # Lista enlazada simple de clientes (CRUD y recorridos)
├── ListaNotas.java        # Colección de notas de venta
├── ListaServicios.java    # Lista enlazada simple de servicios
├── Main.java              # Punto de entrada, menús y validación de entrada
├── NodoCliente.java       # Nodo de la lista de clientes
├── NodoServicio.java      # Nodo de la lista de servicios
├── NotaVenta.java         # Nota de venta y cálculo de importes
├── Servicio.java          # Servicio del catálogo
├── UtilBusqueda.java      # Búsqueda lineal y binaria
├── UtilOrdenamiento.java  # Ordenamiento por inserción (nombre y fecha)
├── UtilRecursividad.java  # Funciones recursivas
├── .gitignore             # Ignora compilados, IDE, logs y temporales
├── LICENSE                # Licencia MIT
└── README.md              # Documentación
```

## Autor

**AKERZII** — [github.com/AKERZII](https://github.com/AKERZII)

Proyecto académico de Estructura de Datos, preparado como pieza de portafolio.

## Licencia

Este proyecto se distribuye bajo la licencia **MIT**. Consulta el archivo [LICENSE](LICENSE) para más detalles.
