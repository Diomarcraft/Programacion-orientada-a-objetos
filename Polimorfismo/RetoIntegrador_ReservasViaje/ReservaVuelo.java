package Polimorfismo.RetoIntegrador_ReservasViaje;

public class ReservaVuelo extends Reserva {
    private static final double PRECIO_POR_KM = 500;
    private static final double TARIFA_BASE = 150000;

    private final boolean internacional;
    private final double distanciaKm;
    private final String destino;

    public ReservaVuelo(String codigo, String cliente, String destino,
                        double distanciaKm, boolean internacional) {
        super(codigo, cliente);
        this.destino = destino;
        this.distanciaKm = distanciaKm;
        this.internacional = internacional;
    }

    @Override
    public double calcularPrecio() {
        return distanciaKm * PRECIO_POR_KM + TARIFA_BASE;
    }

    @Override
    public String getDescripcion() {
        return "Vuelo a " + destino + " (" + distanciaKm + " km)";
    }

    // Metodo propio de ReservaVuelo
    public boolean esInternacional() {
        return internacional;
    }
}
