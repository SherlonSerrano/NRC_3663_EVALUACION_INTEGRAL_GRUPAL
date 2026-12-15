package pe.edu.isil.servicio;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import pe.edu.isil.dao.ProductoDAO;
import pe.edu.isil.modelo.Descontable;
import pe.edu.isil.modelo.Producto;
import pe.edu.isil.util.ProCotizacion;

// Gestiona los productos en memoria con colecciones y los guarda en la base temporal (ProductoDAO).
// - ArrayList: mantiene los productos en orden y permite ordenarlos.
// - HashSet: detecta códigos duplicados rápidamente (usa equals/hashCode de Producto).
public class Inventario {

    private List<Producto> productos = new ArrayList<>();
    private Set<Producto> registrados = new HashSet<>();
    private ProductoDAO dao;

    public Inventario(ProductoDAO dao) {
        this.dao = dao;
    }

    // Trae los registros de la base temporal (arreglo) a las colecciones
    public void cargarDesdeBD() {
        productos.clear();
        registrados.clear();
        for (Producto p : dao.listarTodos()) {
            if (registrados.add(p)) {
                productos.add(p);
            }
        }
    }

    // Agrega un producto a las colecciones y a la base. Devuelve false si el código ya existe.
    public boolean agregar(Producto producto) {
        if (producto == null) {
            return false;
        }
        // HashSet.add devuelve false si ya contiene un elemento igual (mismo código)
        if (!registrados.add(producto)) {
            return false;
        }
        if (!dao.insertar(producto)) {
            registrados.remove(producto); // la base está llena: se deshace el cambio
            return false;
        }
        productos.add(producto);
        return true;
    }

    // Busca un producto por su código (sin distinguir mayúsculas). Devuelve null si no existe.
    public Producto buscar(String codigo) {
        if (codigo == null) {
            return null;
        }
        for (Producto p : productos) {
            if (p.getCodigo().equalsIgnoreCase(codigo.trim())) {
                return p;
            }
        }
        return null;
    }

    // SOBRECARGA de buscar: ahora por rango de precio. Devuelve todos los que coinciden.
    public List<Producto> buscar(double precioMin, double precioMax) {
        List<Producto> encontrados = new ArrayList<>();
        for (Producto p : productos) {
            if (p.getPrecio() >= precioMin && p.getPrecio() <= precioMax) {
                encontrados.add(p);
            }
        }
        return encontrados;
    }

    // Elimina un producto por código usando Iterator.
    // Con Iterator se puede borrar mientras se recorre; con un for each daría error.
    public boolean eliminar(String codigo) {
        Iterator<Producto> it = productos.iterator();
        while (it.hasNext()) {
            Producto p = it.next();
            if (p.getCodigo().equalsIgnoreCase(codigo.trim())) {
                it.remove();
                registrados.remove(p);
                dao.eliminar(p.getCodigo());
                return true;
            }
        }
        return false;
    }

    // Elimina todos los productos con stock 0 usando removeIf. Devuelve cuántos eliminó.
    public int eliminarSinStock() {
        List<String> codigos = new ArrayList<>();
        for (Producto p : productos) {
            if (p.getStock() == 0) {
                codigos.add(p.getCodigo());
            }
        }
        productos.removeIf(p -> p.getStock() == 0);
        registrados.removeIf(p -> p.getStock() == 0);
        for (String codigo : codigos) {
            dao.eliminar(codigo);
        }
        return codigos.size();
    }

    // Cambia el stock de un producto (no acepta valores negativos)
    public boolean actualizarStock(String codigo, int nuevoStock) {
        Producto p = buscar(codigo);
        if (p == null || nuevoStock < 0) {
            return false;
        }
        p.setStock(nuevoStock);
        dao.actualizarStock(p.getCodigo(), nuevoStock);
        return true;
    }

    // Resta unidades al stock cuando se vende. Devuelve false si no alcanza el stock.
    public boolean descontarStock(String codigo, int cantidad) {
        Producto p = buscar(codigo);
        if (p == null || cantidad <= 0 || p.getStock() < cantidad) {
            return false;
        }
        return actualizarStock(codigo, p.getStock() - cantidad);
    }

    // Aplica el descuento solo a los productos que implementan Descontable (instanceof).
    // Cada clase decide si lo acepta según su máximo. Devuelve a cuántos se les aplicó.
    public int aplicarDescuentoGeneral(double porcentaje) {
        int aplicados = 0;
        for (Producto p : productos) {
            if (p instanceof Descontable) {
                Descontable descontable = (Descontable) p;
                if (descontable.aplicarDescuento(porcentaje)) {
                    dao.actualizarPrecio(p.getCodigo(), p.getPrecio());
                    aplicados++;
                }
            }
        }
        return aplicados;
    }

    // Cuántos productos admiten descuento (son Descontable)
    public int contarDescontables() {
        int cantidad = 0;
        for (Producto p : productos) {
            if (p instanceof Descontable) {
                cantidad++;
            }
        }
        return cantidad;
    }

    // Muestra todos los productos en consola
    public void listar() {
        if (productos.isEmpty()) {
            System.out.println("El inventario está vacío.");
            return;
        }
        for (Producto p : productos) {
            System.out.println(p);
        }
    }

    // SOBRECARGA de listar: solo los productos del tipo indicado ("Laptop", "Procesador" o "Accesorio")
    public void listar(String tipo) {
        boolean encontrado = false;
        for (Producto p : productos) {
            if (p.getTipo().equalsIgnoreCase(tipo)) {
                System.out.println(p);
                encontrado = true;
            }
        }
        if (!encontrado) {
            System.out.println("No hay productos del tipo: " + tipo);
        }
    }

    // Ordena de menor a mayor precio con Collections.sort (usa el compareTo de Producto)
    public void ordenarPorPrecio() {
        Collections.sort(productos);
    }

    // Collections.max y Collections.min usan el mismo orden natural (precio)
    public Producto masCaro() {
        if (productos.isEmpty()) {
            return null;
        }
        return Collections.max(productos);
    }

    public Producto masBarato() {
        if (productos.isEmpty()) {
            return null;
        }
        return Collections.min(productos);
    }

    // Cuenta los productos de un tipo con Collections.frequency sobre una lista de tipos
    public int contarPorTipo(String tipo) {
        List<String> tipos = new ArrayList<>();
        for (Producto p : productos) {
            tipos.add(p.getTipo());
        }
        return Collections.frequency(tipos, tipo);
    }

    // Valor total del inventario: acumulador de precio por stock
    public double valorTotal() {
        double total = 0;
        for (Producto p : productos) {
            total = total + p.getPrecio() * p.getStock();
        }
        return ProCotizacion.redondear(total);
    }

    public int cantidad() {
        return productos.size();
    }

    public boolean estaVacio() {
        return productos.isEmpty();
    }

    // Devuelve una copia de la lista: así otras clases no alteran el inventario sin pasar por sus métodos
    public List<Producto> getProductos() {
        return new ArrayList<>(productos);
    }
}
