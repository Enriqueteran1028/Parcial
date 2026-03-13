import java.time.LocalDateTime;
import java.util.UUID;

public class Operacion {
    private String tipoOperacion;
    private double monto;
    private LocalDateTime fechaHoraOperacion;

    public Operacion(String tipoOperacion, double monto, LocalDateTime fechaHoraOperacion) {
        this.tipoOperacion = tipoOperacion;
        this.monto = monto;
        this.fechaHoraOperacion = fechaHoraOperacion;
    }

    public Comprobante generarComprobante(String idCajero, String sucursal, double saldoResultante) {
        String idTx = UUID.randomUUID().toString();
        return new Comprobante(idTx, tipoOperacion, fechaHoraOperacion, sucursal, monto, saldoResultante);
    }

    public String getTipoOperacion() {
        return tipoOperacion;
    }

    public double getMonto() {
        return monto;
    }

    public LocalDateTime getFechaHoraOperacion() {
        return fechaHoraOperacion;
    }
}
