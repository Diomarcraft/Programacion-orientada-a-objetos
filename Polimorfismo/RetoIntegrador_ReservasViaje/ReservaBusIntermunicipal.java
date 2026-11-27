package Polimorfismo.RetoIntegrador_ReservasViaje;

public class ReservaBusIntermunicipal extends Reserva {
    private final String origen;
    private final String destino;
    private final double precioFijo;

    public ReservaBusIntermunicipal(String codigo, String cliente, String origen,
                                    String destino, double precioFijo) {
        super(codigo, cliente);
        this.origen = origen;
        this.destino = destino;
        this.precioFijo = precioFijo;
    }

    @Override
    public double calcularPrecio() {
        return precioFijo;
    }

    @Override
    public String getDescripcion() {
        return "Bus " + origen + " - " + destino;
    }
}
