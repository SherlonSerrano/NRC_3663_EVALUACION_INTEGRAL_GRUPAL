# Plan de pruebas

Cada prueba se ejecutó con los datos iniciales (20 productos, 4 clientes, 0 ventas). Completar la columna **Obtenido** y guardar una captura en `evidencias/`
con el nombre del número de prueba (por ejemplo `P03.png`).

Datos de ejemplo útiles: RUC `20123456789` (TECNO PERÚ SAC), `10456789012` (JUAN PÉREZ SOTO).

## A. Productos (menú 1)
| N.º | Prueba | Entrada | Resultado esperado | Obtenido |
|---|---|---|---|---|
| P01 | Listar todos | Opción 1 | Aparecen P001 a P020 con su tipo, precio, stock y garantía | |
| P02 | Listar por tipo | Opción 2 con 1, 2 y 3 | Laptop: 5, Procesador: 5, Accesorio: 10 productos | |
| P03 | Tipo inválido | Opción 2 con 9 | "Tipo de producto no válido." | |
| P04 | Buscar por código | `p001` (minúscula) | Encuentra la Laptop Lenovo IdeaPad | |
| P05 | Buscar inexistente | `P999` | "No se encontró ningún producto con ese código." | |
| P06 | Rango de precio | Mín `500`, máx `800` | 5 productos (P006, P007, P008, P011, P015) | |
| P07 | Rango invertido | Mín `900`, máx `100` | "El precio mínimo no puede ser mayor que el máximo." | |
| P08 | Registrar laptop | Tipo 1, `P021`, `Laptop Test`, `1000,50`, stock `0`, RAM `8`, `Intel i3` | "¡Producto registrado con éxito!" (acepta la coma decimal) | |
| P09 | Código repetido | Registrar `P001` | "Error: Ya existe un producto con ese código." | |
| P10 | Código inválido | Registrar `LP-1` | "El código debe tener de 3 a 10 caracteres, solo letras o dígitos." | |
| P11 | Datos inválidos al registrar | Precio `abc`, luego `0`; stock `-3`, luego `x` | Cada dato se vuelve a pedir con su mensaje de error; el programa no se cierra | |
| P12 | Registrar procesador y accesorio | Tipos 2 y 3 con datos válidos | Registro exitoso en ambos | |
| P13 | Actualizar stock | `P010`, nuevo stock `50` | "¡Stock actualizado con éxito!" | |
| P14 | Actualizar inexistente | `P999` | "No se encontró ningún producto con ese código." | |
| P15 | Eliminar sin stock | Opción 8 (con P021 en stock 0) | "Productos eliminados con stock 0: 1"; repetir da 0 | |
| P16 | Eliminar por código | `P020`; repetir `P020` | Primero "eliminado con éxito"; luego "No se encontró..." | |
| P17 | Volver a registrar un código eliminado | Registrar `P021` otra vez | Se registra (prueba que colección y base quedaron sincronizadas) | |
| P18 | Ordenar por precio | Opción 9 | Lista de menor a mayor precio; el primero es SSD NVMe 512GB (S/ 410.00) | |
| P19 | Descuento 10 % | Opción 10 con `10` | "Descuento aplicado a 15 de 15 productos descontables" y "Los procesadores no admiten descuento" | |
| P20 | Descuento 15 % | Opción 10 con `15` | Aplicado a 5 de 15 (solo laptops) y aviso de los máximos | |
| P21 | Descuento 25 % | Opción 10 con `25` | Aplicado a 0 de 15 | |
| P22 | Descuento acumulado | P19 y luego P20, y buscar `P001` | Precio de P001: S/ 1912.42 (2499.90 × 0.90 × 0.85) | |

## B. Clientes (menú 2)
| N.º | Prueba | Entrada | Resultado esperado | Obtenido |
|---|---|---|---|---|
| C01 | RUC inválido | `123` | "El RUC debe tener 11 dígitos numéricos." | |
| C02 | Razón social corta | `Ab` | "La razón social debe tener al menos 3 caracteres." | |
| C03 | Teléfono inválido | `812345678` | "El teléfono debe tener 9 dígitos numéricos y empezar con 9." | |
| C04 | Correo inválido | `correo-malo` | "El correo no tiene un formato válido..." | |
| C05 | Registro válido | RUC `20111222333`, `  mi   empresa   sac  `, `912345678`, correo vacío | "¡Cliente registrado con éxito!"; queda como `MI EMPRESA SAC` | |
| C06 | RUC repetido | Mismo RUC otra vez | "Error: Ya existe un cliente con ese RUC." | |
| C07 | Listar | Opción 2 | 5 clientes | |
| C08 | Buscar | `20123456789`; luego `99999999999` | Encuentra TECNO PERÚ SAC; luego "No se encontró ningún cliente con ese RUC." | |
| C09 | Ordenar por razón social | Opción 4 | COMERCIAL LIMA NORTE, JUAN PÉREZ, MI EMPRESA, SERVICIOS ANDINOS, TECNO PERÚ | |
| C10 | Eliminar | `20111222333`; repetir | "¡Cliente eliminado con éxito!"; luego "No se encontró..." | |

## C. Ventas (menú 3)
| N.º | Prueba | Entrada | Resultado esperado | Obtenido |
|---|---|---|---|---|
| V01 | Cliente no registrado | RUC `99999999999` | "Cliente no registrado. Regístrelo primero en el menú de Clientes." | |
| V02 | Producto inexistente | Código `ZZZ` | "No se encontró ningún producto con ese código." | |
| V03 | Stock insuficiente | `P010` con cantidad `2` (stock 1) | "Stock insuficiente (disponible: 1, ya en la venta: 0)." | |
| V04 | Venta con 10 unidades | Cliente `20123456789`; `P006` ×3 y otra vez ×2 (se unen en 5); `P011` ×5 | Subtotal S/ 5360.00; descuento 15 % S/ 804.00; base S/ 4556.00; IGV S/ 820.08; **total S/ 5376.08**. `P006` aparece en una sola línea de 5 unidades | |
| V05 | Venta cancelada | Armar una venta y responder `N` al confirmar | "Venta cancelada." y el stock no cambia | |
| V06 | Venta con 20 unidades | Cliente `10456789012`; `P007` ×20 | Subtotal S/ 15980.00; descuento 15 % S/ 2397.00; base S/ 13583.00; IGV S/ 2444.94; **total S/ 16027.94** | |
| V07 | Venta sin descuento | `P010` ×1 | Descuento 0 %; IGV S/ 310.95; **total S/ 2038.45** | |
| V08 | Historial | Opción 2 | 3 ventas con número, cliente, subtotal, descuento, base, IGV y total | |
| V09 | Ordenadas por total | Opción 4 | S/ 16027.94, S/ 5376.08, S/ 2038.45 | |
| V10 | Mayor monto | Opción 5 | La venta de S/ 16027.94 (JUAN PÉREZ SOTO) | |
| V11 | Ventas de un cliente | `20123456789` | 2 ventas | |
| V12 | Total vendido | Opción 7 | 3 ventas; **S/ 23442.47** | |
| V13 | Ver comprobante | Número de una venta (por ejemplo el de V04) | Se muestra su comprobante completo | |
| V14 | Comprobante inexistente | `V-0000` | "No se encontró ninguna venta con ese número." | |
| V15 | Stock tras las ventas | Buscar `P006`, `P007`, `P010` | Stock 15, 0 y 0 (V04, V06 y V07 lo descontaron) | |

## D. Reportes (menú 4, con datos iniciales)
| N.º | Prueba | Resultado esperado | Obtenido |
|---|---|---|---|
| R01 | Más caro y más barato | Más caro: RTX 4090 (S/ 7299.00); más barato: SSD NVMe 512GB (S/ 410.00) | |
| R02 | Cantidad por tipo | Laptop 5, Procesador 5, Accesorio 10 | |
| R03 | Valor total del inventario | S/ 477596.00 | |
| R04 | Estadísticas de stock | 20 productos; 308 unidades; mayor stock 35; menor stock 1; promedio 15.4 | |
| R05 | Iniciales de los productos | 4 letras distintas: [I, L, R, S] | |

## E. Menús y estados vacíos
| N.º | Prueba | Entrada | Resultado esperado | Obtenido |
|---|---|---|---|---|
| M01 | Letras o signos en un menú | `abc`, `-1` | "Ingrese un número entero válido..." y vuelve a preguntar; no se cierra | |
| M02 | Opción fuera de rango | `99` | "Opción no válida. Intente nuevamente." | |
| M03 | Dato obligatorio vacío | Enter sin escribir en "Código a eliminar" | "El dato no puede estar vacío." y vuelve a preguntar | |
| M04 | Sin ventas | Opciones 2, 4, 5 y 7 del menú Ventas sin haber vendido | Opciones 2 y 4: "No hay ventas registradas."; opción 5: "Aún no se han registrado ventas."; opción 7: total S/ 0.00 | |
| M05 | Sin clientes | Eliminar los 4 clientes y listar | "No hay clientes registrados." | |
| M06 | Sin productos | Eliminar los 20 productos; listar y abrir los reportes | "El inventario está vacío."; los reportes 1, 4 y 5 avisan "No hay productos para analizar."; cantidad por tipo muestra 0 y el valor total S/ 0.00 | |
| M07 | Salir | Opción 0 en el menú principal | "Saliendo del sistema Computec... ¡Hasta luego!" | |

## Limitaciones conocidas
- Los datos viven solo en memoria: al cerrar el programa se pierden (la base de datos es temporal, por indicación del profesor).
- La capacidad de las tablas de arreglos es fija: 200 productos, 100 clientes y 100 ventas.
- El descuento general es acumulativo: aplicarlo dos veces reduce dos veces el precio.
