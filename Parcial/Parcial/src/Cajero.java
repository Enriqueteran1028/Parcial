import java.util.Scanner;
import java.time.LocalDateTime;

public class Cajero {
    private String idCajero;
    private String ubicacion;
    private int retirosHoy;

    public Cajero(String idCajero, String ubicacion) {
        this.idCajero = idCajero;
        this.ubicacion = ubicacion;
        this.retirosHoy = 0;
    }

    public void iniciarSesion(Cliente cliente) {
        Scanner sc = new Scanner(System.in);
        int intentos = 0;

        System.out.println("Bienvenido al Banco Popular");
        System.out.print("Ingrese su número de identificación: ");
        String idIngresado = sc.next();

        while (true) {
            System.out.print("Ingrese su clave de 4 dígitos: ");
            String claveIngresada = sc.next();

            if (cliente.validarClave(claveIngresada)) {
                mostrarMenu(cliente);
                break;
            } else {
                intentos++;
                System.out.println("Clave incorrecta. Intento " + intentos + " de 3.");
                if (intentos >= 3) {
                    System.out.println("Demasiados intentos fallidos. Bloqueado por 30 segundos...");
                    try {
                        Thread.sleep(30000); // pausa de 30 segundos
                    } catch (InterruptedException e) {
                        e.printStackTrace();
                    }
                    intentos = 0; // reinicia contador
                }
            }
        }
    }

    private void mostrarMenu(Cliente cliente) {
        Scanner sc = new Scanner(System.in);
        boolean activo = true;

        while (activo) {
            System.out.println("-------------------------");
            System.out.println("\n|=== MENÚ PRINCIPAL ===|");
            System.out.println(" | 1. Retiro              |");
            System.out.println(" | 2. Consulta de saldo   |");
            System.out.println(" | 3. Cambio de clave     |");
            System.out.println(" | 4. Cancelar / Salir    |");
            System.out.print(" | Seleccione una opción  | ");
            int opcion = sc.nextInt();

            switch (opcion) {
                case 1:
                    realizarRetiro(cliente);
                    break;
                case 2:
                    consultarSaldo(cliente);
                    activo = false; // salir del menú
                    break;
                case 3:
                    if (cambiarClave(cliente)) {
                        activo = false;
                        iniciarSesion(cliente); // reinicia sesión con nueva clave
                    }
                    break;
                case 4:
                    activo = false;
                    System.out.println("Sesión cerrada. Volviendo al inicio...");
                    iniciarSesion(cliente); // vuelve al inicio
                    break;
                default:
                    System.out.println("Opción inválida.");
            }
        }
    }

    private void realizarRetiro(Cliente cliente) {
        Scanner sc = new Scanner(System.in);
        if (retirosHoy >= 3) {
            System.out.println("Error: Máximo de 3 retiros por día alcanzado.");
            return;
        }

        try {
            System.out.print("Ingrese monto a retirar: ");
            double monto = sc.nextDouble();

            System.out.print("¿Desea cancelar la operación? (s/n): ");
            String cancelar = sc.next();
            if (cancelar.equalsIgnoreCase("s")) {
                System.out.println("Transacción cancelada.");
                return;
            }

            if (cliente.getCuenta().retirar(monto)) {
                retirosHoy++;
                Operacion op = new Operacion("Retiro", monto, LocalDateTime.now());
                registrarOperacion(op);
                Comprobante comprobante = op.generarComprobante(idCajero, ubicacion, cliente.getCuenta().consultarSaldo());
                comprobante.imprimir();
            } else {
                System.out.println("Error: Monto inválido o saldo insuficiente.");
            }
        } catch (Exception e) {
            System.out.println("Error: Entrada inválida.");
        }
    }

    private void consultarSaldo(Cliente cliente) {
        double saldo = cliente.getCuenta().consultarSaldo();
        System.out.println("Su saldo actual es: $" + saldo);

        Operacion op = new Operacion("Consulta", 0, LocalDateTime.now());
        registrarOperacion(op);

        Comprobante comprobante = op.generarComprobante(idCajero, ubicacion, saldo);
        comprobante.imprimir();

        // Después de mostrar el comprobante, volver al inicio
        System.out.println("Volviendo al inicio...");
        iniciarSesion(cliente);
    }

    private boolean cambiarClave(Cliente cliente) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Ingrese nueva clave de 4 dígitos: ");
        String nuevaClave = sc.next();
        cliente.getSeguridad().cambiarClave(nuevaClave);

        System.out.println("La clave ha sido cambiada. Debe iniciar sesión nuevamente.");
        return true;
    }

    private void registrarOperacion(Operacion op) {
        System.out.println("Operación registrada: " + op.getTipoOperacion() + " - " + op.getFechaHoraOperacion());
    }
}
