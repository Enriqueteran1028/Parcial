import java.time.LocalDateTime;

public class Comprobante {
    private String idTx;
    private String tipoOperacion;
    private LocalDateTime fechaHora;
    private String sucursal;
    private double valorRetiro;
    private double saldoResultante;

    public Comprobante(String idTx, String tipoOperacion, LocalDateTime fechaHora, String sucursal, double valorRetiro, double saldoResultante) {
        this.idTx = idTx;
        this.tipoOperacion = tipoOperacion;
        this.fechaHora = fechaHora;
        this.sucursal = sucursal;
        this.valorRetiro = valorRetiro;
        this.saldoResultante = saldoResultante;
    }

    public void imprimir() {
        System.out.println("\n=== COMPROBANTE ===");
        System.out.println("ID TX: " + idTx);
        System.out.println("Tipo de operación: " + tipoOperacion);
        System.out.println("Fecha y hora: " + fechaHora);
        System.out.println("Sucursal: " + sucursal);
        if (tipoOperacion.equals("Retiro")) {
            System.out.println("Valor Retiro: $" + valorRetiro);
        }
        System.out.println("Saldo resultante: $" + saldoResultante);
        System.out.println("====================\n");
    }

    public void mostrarDetalle() {
        imprimir();
    }
}
