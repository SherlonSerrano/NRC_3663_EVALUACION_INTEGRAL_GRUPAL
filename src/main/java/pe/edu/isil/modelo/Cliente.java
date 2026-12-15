package pe.edu.isil.modelo;

// Cliente de la tienda. Los datos son private; solo teléfono y correo se pueden modificar.
// Implementa Comparable para ordenar los clientes por razón social.
public class Cliente implements Comparable<Cliente> {

    private String ruc;
    private String razonSocial;
    private String telefono;
    private String correo;

    public Cliente(String ruc, String razonSocial, String telefono, String correo) {
        this.ruc = ruc;
        this.razonSocial = razonSocial;
        this.telefono = telefono;
        this.correo = correo;
    }

    public String getRuc() {
        return ruc;
    }

    public String getRazonSocial() {
        return razonSocial;
    }

    public String getTelefono() {
        return telefono;
    }

    public String getCorreo() {
        return correo;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }

    // Dos clientes son iguales si tienen el mismo RUC (necesario para el HashSet)
    @Override
    public boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof Cliente) {
            Cliente otro = (Cliente) obj;
            return this.ruc.equals(otro.ruc);
        } else {
            return false;
        }
    }

    @Override
    public int hashCode() {
        return this.ruc.hashCode();
    }

    // Orden natural: alfabético por razón social, sin distinguir mayúsculas
    @Override
    public int compareTo(Cliente otro) {
        return this.razonSocial.compareToIgnoreCase(otro.razonSocial);
    }

    @Override
    public String toString() {
        String correoMostrado = correo;
        if (correo.length() == 0) {
            correoMostrado = "-";
        }
        return ruc + " | " + razonSocial + " | Tel: " + telefono + " | Correo: " + correoMostrado;
    }
}
