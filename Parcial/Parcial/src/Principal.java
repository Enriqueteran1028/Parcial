public class Principal {
    public static void main(String[] args) {
        // Datos fijos del cliente para examen
        Cuenta cuenta = new Cuenta("98765", 435000, "Ahorros");
        Seguridad seguridad = new Seguridad("1234");
        Cliente cliente = new Cliente("001", "Juan Pérez", "100200300", cuenta, seguridad);

        Cajero cajero = new Cajero("C001", "Sucursal Centro");

        // Iniciar sesión
        cajero.iniciarSesion(cliente);
    }
}
