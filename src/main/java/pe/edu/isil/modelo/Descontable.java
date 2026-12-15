package pe.edu.isil.modelo;

// Interface: define un comportamiento que pueden adoptar clases no necesariamente relacionadas.
// Solo declara los métodos; cada clase que la implemente decide cómo hacerlo.
public interface Descontable {

    // Aplica un porcentaje de descuento al precio. Devuelve false si supera el máximo permitido.
    boolean aplicarDescuento(double porcentaje);

    // Porcentaje máximo de descuento que admite el producto
    double getDescuentoMaximo();
}
