# Evaluación Integral - Sistema de gestión de productos, clientes y ventas (Computec)

## Propósito
Aplicación de consola en Java para una tienda de tecnología (Computec). Permite gestionar
**productos** (laptops, procesadores y accesorios), **clientes** y **ventas**, con descuentos por
volumen e IGV, reportes y una **base de datos temporal implementada con arreglos**.
Integra lo visto en el curso: POO, estructuras de control, Math y String, colecciones,
herencia, clase abstracta e interface, encapsulamiento, sobrecarga y sobrescritura.

## Integrantes
| Integrante | Parte desarrollada |
|---|---|
| Sherlon Lisber Serrano Garcia | Repositorio, jerarquía de productos (`Producto`, `Descontable`, `Laptop`, `Procesador`, `Accesorio`), `ProductoDAO` e `Inventario` |
| Alvaro Carita Huaman | `Cliente`, `ProValidacion` (String), `ClienteDAO` y `GestorClientes` |
| Angelo Leonardo Fabrizio Cuadros Castillo | `ProCotizacion` (Math), `DetalleVenta`, `Venta`, `VentaDAO` y `GestorVentas` |
| Ricardo Chauca Velazco | `Main` (menús), `Consola` (lectura segura) y `ReporteInventario` |
| Yanire Alcantara Salinas | `DatosIniciales`, plan de pruebas y evidencias, README y coordinación del video |

## Tecnologías utilizadas
Java 21, Maven, IntelliJ IDEA, Git y GitHub.

## Instrucciones de ejecución
1. Instalar el JDK 21 e IntelliJ IDEA.
2. Clonar el repositorio y abrirlo como proyecto Maven (**File > Open** sobre la carpeta con el `pom.xml`).
3. Esperar a que IntelliJ cargue el proyecto y ejecutar la clase `pe.edu.isil.Main`.
4. Usar el menú de consola. Al iniciar, el sistema ya trae 20 productos y 4 clientes de ejemplo.

Notas: los decimales se pueden escribir con punto o con coma (`59.90` o `59,90`). Los datos
**no se conservan** al cerrar el programa (la base de datos es temporal).

## Estructura del proyecto
```
src/main/java/pe/edu/isil/
├── Main.java                  Menú principal y submenús (interfaz de consola)
├── modelo/                    Entidades del negocio
│   ├── Producto.java          Clase abstracta (base de la jerarquía)
│   ├── Descontable.java       Interface
│   ├── Laptop.java, Procesador.java, Accesorio.java   Subclases
│   ├── Cliente.java, Venta.java, DetalleVenta.java
├── servicio/                  Lógica del negocio con colecciones
│   ├── Inventario.java, GestorClientes.java, GestorVentas.java
│   └── ReporteInventario.java
├── dao/                       Base de datos temporal (arreglos)
│   ├── ProductoDAO.java, ClienteDAO.java, VentaDAO.java
│   └── DatosIniciales.java    Carga de datos de ejemplo
└── util/
    ├── ProValidacion.java     Validaciones con String
    ├── ProCotizacion.java     Cálculos con Math
    └── Consola.java           Lectura segura desde consola
evidencias/                    Capturas de funcionamiento
```

## Diseño adoptado

### Diagrama de clases
```mermaid
classDiagram
    class Producto {
        <<abstract>>
        -String codigo
        -String nombre
        -double precio
        -int stock
        +calcularGarantiaMeses() int*
        +getTipo() String*
        +toString() String
    }
    class Descontable {
        <<interface>>
        +aplicarDescuento(double porcentaje) boolean
        +getDescuentoMaximo() double
    }
    Producto <|-- Laptop
    Producto <|-- Procesador
    Producto <|-- Accesorio
    Descontable <|.. Laptop
    Descontable <|.. Accesorio
    Venta "1" *-- "many" DetalleVenta
    DetalleVenta --> Producto
    Venta --> Cliente
    Inventario o-- Producto
    GestorClientes o-- Cliente
    GestorVentas o-- Venta
    Inventario --> ProductoDAO
    GestorClientes --> ClienteDAO
    GestorVentas --> VentaDAO
```

### Base de datos temporal con arreglos
Los datos se guardan en tres "tablas" que son **arreglos** (`Producto[]`, `Cliente[]`, `Venta[]`) dentro de
las clases `ProductoDAO`, `ClienteDAO` y `VentaDAO`. Cada una ofrece insertar, buscar, actualizar,
eliminar y listar, como lo haría una base de datos real. Es **temporal** porque los datos viven solo
mientras el programa está en ejecución.

Flujo de los datos:
1. Al iniciar, `DatosIniciales` llena los arreglos con datos de ejemplo (como un script de carga).
2. Los servicios (`Inventario`, `GestorClientes`, `GestorVentas`) copian esos datos a **colecciones**
   (`ArrayList` y `HashSet`) para trabajar con ellos.
3. Cada alta, baja o cambio se hace en la colección y también en el arreglo (la "base").

Se usan colecciones para trabajar y arreglos como almacenamiento porque las colecciones facilitan
buscar, ordenar y eliminar (`Collections`, `Iterator`, `removeIf`), mientras que la capa de datos queda
separada: si más adelante se cambiara por JDBC y una base real, solo habría que modificar las clases `dao`.

### Dónde se aplica cada tema del curso
| Tema | Dónde se aplica |
|---|---|
| Clases, atributos, constructores, métodos | Todas las clases del modelo |
| Estructuras de control | Menús con `do-while` y `switch`; validaciones con `if`; recorridos con `for` y `while` |
| Clase nativa String | `ProValidacion`: `trim`, `length`, `charAt`, `contains`, `indexOf`, `lastIndexOf`, `startsWith`, `replace`, `toUpperCase`, `equalsIgnoreCase` |
| Clase nativa Math | `ProCotizacion`: `round`, `pow`, `max`, `random` |
| Colecciones | `ArrayList` y `HashSet` en los servicios; `Collections.sort`, `max`, `min`, `frequency`; `Iterator`; `removeIf` |
| Clases wrapper (S12) | `ReporteInventario`: `ArrayList<Integer>` con autoboxing, `Integer.sum/max/min`, `HashSet<Character>` |
| Herencia | `Laptop`, `Procesador` y `Accesorio` extienden `Producto` |
| Clase abstracta | `Producto` (métodos abstractos `calcularGarantiaMeses` y `getTipo`) |
| Interface | `Descontable`, implementada por `Laptop` y `Accesorio` |
| Encapsulamiento | Atributos `private` con getters y setters solo donde hacen falta |
| Sobrescritura | `toString`, `equals`, `hashCode`, `compareTo` y los métodos abstractos |
| Sobrecarga | `Inventario.listar()` y `listar(tipo)`; `buscar(codigo)` y `buscar(min, max)`; `Venta.agregarDetalle(producto, cantidad)` y `agregarDetalle(producto)`; `ProCotizacion.redondear(valor)` y `redondear(valor, decimales)` |
| Polimorfismo | Una lista de `Producto` guarda laptops, procesadores y accesorios; cada uno muestra su propio `toString` y garantía |

### Reglas de negocio
- Descuento por volumen en cada venta: 5 % desde 3 unidades, 10 % desde 5 y 15 % desde 10 unidades.
- IGV del 18 % sobre la base imponible (subtotal menos descuento).
- Descuento general de productos: máximo 20 % para laptops y 10 % para accesorios; los procesadores no admiten descuento.
- No se permite vender más unidades que el stock, ni repetir códigos de producto, ni RUC de cliente.

## Pruebas y evidencias
Se probaron los menús de Productos, Clientes, Ventas y Reportes. Las capturas están en la carpeta [`evidencias/`](evidencias/).

| Prueba | Resultado |
|---|---|
| Venta de 10 unidades (5 % de descuento) | Subtotal S/ 5360.00, descuento S/ 268.00, IGV S/ 916.56, total S/ 6008.56 |
| Venta de 20 unidades (10 % de descuento) | Total S/ 16970.76 |
| Venta de 1 unidad (sin descuento) | Total S/ 2038.45 |
| Venta con más unidades que el stock | "Stock insuficiente" y no se registra |
| Código de producto o RUC repetido | Se rechaza con mensaje de error |
| Descuento general de 15 % | Se aplica solo a las 5 laptops; los procesadores no lo admiten |
| Letras o datos vacíos en los menús | Se vuelve a pedir el dato; el programa no se cierra |
| Inventario vacío | Los reportes avisan "No hay productos para analizar" |

Limitaciones conocidas: los datos son temporales (se pierden al cerrar el programa) y las tablas de arreglos tienen capacidad fija (200 productos, 100 clientes y 500 ventas).

## Video de exposición
[Pegar aquí el enlace del video de YouTube]
