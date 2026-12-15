package pe.edu.isil.servicio;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import pe.edu.isil.dao.VentaDAO;
import pe.edu.isil.modelo.DetalleVenta;
import pe.edu.isil.modelo.Producto;
import pe.edu.isil.modelo.Venta;
import pe.edu.isil.util.ProCotizacion;

public class GestorVentas {

    private List<Venta> ventas = new ArrayList<>();
    private VentaDAO dao;
    private Inventario inventario;

    public GestorVentas(VentaDAO dao, Inventario inventario) {
        this.dao = dao;
        this.inventario = inventario;
    }

    public void cargarDesdeBD() {
        ventas.clear();
        ventas.addAll(dao.listarTodos());
    }

    // Valida todo el stock antes de descontar para no dejar ventas a medias
    public boolean confirmarVenta(Venta venta) {
        if (venta == null || venta.getCliente() == null || venta.getDetalles().isEmpty()) {
            return false;
        }

        // Paso 1: Validar stock disponible de todos los detalles
        for (DetalleVenta d : venta.getDetalles()) {
            Producto prodEnInventario = inventario.buscar(d.getProducto().getCodigo());
            if (prodEnInventario == null || prodEnInventario.getStock() < d.getCantidad()) {
                return false;
            }
        }

        // Paso 2: Guardar en BD y memoria
        if (!dao.insertar(venta)) {
            return false;
        }

        // Paso 3: Descontar stock recién cuando todo es válido
        for (DetalleVenta d : venta.getDetalles()) {
            inventario.descontarStock(d.getProducto().getCodigo(), d.getCantidad());
        }

        ventas.add(venta);
        return true;
    }

    public Venta buscar(String numeroVenta) {
        if (numeroVenta == null) {
            return null;
        }
        for (Venta v : ventas) {
            if (v.getNumeroVenta().equalsIgnoreCase(numeroVenta.trim())) {
                return v;
            }
        }
        return null;
    }

    public void listar() {
        if (ventas.isEmpty()) {
            System.out.println("No hay ventas registradas.");
            return;
        }
        for (Venta v : ventas) {
            System.out.println(v);
        }
    }

    // Ordena de mayor a menor monto total con Collections.reverseOrder
    public void listarOrdenadasPorTotalDesc() {
        if (ventas.isEmpty()) {
            System.out.println("No hay ventas registradas.");
            return;
        }
        List<Venta> ordenadas = new ArrayList<>(ventas);
        ordenadas.sort(Collections.reverseOrder());
        for (Venta v : ordenadas) {
            System.out.println(v);
        }
    }

    // Venta de mayor monto usando Collections.max
    public Venta ventaMayor() {
        if (ventas.isEmpty()) {
            return null;
        }
        return Collections.max(ventas);
    }

    // Acumulador de todas las ventas confirmadas
    public double totalVendido() {
        double acumulado = 0;
        for (Venta v : ventas) {
            acumulado += v.getTotal();
        }
        return ProCotizacion.redondear(acumulado);
    }

    public List<Venta> getVentas() {
        return new ArrayList<>(ventas);
    }
}