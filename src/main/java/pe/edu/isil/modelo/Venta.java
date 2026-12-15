package pe.edu.isil.modelo;

import java.util.ArrayList;
import java.util.List;
import pe.edu.isil.util.ProCotizacion;

public class Venta implements Comparable<Venta> {

    private String numeroVenta;
    private Cliente cliente;
    private List<DetalleVenta> detalles;
    private double subtotal;
    private double descuento;
    private double baseImponible;
    private double igv;
    private double total;

    public Venta(Cliente cliente) {
        this.numeroVenta = ProCotizacion.generarNumeroVenta();
        this.cliente = cliente;
        this.detalles = new ArrayList<>();
        recalcularTotales();
    }

    public Venta(String numeroVenta, Cliente cliente) {
        this.numeroVenta = numeroVenta;
        this.cliente = cliente;
        this.detalles = new ArrayList<>();
        recalcularTotales();
    }

    // Sobrecarga 1: agregar pasando Producto y cantidad
    public void agregarDetalle(Producto producto, int cantidad) {
        if (producto == null || cantidad <= 0) {
            return;
        }
        for (DetalleVenta d : detalles) {
            if (d.getProducto().equals(producto)) {
                d.setCantidad(d.getCantidad() + cantidad);
                recalcularTotales();
                return;
            }
        }
        detalles.add(new DetalleVenta(producto, cantidad));
        recalcularTotales();
    }

    // Sobrecarga 2: agregar pasando el objeto DetalleVenta directamente
    public void agregarDetalle(DetalleVenta detalle) {
        if (detalle != null) {
            agregarDetalle(detalle.getProducto(), detalle.getCantidad());
        }
    }

    // Cadena de cálculo: subtotal -> descuento -> base -> IGV -> total
    public void recalcularTotales() {
        double sumaSubtotal = 0;
        int cantidadTotal = 0;

        for (DetalleVenta d : detalles) {
            sumaSubtotal += d.calcularSubtotal();
            cantidadTotal += d.getCantidad();
        }

        this.subtotal = ProCotizacion.redondear(sumaSubtotal);
        double tasaDesc = ProCotizacion.calcularPorcentajeDescuentoVolumen(cantidadTotal);
        this.descuento = ProCotizacion.redondear(this.subtotal * tasaDesc);
        this.baseImponible = ProCotizacion.calcularBaseImponible(this.subtotal, this.descuento);
        this.igv = ProCotizacion.calcularIGV(this.baseImponible);
        this.total = ProCotizacion.calcularTotal(this.baseImponible, this.igv);
    }

    public String getNumeroVenta() {
        return numeroVenta;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public List<DetalleVenta> getDetalles() {
        return new ArrayList<>(detalles);
    }

    public double getSubtotal() {
        return subtotal;
    }

    public double getDescuento() {
        return descuento;
    }

    public double getBaseImponible() {
        return baseImponible;
    }

    public double getIgv() {
        return igv;
    }

    public double getTotal() {
        return total;
    }

    // Orden natural por monto total
    @Override
    public int compareTo(Venta otra) {
        return Double.compare(this.total, otra.total);
    }

    @Override
    public String toString() {
        return numeroVenta + " | Cliente: " + cliente.getRazonSocial() + " (" + cliente.getRuc() + ")"
                + " | Subtotal: " + ProCotizacion.formatearMonto(subtotal)
                + " | Desc: " + ProCotizacion.formatearMonto(descuento)
                + " | Base: " + ProCotizacion.formatearMonto(baseImponible)
                + " | IGV: " + ProCotizacion.formatearMonto(igv)
                + " | Total: " + ProCotizacion.formatearMonto(total);
    }
}