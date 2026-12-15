package pe.edu.isil.dao;

import java.util.ArrayList;
import java.util.List;
import pe.edu.isil.modelo.Venta;

public class VentaDAO {

    private Venta[] baseVentas;
    private int contador;

    public VentaDAO() {
        this.baseVentas = new Venta[100];
        this.contador = 0;
    }

    public boolean insertar(Venta venta) {
        if (venta == null || contador >= baseVentas.length) {
            return false;
        }
        for (int i = 0; i < contador; i++) {
            if (baseVentas[i].getNumeroVenta().equalsIgnoreCase(venta.getNumeroVenta())) {
                return false;
            }
        }
        baseVentas[contador] = venta;
        contador++;
        return true;
    }

    public Venta buscarPorNumero(String numeroVenta) {
        if (numeroVenta == null) {
            return null;
        }
        for (int i = 0; i < contador; i++) {
            if (baseVentas[i].getNumeroVenta().equalsIgnoreCase(numeroVenta.trim())) {
                return baseVentas[i];
            }
        }
        return null;
    }

    public List<Venta> listarTodos() {
        List<Venta> lista = new ArrayList<>();
        for (int i = 0; i < contador; i++) {
            lista.add(baseVentas[i]);
        }
        return lista;
    }

    public int cantidad() {
        return contador;
    }
}