package pe.edu.isil.util;

import java.util.Scanner;

// Lectura segura desde consola: todo se lee como texto y se valida antes de convertir,
// así escribir letras donde se espera un número no cierra el programa.
public class Consola {

    private Scanner scanner = new Scanner(System.in);

    // Pide un texto obligatorio (no acepta vacío)
    public String leerTexto(String mensaje) {
        String texto;
        do {
            System.out.print(mensaje);
            texto = scanner.nextLine().trim();
            if (texto.length() == 0) {
                System.out.println("El dato no puede estar vacío.");
            }
        } while (texto.length() == 0);
        return texto;
    }

    // Pide un texto que puede quedar vacío (por ejemplo, el correo)
    public String leerTextoOpcional(String mensaje) {
        System.out.print(mensaje);
        return scanner.nextLine().trim();
    }

    // Pide un entero (0 o mayor). Repite hasta que el dato sea válido.
    public int leerEntero(String mensaje) {
        String texto;
        do {
            System.out.print(mensaje);
            texto = scanner.nextLine().trim();
            if (!ProValidacion.esEnteroValido(texto)) {
                System.out.println("Ingrese un número entero válido (solo dígitos, sin signo).");
            }
        } while (!ProValidacion.esEnteroValido(texto));
        return Integer.parseInt(texto);
    }

    // Pide un entero mayor que cero
    public int leerEnteroPositivo(String mensaje) {
        int valor = leerEntero(mensaje);
        while (valor <= 0) {
            System.out.println("El valor debe ser mayor que cero.");
            valor = leerEntero(mensaje);
        }
        return valor;
    }

    // Pide un decimal mayor que cero (acepta punto o coma)
    public double leerDecimalPositivo(String mensaje) {
        String texto;
        double valor = 0;
        boolean valido = false;
        while (!valido) {
            System.out.print(mensaje);
            texto = scanner.nextLine().trim();
            if (!ProValidacion.esDecimalValido(texto)) {
                System.out.println("Ingrese un número válido (por ejemplo 59.90).");
            } else {
                valor = Double.parseDouble(texto.replace(',', '.'));
                if (valor <= 0) {
                    System.out.println("El valor debe ser mayor que cero.");
                } else {
                    valido = true;
                }
            }
        }
        return valor;
    }

    // Pide un decimal de 0 o más (para rangos de precio y porcentajes)
    public double leerDecimal(String mensaje) {
        String texto;
        do {
            System.out.print(mensaje);
            texto = scanner.nextLine().trim();
            if (!ProValidacion.esDecimalValido(texto)) {
                System.out.println("Ingrese un número válido (por ejemplo 59.90).");
            }
        } while (!ProValidacion.esDecimalValido(texto));
        return Double.parseDouble(texto.replace(',', '.'));
    }

    // Pregunta S/N y devuelve true si la respuesta es sí
    public boolean confirmar(String mensaje) {
        String respuesta;
        do {
            System.out.print(mensaje + " (S/N): ");
            respuesta = scanner.nextLine().trim();
            if (!respuesta.equalsIgnoreCase("S") && !respuesta.equalsIgnoreCase("N")) {
                System.out.println("Responda S o N.");
            }
        } while (!respuesta.equalsIgnoreCase("S") && !respuesta.equalsIgnoreCase("N"));
        return respuesta.equalsIgnoreCase("S");
    }

    public void cerrar() {
        scanner.close();
    }
}
