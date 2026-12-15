package pe.edu.isil.util;

public class ProCotizacion {

    private static final double IGV_TASA = 0.18;

    // Sobrecarga a 2 decimales
    public static double redondear(double valor) {
        return redondear(valor, 2);
    }

    // Sobrecarga a N decimales con Math.pow y Math.round
    public static double redondear(double valor, int decimales) {
        double factor = Math.pow(10, decimales);
        return Math.round(valor * factor) / factor;
    }

    // Número aleatorio de venta
    public static String generarNumeroVenta() {
        int aleatorio = (int) (Math.random() * 900000) + 100000;
        return "V-" + aleatorio;
    }

    // Descuento por volumen
    public static double calcularPorcentajeDescuentoVolumen(int cantidadTotal) {
        if (cantidadTotal >= 10) {
            return 0.15;
        } else if (cantidadTotal >= 5) {
            return 0.10;
        } else if (cantidadTotal >= 3) {
            return 0.05;
        }
        return 0.0;
    }

    // Base imponible no negativa con Math.max
    public static double calcularBaseImponible(double subtotal, double montoDescuento) {
        double base = Math.max(0.0, subtotal - montoDescuento);
        return redondear(base);
    }

    public static double calcularIGV(double baseImponible) {
        return redondear(baseImponible * IGV_TASA);
    }

    public static double calcularTotal(double baseImponible, double igv) {
        return redondear(baseImponible + igv);
    }

    // Requerido por Producto.java
    public static String formatearMonto(double monto) {
        return "S/ " + String.format("%.2f", redondear(monto));
    }
}