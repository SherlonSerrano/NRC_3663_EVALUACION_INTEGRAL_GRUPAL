package pe.edu.isil.modelo;

import pe.edu.isil.util.ProCotizacion;

public class DetalleVenta {

    private Producto producto;
    private int cantidad;
    private double precioUnitario;

    public DetalleVenta(Producto producto, int cantidad) {
        this.producto = producto;
        this.cantidad = cantidad;
        this.precioUnitario = producto.getPrecio();
    }

    public Producto getProducto() {
        return producto;
    }

    public int getCantidad() {
        return cantidad;
    }

    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }

    public double getPrecioUnitario() {
        return precioUnitario;
    }

    public double calcularSubtotal() {
        return ProCotizacion.redondear(precioUnitario * cantidad);
    }

    @Override
    public String toString() {
        return producto.getCodigo() + " | " + producto.getNombre()
                + " | Cant: " + cantidad
                + " | P.Unit: " + ProCotizacion.formatearMonto(precioUnitario)
                + " | Subtotal: " + ProCotizacion.formatearMonto(calcularSubtotal());
    }
}
