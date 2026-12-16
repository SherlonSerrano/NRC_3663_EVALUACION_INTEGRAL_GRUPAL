# Reparto del trabajo (5 integrantes)

Rutina de Git de todos: `git pull` antes de empezar; `git add` solo de sus archivos; `git commit` con mensaje claro;
`git pull` y `git push`. Nunca `git push --force`. Configurar la identidad con `git config --global user.name`
y `git config --global user.email` (el correo de GitHub), porque los commits son la evidencia de quién hizo cada parte.

Orden sugerido para subir (así el proyecto compila cuanto antes):
1. Integrante 1: proyecto base (`pom.xml`, `.gitignore`, `README.md`, `docs/`, `evidencias/`).
2. Integrante 3: `ProCotizacion` (no depende de nada y la usan varias clases).
3. Integrantes 2 y 1: `ProValidacion`, `Cliente` y la jerarquía de productos.
4. Integrantes 3, 2 y 1: `DetalleVenta`, `Venta`, DAO y servicios.
5. Integrantes 5 y 4: `DatosIniciales`, `Consola`, `ReporteInventario` y `Main`.
Hasta que estén todos los archivos, habrá errores de compilación por clases que aún no existen: es normal.

| Integrante | Archivos |
|---|---|
| 1 | `modelo/Descontable`, `modelo/Producto`, `modelo/Laptop`, `modelo/Procesador`, `modelo/Accesorio`, `dao/ProductoDAO`, `servicio/Inventario` |
| 2 | `modelo/Cliente`, `util/ProValidacion`, `dao/ClienteDAO`, `servicio/GestorClientes` |
| 3 | `util/ProCotizacion`, `modelo/DetalleVenta`, `modelo/Venta`, `dao/VentaDAO`, `servicio/GestorVentas` |
| 4 | `Main`, `util/Consola`, `servicio/ReporteInventario` |
| 5 | `dao/DatosIniciales`, `docs/PLAN_DE_PRUEBAS.md`, `evidencias/`, `README.md` |

## Integrante 1 - Jerarquía de productos e inventario
**Qué hace:** crea el repositorio y el proyecto base, y desarrolla `Producto` (clase abstracta), `Descontable` (interface), las tres
subclases, la "tabla" `ProductoDAO` e `Inventario`.
**Qué debe entender para explicar:**
- Por qué `Producto` es abstracta y qué obligan sus métodos abstractos (`calcularGarantiaMeses`, `getTipo`).
- Encapsulamiento: atributos `private`, getters y solo los setters necesarios; por qué no existe `setCodigo`.
- `equals` y `hashCode` por código, y por qué el `HashSet` los necesita; `compareTo` por precio y qué permite (`sort`, `max`, `min`).
- Sobrescritura (`toString` con `super.toString()`) y sobrecarga (`listar()` y `listar(tipo)`; `buscar(codigo)` y `buscar(min, max)`).
- Por qué `Procesador` no es `Descontable`, y cómo `instanceof` decide quién recibe descuento.
- `ArrayList` + `HashSet` juntos, `Iterator` al eliminar y `removeIf`.
**Cómo probar:** pruebas P01 a P22.

## Integrante 2 - Clientes y validaciones con String
**Qué hace:** `Cliente`, `ProValidacion`, `ClienteDAO` (arreglo de clientes) y `GestorClientes`.
**Qué debe entender para explicar:**
- Cada método de `ProValidacion` y los métodos de `String` que usa (`trim`, `length`, `charAt`, `contains`, `indexOf`, `lastIndexOf`, `startsWith`, `replace`, `toUpperCase`).
- Por qué el correo ya no exige terminar en `.com` y por qué es opcional.
- Cómo `registrar` devuelve un mensaje de error o vacío, y el `HashSet` de clientes con `equals` y `hashCode` por RUC.
- Cómo funciona el arreglo de `ClienteDAO`: insertar al final, y eliminar recorriendo los elementos para no dejar huecos.
**Cómo probar:** pruebas C01 a C10 y M05.

## Integrante 3 - Ventas y cálculos con Math
**Qué hace:** `ProCotizacion`, `DetalleVenta`, `Venta`, `VentaDAO` y `GestorVentas`.
**Qué debe entender para explicar:**
- Los métodos de `Math` usados: `round` y `pow` (redondeo a decimales), `max` (la base no es negativa) y `random` (número de venta).
- La cadena de cálculo: subtotal, descuento por volumen, base imponible, IGV y total.
- Por qué `DetalleVenta` guarda el precio del momento de la venta.
- Cómo `confirmarVenta` valida todo el stock antes de descontar, para no dejar una venta a medias.
- `Collections.sort` con `reverseOrder`, `Collections.max` y el acumulador de `totalVendido`.
- La sobrecarga de `redondear` y de `agregarDetalle`.
**Cómo probar:** pruebas V01 a V15 y M04.

## Integrante 4 - Menús, lectura segura y reportes
**Qué hace:** `Main` (menú principal y submenús), `Consola` y `ReporteInventario`.
**Qué debe entender para explicar:**
- La estructura de menús con `do-while` y `switch`, y cómo se conectan los servicios.
- Por qué `Consola` lee todo como texto y valida antes de convertir (así escribir letras no cierra el programa).
- Los reportes de la sesión 12: autoboxing en `ArrayList<Integer>`, métodos de `Integer`, y `HashSet<Character>` con `Character.toUpperCase`.
- Por qué el `HashSet` no mantiene el orden y cómo se ordena al final.
**Cómo probar:** pruebas R01 a R05 y M01 a M03, M06 y M07.

## Integrante 5 - Datos iniciales, pruebas, README y video
**Qué hace:** `DatosIniciales`, ejecuta el plan de pruebas con capturas, completa el README y coordina la grabación.
**Qué debe entender para explicar:**
- La arquitectura por capas: modelo, servicio (colecciones), dao (base temporal con arreglos), util e interfaz de consola.
- El flujo de datos: `DatosIniciales` llena los arreglos, los servicios los copian a colecciones y cada cambio se escribe en ambos.
- Por qué se usan arreglos como base temporal (indicación del profesor) y colecciones para trabajar, y que cambiar a una base real solo tocaría las clases `dao`.
- El resultado de las pruebas y las limitaciones conocidas.
**Entregables:** `docs/PLAN_DE_PRUEBAS.md` con la columna "Obtenido" completa, capturas en `evidencias/`, README con nombres, enlace del video y revisión final clonando el repo desde cero.

## Cronograma (lunes a miércoles)
| Cuándo | Qué | Quién |
|---|---|---|
| Lunes, primer bloque | Repo y proyecto base; todos instalan JDK 21 y clonan | 1 / todos |
| Lunes, segundo bloque | Cada uno sube sus archivos, entiende su código y lo prueba | 1, 2, 3, 4, 5 |
| Martes, mañana | Compilar todo junto, corregir errores de integración y empezar las pruebas | Todos |
| Martes, tarde | Plan de pruebas con capturas y README completo | 5, con todos |
| Martes, noche | Ensayo y grabación del video | Todos |
| Miércoles, mañana | Subir el video a YouTube, pegar el enlace en el README, clonar desde cero y entregar | 5 y 1 |

## Video (unos 20 minutos, todos con cámara encendida)
| Parte | Quién | Aprox. |
|---|---|---|
| Introducción, caso y arquitectura general | 1 | 2 min |
| Jerarquía de productos: abstracta, interface, encapsulamiento, sobrecarga y sobrescritura | 1 | 3 min |
| Clientes y validaciones con String | 2 | 3 min |
| Ventas y cálculos con Math | 3 | 3 min |
| Menús, lectura segura y reportes (wrappers) | 4 | 3 min |
| Base de datos temporal con arreglos, demostración y pruebas | 5 | 5 min |
| Cierre: decisiones y conclusiones | Todos | 1 min |
