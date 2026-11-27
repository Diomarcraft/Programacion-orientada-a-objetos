package Abstraccion.Ejercicio4_MediosPago;

public class TarjetaCredito extends MedioPago {
    private final String numeroTarjeta;

    public TarjetaCredito(double monto, String numeroTarjeta) {
        super(monto);
        this.numeroTarjeta = numeroTarjeta;
    }

    @Override
    public void procesarPago() {
        System.out.println("Validando tarjeta " + numeroTarjeta + "...");
        System.out.println("Cobrando $" + monto + " a la tarjeta.");
        System.out.println("Pago aprobado.");
    }
}
