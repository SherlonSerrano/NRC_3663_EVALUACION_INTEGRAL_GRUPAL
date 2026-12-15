package pe.edu.isil.modelo;

import pe.edu.isil.util.ProCotizacion;

// Subclase de Producto (herencia con extends) que además implementa la interface Descontable
public class Laptop extends Producto implements Descontable {

    private int ramGB;
    private String procesador;

    private static final double DESCUENTO_MAXIMO = 20.0;

    public Laptop(String codigo, String nombre, double precio, int stock,
                  int ramGB, String procesador) {
        super(codigo, nombre, precio, stock); // primero se construye la parte de Producto
        this.ramGB = ramGB;
        this.procesador = procesador;
    }

    public int getRamGB() {
        return ramGB;
    }

    public String getProcesador() {
        return procesador;
    }

    // SOBRESCRITURA de los métodos abstractos de Producto
    @Override
    public int calcularGarantiaMeses() {
        return 24;
    }

    @Override
    public String getTipo() {
        return "Laptop";
    }

    // Implementación del método de la interface Descontable
    @Override
    public boolean aplicarDescuento(double porcentaje) {
        if (porcentaje < 0 || porcentaje > DESCUENTO_MAXIMO) {
            return false;
        }
        double nuevoPrecio = getPrecio() * (1 - porcentaje / 100);
        setPrecio(ProCotizacion.redondear(nuevoPrecio));
        return true;
    }

    @Override
    public double getDescuentoMaximo() {
        return DESCUENTO_MAXIMO;
    }

    // SOBRESCRITURA de toString reutilizando el de la superclase
    @Override
    public String toString() {
        return super.toString()
                + " | RAM: " + ramGB + " GB"
                + " | Procesador: " + procesador;
    }
}
