package pe.edu.isil.servicio;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import pe.edu.isil.modelo.Producto;
import pe.edu.isil.util.ProCotizacion;

// Reportes que usan clases wrapper y colecciones genéricas (sesión 12):
// ArrayList<Integer> con autoboxing, métodos de Integer y HashSet<Character>.
public class ReporteInventario {

    // Estadísticas de stock: total, máximo, mínimo y promedio
    public void mostrarEstadisticasStock(List<Producto> productos) {
        if (productos.isEmpty()) {
            System.out.println("No hay productos para analizar.");
            return;
        }
        // Autoboxing: cada int del stock se convierte automáticamente en un objeto Integer
        List<Integer> stocks = new ArrayList<>();
        for (Producto p : productos) {
            stocks.add(p.getStock());
        }

        int total = 0;
        int maximo = stocks.get(0);
        int minimo = stocks.get(0);
        for (Integer s : stocks) {
            total = Integer.sum(total, s);
            maximo = Integer.max(maximo, s);
            minimo = Integer.min(minimo, s);
        }
        double promedio = ProCotizacion.redondear((double) total / stocks.size());

        System.out.println("\n--- ESTADÍSTICAS DE STOCK ---");
        System.out.println("Productos analizados: " + stocks.size());
        System.out.println("Unidades en total: " + total);
        System.out.println("Mayor stock: " + maximo);
        System.out.println("Menor stock: " + minimo);
        System.out.println("Stock promedio: " + promedio);
    }

    // Letras iniciales distintas de los nombres de producto. HashSet no repite elementos.
    public void mostrarInicialesUnicas(List<Producto> productos) {
        if (productos.isEmpty()) {
            System.out.println("No hay productos para analizar.");
            return;
        }
        Set<Character> iniciales = new HashSet<>();
        for (Producto p : productos) {
            char primera = Character.toUpperCase(p.getNombre().charAt(0));
            iniciales.add(primera);
        }
        // HashSet no garantiza orden: se pasa a una lista y se ordena con Collections.sort
        List<Character> ordenadas = new ArrayList<>(iniciales);
        Collections.sort(ordenadas);

        System.out.println("\n--- INICIALES DE LOS PRODUCTOS ---");
        System.out.println("Letras distintas: " + ordenadas.size());
        System.out.println("Letras: " + ordenadas);
    }
}
