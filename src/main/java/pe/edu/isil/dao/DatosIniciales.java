package pe.edu.isil.dao;

import pe.edu.isil.modelo.Accesorio;
import pe.edu.isil.modelo.Cliente;
import pe.edu.isil.modelo.Laptop;
import pe.edu.isil.modelo.Procesador;

// Equivale al "script de carga" de una base de datos: llena las tablas temporales con datos de ejemplo.
// Los datos se insertan directamente en la base (arreglos); luego los servicios los cargan a colecciones.
public class DatosIniciales {

    public static void cargarProductos(ProductoDAO dao) {
        // Laptop(codigo, nombre, precio, stock, ramGB, procesador)
        dao.insertar(new Laptop("P001", "Laptop Lenovo IdeaPad", 2499.90, 10, 16, "Intel Core i5"));
        dao.insertar(new Laptop("P002", "Laptop Lenovo V15", 2299.90, 2, 8, "AMD Ryzen 5"));
        dao.insertar(new Laptop("P003", "Laptop Lenovo ThinkBook 14", 3599.90, 5, 16, "Intel Core i7"));
        dao.insertar(new Laptop("P004", "Laptop HP EliteBook", 3499.90, 9, 16, "Intel Core i7"));
        dao.insertar(new Laptop("P005", "Laptop Asus ExpertBook", 3349.90, 9, 16, "Intel Core i5"));

        // Procesador(codigo, nombre, precio, stock, nucleos, frecuenciaGHz)
        dao.insertar(new Procesador("P006", "Ryzen 5 5600", 549.00, 20, 6, 4.4));
        dao.insertar(new Procesador("P007", "Ryzen 7 5700", 799.00, 20, 8, 4.6));
        dao.insertar(new Procesador("P008", "Intel core i7-1200F", 680.00, 5, 12, 4.9));
        dao.insertar(new Procesador("P009", "Intel core i9-12900KF", 1797.00, 15, 16, 5.2));
        dao.insertar(new Procesador("P010", "Intel core i7-14700K", 1727.50, 1, 20, 5.6));

        // Accesorio(codigo, nombre, precio, stock, tipoAccesorio)
        dao.insertar(new Accesorio("P011", "RAM 16GB DDR4", 523.00, 35, "Memoria RAM"));
        dao.insertar(new Accesorio("P012", "RAM 16GB DDR5", 1309.50, 35, "Memoria RAM"));
        dao.insertar(new Accesorio("P013", "RAM 32GB DDR5", 2537.50, 35, "Memoria RAM"));
        dao.insertar(new Accesorio("P014", "SSD NVMe 512GB", 410.00, 25, "Almacenamiento"));
        dao.insertar(new Accesorio("P015", "SSD NVMe 1TB", 678.00, 25, "Almacenamiento"));
        dao.insertar(new Accesorio("P016", "SSD NVMe 2TB", 1169.00, 25, "Almacenamiento"));
        dao.insertar(new Accesorio("P017", "RTX 3050", 994.50, 8, "Tarjeta de video"));
        dao.insertar(new Accesorio("P018", "RTX 4060", 1499.00, 8, "Tarjeta de video"));
        dao.insertar(new Accesorio("P019", "RTX 4070", 2699.00, 8, "Tarjeta de video"));
        dao.insertar(new Accesorio("P020", "RTX 4090", 7299.00, 8, "Tarjeta de video"));
    }

    public static void cargarClientes(ClienteDAO dao) {
        // Cliente(ruc, razonSocial, telefono, correo) - datos ficticios
        dao.insertar(new Cliente("20123456789", "TECNO PERÚ SAC", "987654321", "ventas@tecnoperu.com"));
        dao.insertar(new Cliente("20987654321", "SERVICIOS ANDINOS EIRL", "976543210", "contacto@andinos.com.pe"));
        dao.insertar(new Cliente("20555666777", "COMERCIAL LIMA NORTE SAC", "965432109", ""));
        dao.insertar(new Cliente("10456789012", "JUAN PÉREZ SOTO", "954321098", "juan.perez@correo.com"));
    }
}
