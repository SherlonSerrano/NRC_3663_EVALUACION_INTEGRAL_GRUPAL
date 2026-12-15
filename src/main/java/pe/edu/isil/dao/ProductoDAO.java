package pe.edu.isil.dao;

import java.util.ArrayList;
import pe.edu.isil.modelo.Producto;

// BASE DE DATOS TEMPORAL de productos, implementada con un ARREGLO.
// "Temporal" porque los datos viven solo mientras el programa está ejecutándose.
// Hace de "tabla": insertar, buscar, actualizar, eliminar y listar registros.
public class ProductoDAO {

    private static final int CAPACIDAD = 200;

    // La "tabla": un arreglo de tamaño fijo y un contador de registros ocupados
    private Producto[] tabla = new Producto[CAPACIDAD];
    private int cantidad = 0;

    // Inserta un registro al final. Devuelve false si está llena o si el código ya existe.
    public boolean insertar(Producto producto) {
        if (producto == null || cantidad >= CAPACIDAD) {
            return false;
        }
        if (buscarPosicion(producto.getCodigo()) != -1) {
            return false;
        }
        tabla[cantidad] = producto;
        cantidad++;
        return true;
    }

    // Elimina un registro y recorre los siguientes una posición a la izquierda para no dejar huecos
    public boolean eliminar(String codigo) {
        int posicion = buscarPosicion(codigo);
        if (posicion == -1) {
            return false;
        }
        for (int i = posicion; i < cantidad - 1; i++) {
            tabla[i] = tabla[i + 1];
        }
        tabla[cantidad - 1] = null;
        cantidad--;
        return true;
    }

    public boolean actualizarStock(String codigo, int nuevoStock) {
        int posicion = buscarPosicion(codigo);
        if (posicion == -1 || nuevoStock < 0) {
            return false;
        }
        tabla[posicion].setStock(nuevoStock);
        return true;
    }

    public boolean actualizarPrecio(String codigo, double nuevoPrecio) {
        int posicion = buscarPosicion(codigo);
        if (posicion == -1 || nuevoPrecio < 0) {
            return false;
        }
        tabla[posicion].setPrecio(nuevoPrecio);
        return true;
    }

    public Producto buscarPorCodigo(String codigo) {
        int posicion = buscarPosicion(codigo);
        if (posicion == -1) {
            return null;
        }
        return tabla[posicion];
    }

    // Copia los registros del arreglo a un ArrayList para trabajar con ellos en memoria
    public ArrayList<Producto> listarTodos() {
        ArrayList<Producto> lista = new ArrayList<>();
        for (int i = 0; i < cantidad; i++) {
            lista.add(tabla[i]);
        }
        return lista;
    }

    public int contar() {
        return cantidad;
    }

    // Devuelve la posición del código en el arreglo, o -1 si no existe
    private int buscarPosicion(String codigo) {
        if (codigo == null) {
            return -1;
        }
        for (int i = 0; i < cantidad; i++) {
            if (tabla[i].getCodigo().equalsIgnoreCase(codigo.trim())) {
                return i;
            }
        }
        return -1;
    }
}
