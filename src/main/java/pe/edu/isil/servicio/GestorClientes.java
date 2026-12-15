package pe.edu.isil.servicio;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import pe.edu.isil.dao.ClienteDAO;
import pe.edu.isil.modelo.Cliente;
import pe.edu.isil.util.ProValidacion;

// Gestiona los clientes en memoria (ArrayList + HashSet) y los guarda en la base temporal (ClienteDAO).
public class GestorClientes {

    private List<Cliente> clientes = new ArrayList<>();
    private Set<Cliente> registrados = new HashSet<>();
    private ClienteDAO dao;

    public GestorClientes(ClienteDAO dao) {
        this.dao = dao;
    }

    public void cargarDesdeBD() {
        clientes.clear();
        registrados.clear();
        for (Cliente c : dao.listarTodos()) {
            if (registrados.add(c)) {
                clientes.add(c);
            }
        }
    }

    // Valida los datos con ProValidacion (String) y registra al cliente.
    // Devuelve "" si todo salió bien; si no, devuelve el mensaje del error.
    public String registrar(String ruc, String razonSocial, String telefono, String correo) {
        if (ruc == null) {
            ruc = "";
        }
        if (razonSocial == null) {
            razonSocial = "";
        }
        if (telefono == null) {
            telefono = "";
        }
        if (correo == null) {
            correo = "";
        }
        ruc = ruc.trim();
        telefono = telefono.trim();
        correo = correo.trim().toLowerCase();

        if (!ProValidacion.esRucValido(ruc)) {
            return "El RUC debe tener 11 dígitos numéricos.";
        }
        if (!ProValidacion.esRazonSocialValida(razonSocial)) {
            return "La razón social debe tener al menos 3 caracteres.";
        }
        if (!ProValidacion.esTelefonoValido(telefono)) {
            return "El teléfono debe tener 9 dígitos numéricos y empezar con 9.";
        }
        // El correo es opcional: solo se valida si el usuario escribió algo
        if (!correo.equals("") && !ProValidacion.esCorreoValido(correo)) {
            return "El correo no tiene un formato válido (ejemplo: ventas@empresa.com).";
        }

        Cliente nuevo = new Cliente(ruc, ProValidacion.formatearRazonSocial(razonSocial), telefono, correo);
        if (!registrados.add(nuevo)) {
            return "Ya existe un cliente con ese RUC.";
        }
        if (!dao.insertar(nuevo)) {
            registrados.remove(nuevo);
            return "No se pudo guardar el cliente (la base de datos temporal está llena).";
        }
        clientes.add(nuevo);
        return "";
    }

    // Devuelve el cliente con ese RUC o null si no existe
    public Cliente buscarPorRuc(String ruc) {
        if (ruc == null) {
            return null;
        }
        for (Cliente c : clientes) {
            if (c.getRuc().equals(ruc.trim())) {
                return c;
            }
        }
        return null;
    }

    // Elimina por RUC usando Iterator
    public boolean eliminar(String ruc) {
        Iterator<Cliente> it = clientes.iterator();
        while (it.hasNext()) {
            Cliente c = it.next();
            if (c.getRuc().equals(ruc.trim())) {
                it.remove();
                registrados.remove(c);
                dao.eliminar(c.getRuc());
                return true;
            }
        }
        return false;
    }

    public void listar() {
        if (clientes.isEmpty()) {
            System.out.println("No hay clientes registrados.");
            return;
        }
        for (Cliente c : clientes) {
            System.out.println(c);
        }
    }

    // Ordena una copia por razón social con Collections.sort (usa el compareTo de Cliente)
    public void listarOrdenadosPorRazonSocial() {
        if (clientes.isEmpty()) {
            System.out.println("No hay clientes registrados.");
            return;
        }
        List<Cliente> copia = new ArrayList<>(clientes);
        Collections.sort(copia);
        for (Cliente c : copia) {
            System.out.println(c);
        }
    }

    public int cantidad() {
        return clientes.size();
    }

    public List<Cliente> getClientes() {
        return new ArrayList<>(clientes);
    }
}
