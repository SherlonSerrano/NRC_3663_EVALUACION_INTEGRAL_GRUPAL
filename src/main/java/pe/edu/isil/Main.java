package pe.edu.isil;

import java.util.ArrayList;
import java.util.List;
import pe.edu.isil.dao.ClienteDAO;
import pe.edu.isil.dao.DatosIniciales;
import pe.edu.isil.dao.ProductoDAO;
import pe.edu.isil.dao.VentaDAO;
import pe.edu.isil.modelo.Accesorio;
import pe.edu.isil.modelo.Cliente;
import pe.edu.isil.modelo.DetalleVenta;
import pe.edu.isil.modelo.Laptop;
import pe.edu.isil.modelo.Procesador;
import pe.edu.isil.modelo.Producto;
import pe.edu.isil.modelo.Venta;
import pe.edu.isil.servicio.GestorClientes;
import pe.edu.isil.servicio.GestorVentas;
import pe.edu.isil.servicio.Inventario;
import pe.edu.isil.servicio.ReporteInventario;
import pe.edu.isil.util.Consola;
import pe.edu.isil.util.ProCotizacion;
import pe.edu.isil.util.ProValidacion;

// Interfaz de consola del sistema de Computec: menú principal y submenús.
public class Main {

    private static Consola consola = new Consola();
    private static Inventario inventario;
    private static GestorClientes gestorClientes;
    private static GestorVentas gestorVentas;
    private static ReporteInventario reporte = new ReporteInventario();

    public static void main(String[] args) {
        // 1) Se crea la base de datos temporal (arreglos) y se llena con datos de ejemplo
        ProductoDAO productoDAO = new ProductoDAO();
        ClienteDAO clienteDAO = new ClienteDAO();
        VentaDAO ventaDAO = new VentaDAO();
        DatosIniciales.cargarProductos(productoDAO);
        DatosIniciales.cargarClientes(clienteDAO);

        // 2) Los servicios cargan los datos de la base a sus colecciones
        inventario = new Inventario(productoDAO);
        gestorClientes = new GestorClientes(clienteDAO);
        gestorVentas = new GestorVentas(ventaDAO, inventario);
        inventario.cargarDesdeBD();
        gestorClientes.cargarDesdeBD();
        gestorVentas.cargarDesdeBD();

        int opcion;
        do {
            System.out.println("\n===== SISTEMA DE GESTIÓN COMPUTEC =====");
            System.out.println("1. Productos");
            System.out.println("2. Clientes");
            System.out.println("3. Ventas");
            System.out.println("4. Reportes");
            System.out.println("0. Salir");
            opcion = consola.leerEntero("Seleccione una opción: ");

            switch (opcion) {
                case 1:
                    menuProductos();
                    break;
                case 2:
                    menuClientes();
                    break;
                case 3:
                    menuVentas();
                    break;
                case 4:
                    menuReportes();
                    break;
                case 0:
                    System.out.println("Saliendo del sistema Computec... ¡Hasta luego!");
                    break;
                default:
                    System.out.println("Opción no válida. Intente nuevamente.");
            }
        } while (opcion != 0);

        consola.cerrar();
    }

    // ===================== PRODUCTOS =====================
    private static void menuProductos() {
        int opcion;
        do {
            System.out.println("\n--- MENÚ DE PRODUCTOS ---");
            System.out.println("1. Listar todos los productos");
            System.out.println("2. Listar productos por tipo");
            System.out.println("3. Buscar producto por código");
            System.out.println("4. Buscar productos por rango de precio");
            System.out.println("5. Registrar producto");
            System.out.println("6. Actualizar stock");
            System.out.println("7. Eliminar producto por código");
            System.out.println("8. Eliminar productos sin stock");
            System.out.println("9. Ordenar por precio (menor a mayor) y listar");
            System.out.println("10. Aplicar descuento general");
            System.out.println("0. Volver al menú principal");
            opcion = consola.leerEntero("Seleccione una opción: ");

            switch (opcion) {
                case 1:
                    System.out.println("\n[LISTADO GENERAL]");
                    inventario.listar();
                    break;
                case 2:
                    listarPorTipo();
                    break;
                case 3:
                    String codBuscar = consola.leerTexto("Código a buscar: ");
                    Producto encontrado = inventario.buscar(codBuscar);
                    if (encontrado != null) {
                        System.out.println("Encontrado: " + encontrado);
                    } else {
                        System.out.println("No se encontró ningún producto con ese código.");
                    }
                    break;
                case 4:
                    buscarPorRango();
                    break;
                case 5:
                    registrarProducto();
                    break;
                case 6:
                    actualizarStock();
                    break;
                case 7:
                    String codEliminar = consola.leerTexto("Código a eliminar: ");
                    if (inventario.eliminar(codEliminar)) {
                        System.out.println("¡Producto eliminado con éxito!");
                    } else {
                        System.out.println("No se encontró ningún producto con ese código.");
                    }
                    break;
                case 8:
                    int eliminados = inventario.eliminarSinStock();
                    System.out.println("Productos eliminados con stock 0: " + eliminados);
                    break;
                case 9:
                    inventario.ordenarPorPrecio();
                    System.out.println("\n[PRODUCTOS DE MENOR A MAYOR PRECIO]");
                    inventario.listar();
                    break;
                case 10:
                    aplicarDescuento();
                    break;
                case 0:
                    System.out.println("Volviendo al menú principal...");
                    break;
                default:
                    System.out.println("Opción no válida.");
            }
        } while (opcion != 0);
    }

    private static void listarPorTipo() {
        System.out.println("Tipo: 1. Laptop | 2. Procesador | 3. Accesorio");
        int tipo = consola.leerEntero("Elija el tipo: ");
        if (tipo == 1) {
            inventario.listar("Laptop");
        } else if (tipo == 2) {
            inventario.listar("Procesador");
        } else if (tipo == 3) {
            inventario.listar("Accesorio");
        } else {
            System.out.println("Tipo de producto no válido.");
        }
    }

    private static void buscarPorRango(){
        double minimo = consola.leerDecimal("Precio mínimo: ");
        double maximo = consola.leerDecimal("Precio máximo: ");
        if (minimo > maximo) {
            System.out.println("El precio mínimo no puede ser mayor que el máximo.");
            return;
        }
        List<Producto> encontrados = inventario.buscar(minimo, maximo);
        if (encontrados.isEmpty()) {
            System.out.println("No hay productos en ese rango de precio.");
        } else {
            for (Producto p : encontrados) {
                System.out.println(p);
            }
            System.out.println("Productos encontrados: " + encontrados.size());
        }
    }

    private static void registrarProducto() {
        System.out.println("\n[REGISTRAR PRODUCTO]");
        System.out.println("Tipo: 1. Laptop | 2. Procesador | 3. Accesorio");
        int tipo = consola.leerEntero("Elija el tipo: ");
        if (tipo < 1 || tipo > 3) {
            System.out.println("Tipo de producto no válido.");
            return;
        }

        String codigo = consola.leerTexto("Código (3 a 10 letras o dígitos): ");
        if (!ProValidacion.esCodigoProductoValido(codigo)) {
            System.out.println("El código debe tener de 3 a 10 caracteres, solo letras o dígitos.");
            return;
        }
        if (inventario.buscar(codigo) != null) {
            System.out.println("Error: Ya existe un producto con ese código.");
            return;
        }
        String nombre = consola.leerTexto("Nombre: ");
        double precio = consola.leerDecimalPositivo("Precio: ");
        int stock = consola.leerEntero("Stock: ");

        Producto nuevo = null;
        if (tipo == 1) {
            int ramGB = consola.leerEnteroPositivo("RAM (GB): ");
            String procesador = consola.leerTexto("Procesador: ");
            nuevo = new Laptop(codigo, nombre, precio, stock, ramGB, procesador);
        } else if (tipo == 2) {
            int nucleos = consola.leerEnteroPositivo("Núcleos: ");
            double frecuencia = consola.leerDecimalPositivo("Frecuencia (GHz): ");
            nuevo = new Procesador(codigo, nombre, precio, stock, nucleos, frecuencia);
        } else {
            String tipoAccesorio = consola.leerTexto("Tipo de accesorio: ");
            nuevo = new Accesorio(codigo, nombre, precio, stock, tipoAccesorio);
        }

        if (inventario.agregar(nuevo)) {
            System.out.println("¡Producto registrado con éxito!");
        } else {
            System.out.println("Error: no se pudo registrar (código repetido o base de datos llena).");
        }
    }

    private static void actualizarStock() {
        String codigo = consola.leerTexto("Código del producto: ");
        Producto p = inventario.buscar(codigo);
        if (p == null) {
            System.out.println("No se encontró ningún producto con ese código.");
            return;
        }
        System.out.println("Stock actual de " + p.getNombre() + ": " + p.getStock());
        int nuevoStock = consola.leerEntero("Nuevo stock: ");
        if (inventario.actualizarStock(codigo, nuevoStock)) {
            System.out.println("¡Stock actualizado con éxito!");
        } else {
            System.out.println("No se pudo actualizar el stock.");
        }
    }

    private static void aplicarDescuento() {
        double porcentaje = consola.leerDecimal("Porcentaje de descuento (%): ");
        int descontables = inventario.contarDescontables();
        int aplicados = inventario.aplicarDescuentoGeneral(porcentaje);
        System.out.println("Descuento aplicado a " + aplicados + " de " + descontables + " productos descontables.");
        if (aplicados < descontables) {
            System.out.println("Los demás superan su descuento máximo (Laptop: 20%, Accesorio: 10%).");
        }
        System.out.println("Los procesadores no admiten descuento.");
    }

    // ===================== CLIENTES =====================
    private static void menuClientes() {
        int opcion;
        do {
            System.out.println("\n--- MENÚ DE CLIENTES ---");
            System.out.println("1. Registrar cliente");
            System.out.println("2. Listar clientes");
            System.out.println("3. Buscar cliente por RUC");
            System.out.println("4. Listar clientes ordenados por razón social");
            System.out.println("5. Eliminar cliente por RUC");
            System.out.println("0. Volver al menú principal");
            opcion = consola.leerEntero("Seleccione una opción: ");

            switch (opcion) {
                case 1:
                    System.out.println("\n[REGISTRAR CLIENTE]");
                    String ruc = consola.leerTexto("RUC (11 dígitos): ");
                    String razon = consola.leerTexto("Razón social: ");
                    String telefono = consola.leerTexto("Teléfono (9 dígitos): ");
                    String correo = consola.leerTextoOpcional("Correo (opcional): ");
                    String error = gestorClientes.registrar(ruc, razon, telefono, correo);
                    if (error.equals("")) {
                        System.out.println("¡Cliente registrado con éxito!");
                    } else {
                        System.out.println("Error: " + error);
                    }
                    break;
                case 2:
                    System.out.println("\n[LISTADO DE CLIENTES]");
                    gestorClientes.listar();
                    break;
                case 3:
                    String rucBuscar = consola.leerTexto("RUC a buscar: ");
                    Cliente encontrado = gestorClientes.buscarPorRuc(rucBuscar);
                    if (encontrado != null) {
                        System.out.println("Encontrado: " + encontrado);
                    } else {
                        System.out.println("No se encontró ningún cliente con ese RUC.");
                    }
                    break;
                case 4:
                    System.out.println("\n[CLIENTES POR RAZÓN SOCIAL]");
                    gestorClientes.listarOrdenadosPorRazonSocial();
                    break;
                case 5:
                    String rucEliminar = consola.leerTexto("RUC a eliminar: ");
                    if (gestorClientes.eliminar(rucEliminar)) {
                        System.out.println("¡Cliente eliminado con éxito!");
                    } else {
                        System.out.println("No se encontró ningún cliente con ese RUC.");
                    }
                    break;
                case 0:
                    System.out.println("Volviendo al menú principal...");
                    break;
                default:
                    System.out.println("Opción no válida.");
            }
        } while (opcion != 0);
    }

    // ===================== VENTAS =====================
    private static void menuVentas() {
        int opcion;
        do {
            System.out.println("\n--- MENÚ DE VENTAS ---");
            System.out.println("1. Nueva venta");
            System.out.println("2. Historial de ventas");
            System.out.println("3. Ver comprobante por número");
            System.out.println("4. Ventas ordenadas por total (mayor a menor)");
            System.out.println("5. Venta de mayor monto");
            System.out.println("6. Ventas de un cliente");
            System.out.println("7. Total vendido");
            System.out.println("0. Volver al menú principal");
            opcion = consola.leerEntero("Seleccione una opción: ");

            switch (opcion) {
                case 1:
                    nuevaVenta();
                    break;
                case 2:
                    System.out.println("\n[HISTORIAL DE VENTAS]");
                    gestorVentas.listar();
                    break;
                case 3:
                    String numero = consola.leerTexto("Número de venta (ejemplo V-1234): ");
                    Venta venta = gestorVentas.buscar(numero);
                    if (venta != null) {
                        mostrarComprobante(venta);
                    } else {
                        System.out.println("No se encontró ninguna venta con ese número.");
                    }
                    break;
                case 4:
                    System.out.println("\n[VENTAS DE MAYOR A MENOR TOTAL]");
                    gestorVentas.listarOrdenadasPorTotalDesc();
                    break;
                case 5:
                    Venta mayor = gestorVentas.ventaMayor();
                    if (mayor != null) {
                        System.out.println("Venta de mayor monto: " + mayor);
                    } else {
                        System.out.println("Aún no se han registrado ventas.");
                    }
                    break;
                case 6:
                    String ruc = consola.leerTexto("RUC del cliente: ");
                    List<Venta> deCliente = ventasDeCliente(ruc);
                    if (deCliente.isEmpty()) {
                        System.out.println("Ese cliente no tiene ventas registradas.");
                    } else {
                        for (Venta v : deCliente) {
                            System.out.println(v);
                        }
                    }
                    break;
                case 7:
                    System.out.println("Ventas registradas: " + gestorVentas.getVentas().size());
                    System.out.println("Total vendido: " + ProCotizacion.formatearMonto(gestorVentas.totalVendido()));
                    break;
                case 0:
                    System.out.println("Volviendo al menú principal...");
                    break;
                default:
                    System.out.println("Opción no válida.");
            }
        } while (opcion != 0);
    }

    private static void nuevaVenta() {
        System.out.println("\n[NUEVA VENTA]");
        String ruc = consola.leerTexto("RUC del cliente: ");
        Cliente cliente = gestorClientes.buscarPorRuc(ruc);
        if (cliente == null) {
            System.out.println("Cliente no registrado. Regístrelo primero en el menú de Clientes.");
            return;
        }
        System.out.println("Cliente: " + cliente.getRazonSocial());

        Venta venta = new Venta(cliente);
        // Si el número aleatorio ya existe, se genera otra venta
        while (gestorVentas.buscar(venta.getNumeroVenta()) != null) {
            venta = new Venta(cliente);
        }
        boolean seguir = true;
        while (seguir) {
            String codigo = consola.leerTexto("Código del producto: ");
            Producto producto = inventario.buscar(codigo);
            if (producto == null) {
                System.out.println("No se encontró ningún producto con ese código.");
            } else {
                System.out.println(producto);
                int cantidad = consola.leerEnteroPositivo("Cantidad: ");
                int enVenta = cantidadEnVenta(venta, producto);
                if (enVenta + cantidad > producto.getStock()) {
                    System.out.println("Stock insuficiente (disponible: " + producto.getStock()
                            + ", ya en la venta: " + enVenta + ").");
                } else {
                    venta.agregarDetalle(producto, cantidad);
                    System.out.println("Producto agregado a la venta.");
                }
            }
            seguir = consola.confirmar("¿Agregar otro producto?");
        }

        if (venta.getDetalles().isEmpty()) {
            System.out.println("La venta no tiene productos y se canceló.");
            return;
        }
        mostrarComprobante(venta);
        if (consola.confirmar("¿Confirmar la venta?")) {
            if (gestorVentas.confirmarVenta(venta)) {
                System.out.println("¡Venta " + venta.getNumeroVenta() + " registrada con éxito!");
            } else {
                System.out.println("Error: no se pudo registrar la venta. Revise el stock.");
            }
        } else {
            System.out.println("Venta cancelada.");
        }
    }

    private static int cantidadEnVenta(Venta venta, Producto producto) {
        int cantidad = 0;
        for (DetalleVenta detalle : venta.getDetalles()) {
            if (detalle.getProducto().equals(producto)) {
                cantidad += detalle.getCantidad();
            }
        }
        return cantidad;
    }

    private static List<Venta> ventasDeCliente(String ruc) {
        List<Venta> encontradas = new ArrayList<>();
        for (Venta v : gestorVentas.getVentas()) {
            if (v.getCliente().getRuc().equals(ruc)) {
                encontradas.add(v);
            }
        }
        return encontradas;
    }

    private static void mostrarComprobante(Venta venta) {
        System.out.println("\n----- COMPROBANTE " + venta.getNumeroVenta() + " -----");
        System.out.println("Cliente: " + venta.getCliente().getRazonSocial()
                + " (" + venta.getCliente().getRuc() + ")");
        for (DetalleVenta detalle : venta.getDetalles()) {
            System.out.println(detalle);
        }
        System.out.println("Subtotal: " + ProCotizacion.formatearMonto(venta.getSubtotal()));
        System.out.println("Descuento: " + ProCotizacion.formatearMonto(venta.getDescuento()));
        System.out.println("Base imponible: " + ProCotizacion.formatearMonto(venta.getBaseImponible()));
        System.out.println("IGV (18%): " + ProCotizacion.formatearMonto(venta.getIgv()));
        System.out.println("Total: " + ProCotizacion.formatearMonto(venta.getTotal()));
    }

    // ===================== REPORTES =====================
    private static void menuReportes() {
        int opcion;
        do {
            System.out.println("\n--- MENÚ DE REPORTES ---");
            System.out.println("1. Producto más caro y más barato");
            System.out.println("2. Cantidad de productos por tipo");
            System.out.println("3. Valor total del inventario");
            System.out.println("4. Estadísticas de stock");
            System.out.println("5. Iniciales de los productos");
            System.out.println("0. Volver al menú principal");
            opcion = consola.leerEntero("Seleccione una opción: ");

            switch (opcion) {
                case 1:
                    Producto caro = inventario.masCaro();
                    Producto barato = inventario.masBarato();
                    if (caro == null) {
                        System.out.println("No hay productos para analizar.");
                    } else {
                        System.out.println("Más caro: " + caro);
                        System.out.println("Más barato: " + barato);
                    }
                    break;
                case 2:
                    System.out.println("\n--- CANTIDAD POR TIPO ---");
                    System.out.println("Laptop: " + inventario.contarPorTipo("Laptop"));
                    System.out.println("Procesador: " + inventario.contarPorTipo("Procesador"));
                    System.out.println("Accesorio: " + inventario.contarPorTipo("Accesorio"));
                    break;
                case 3:
                    System.out.println("Valor total del inventario: "
                            + ProCotizacion.formatearMonto(inventario.valorTotal()));
                    break;
                case 4:
                    reporte.mostrarEstadisticasStock(inventario.getProductos());
                    break;
                case 5:
                    reporte.mostrarInicialesUnicas(inventario.getProductos());
                    break;
                case 0:
                    System.out.println("Volviendo al menú principal...");
                    break;
                default:
                    System.out.println("Opción no válida.");
            }
        } while (opcion != 0);
    }
}
