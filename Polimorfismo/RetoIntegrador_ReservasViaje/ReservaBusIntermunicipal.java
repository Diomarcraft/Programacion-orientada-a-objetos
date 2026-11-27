public class ReservaBusIntermunicipal extends Reserva {
    private String origen;
    private String destino;
    private double precioFijo;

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
