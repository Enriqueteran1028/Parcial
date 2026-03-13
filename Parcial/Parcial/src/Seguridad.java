public class Seguridad {
    private String clave;

    public Seguridad(String clave) {
        this.clave = clave;
    }

    public boolean validarClave(String claveIngresada) {
        return this.clave.equals(claveIngresada);
    }

    public void cambiarClave(String nuevaClave) {
        if (nuevaClave != null && nuevaClave.length() == 4 && nuevaClave.matches("\\d+")) {
            this.clave = nuevaClave;
        } else {
            System.out.println("Error: La clave debe ser numérica y de 4 dígitos.");
        }
    }
}

