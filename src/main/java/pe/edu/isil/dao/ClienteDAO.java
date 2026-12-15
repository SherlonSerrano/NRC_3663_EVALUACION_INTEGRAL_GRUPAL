package pe.edu.isil.dao;

import java.util.ArrayList;
import pe.edu.isil.modelo.Cliente;

// BASE DE DATOS TEMPORAL de clientes, implementada con un ARREGLO (la clave es el RUC)
public class ClienteDAO {

    private static final int CAPACIDAD = 100;

    private Cliente[] tabla = new Cliente[CAPACIDAD];
    private int cantidad = 0;

    public boolean insertar(Cliente cliente) {
        if (cliente == null || cantidad >= CAPACIDAD) {
            return false;
        }
        if (buscarPosicion(cliente.getRuc()) != -1) {
            return false;
        }
        tabla[cantidad] = cliente;
        cantidad++;
        return true;
    }

    public boolean eliminar(String ruc) {
        int posicion = buscarPosicion(ruc);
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

    public Cliente buscarPorRuc(String ruc) {
        int posicion = buscarPosicion(ruc);
        if (posicion == -1) {
            return null;
        }
        return tabla[posicion];
    }

    public ArrayList<Cliente> listarTodos() {
        ArrayList<Cliente> lista = new ArrayList<>();
        for (int i = 0; i < cantidad; i++) {
            lista.add(tabla[i]);
        }
        return lista;
    }

    public int contar() {
        return cantidad;
    }

    private int buscarPosicion(String ruc) {
        if (ruc == null) {
            return -1;
        }
        for (int i = 0; i < cantidad; i++) {
            if (tabla[i].getRuc().equals(ruc.trim())) {
                return i;
            }
        }
        return -1;
    }
}
