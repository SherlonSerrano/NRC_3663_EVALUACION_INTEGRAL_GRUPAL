package pe.edu.isil.modelo;

import pe.edu.isil.util.ProCotizacion;

// Subclase de Producto que implementa Descontable, con un máximo de descuento menor que el de Laptop
public class Accesorio extends Producto implements Descontable {

    private String tipoAccesorio;

    private static final double DESCUENTO_MAXIMO = 10.0;

    public Accesorio(String codigo, String nombre, double precio, int stock,
                     String tipoAccesorio) {
        super(codigo, nombre, precio, stock);
        this.tipoAccesorio = tipoAccesorio;
    }

    public String getTipoAccesorio() {
        return tipoAccesorio;
    }

    @Override
    public int calcularGarantiaMeses() {
        return 6;
    }

    @Override
    public String getTipo() {
        return "Accesorio";
    }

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

    @Override
    public String toString() {
        return super.toString()
                + " | Tipo de accesorio: " + tipoAccesorio;
    }
}
