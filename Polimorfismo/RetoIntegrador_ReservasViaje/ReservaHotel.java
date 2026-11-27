package Polimorfismo.RetoIntegrador_ReservasViaje;

public class ReservaHotel extends Reserva {
    private final String hotel;
    private final int noches;
    private final double precioPorNoche;

    public ReservaHotel(String codigo, String cliente, String hotel,
                        int noches, double precioPorNoche) {
        super(codigo, cliente);
        this.hotel = hotel;
        this.noches = noches;
        this.precioPorNoche = precioPorNoche;
    }

    @Override
    public double calcularPrecio() {
        return noches * precioPorNoche;
    }

    @Override
    public String getDescripcion() {
        return "Hotel " + hotel + " (" + noches + " noches)";
    }
}
