package pe.edu.isil.util;

// Validaciones y transformaciones de texto con la clase nativa String (continuación de la PA2).
public class ProValidacion {

    // Revisa carácter por carácter que todos sean dígitos.
    // Si el texto es null o vacío, devuelve false (no hay nada que validar).
    public static boolean soloNumeros(String texto) {
        if (texto == null || texto.length() == 0) {
            return false;
        }
        for (int i = 0; i < texto.length(); i++) {
            char c = texto.charAt(i);
            if (c < '0' || c > '9') {
                return false;
            }
        }
        return true;
    }

    // Entero válido para leer desde consola: solo dígitos y hasta 9 (así Integer.parseInt nunca falla)
    public static boolean esEnteroValido(String texto) {
        if (texto == null) {
            return false;
        }
        String limpio = texto.trim();
        return soloNumeros(limpio) && limpio.length() <= 9;
    }

    // Decimal válido: dígitos con un solo punto (también se acepta la coma, que se cambia por punto)
    public static boolean esDecimalValido(String texto) {
        if (texto == null) {
            return false;
        }
        String limpio = texto.trim().replace(',', '.');
        if (limpio.length() == 0 || limpio.length() > 12) {
            return false;
        }
        int puntos = 0;
        for (int i = 0; i < limpio.length(); i++) {
            char c = limpio.charAt(i);
            if (c == '.') {
                puntos++;
            } else if (c < '0' || c > '9') {
                return false;
            }
        }
        return puntos <= 1 && limpio.charAt(0) != '.' && limpio.charAt(limpio.length() - 1) != '.';
    }

    // El RUC debe tener exactamente 11 dígitos numéricos
    public static boolean esRucValido(String ruc) {
        if (ruc == null) {
            return false;
        }
        String rucLimpio = ruc.trim();
        return rucLimpio.length() == 11 && soloNumeros(rucLimpio);
    }

    // El teléfono debe tener 9 dígitos numéricos y empezar con 9 (celular)
    public static boolean esTelefonoValido(String telefono) {
        if (telefono == null) {
            return false;
        }
        String telefonoLimpio = telefono.trim();
        return telefonoLimpio.length() == 9
                && soloNumeros(telefonoLimpio)
                && telefonoLimpio.startsWith("9");
    }

    // Valida el formato del correo sin exigir una terminación específica (.com, .com.pe, .pe...)
    public static boolean esCorreoValido(String correo) {
        if (correo == null) {
            return false;
        }
        String correoLimpio = correo.trim();
        if (correoLimpio.length() == 0 || correoLimpio.contains(" ")) {
            return false;
        }
        int posArroba = correoLimpio.indexOf("@");
        int ultimoPunto = correoLimpio.lastIndexOf(".");

        // Debe haber exactamente un @ y no puede estar al inicio
        if (posArroba < 1 || posArroba != correoLimpio.lastIndexOf("@")) {
            return false;
        }
        // Debe haber un punto después del @, con al menos un carácter entre ambos,
        // y el punto no puede ser el último carácter
        return ultimoPunto > posArroba + 1 && ultimoPunto < correoLimpio.length() - 1;
    }

    // La razón social debe tener al menos 3 caracteres (sin contar espacios de los bordes)
    public static boolean esRazonSocialValida(String razonSocial) {
        if (razonSocial == null) {
            return false;
        }
        return razonSocial.trim().length() >= 3;
    }

    // El código de producto tiene de 3 a 10 caracteres y solo letras o dígitos (Character de la S12)
    public static boolean esCodigoProductoValido(String codigo) {
        if (codigo == null) {
            return false;
        }
        String limpio = codigo.trim();
        if (limpio.length() < 3 || limpio.length() > 10) {
            return false;
        }
        for (int i = 0; i < limpio.length(); i++) {
            if (!Character.isLetterOrDigit(limpio.charAt(i))) {
                return false;
            }
        }
        return true;
    }

    // Deja la razón social en mayúsculas, sin espacios en los bordes y sin espacios dobles
    public static String formatearRazonSocial(String razonSocial) {
        if (razonSocial == null) {
            return "";
        }
        String resultado = razonSocial.trim().toUpperCase();
        while (resultado.contains("  ")) {
            resultado = resultado.replace("  ", " ");
        }
        return resultado;
    }
}
