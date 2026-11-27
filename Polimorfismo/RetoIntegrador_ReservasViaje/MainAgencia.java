package Polimorfismo.RetoIntegrador_ReservasViaje;

public class MainAgencia {
    public static void main(String[] args) {
        // Carrito con reservas de tipos mezclados
        Reserva[] carrito = {
            new ReservaVuelo("R-001", "Laura Pena", "Bogota", 400, false),
            new ReservaHotel("R-002", "Laura Pena", "Casa Blanca", 3, 180000),
            new ReservaBusIntermunicipal("R-003", "Andres Gil", "Cucuta", "Bucaramanga", 60000),
            new ReservaVuelo("R-004", "Andres Gil", "Miami", 2500, true),
            new ReservaHotel("R-005", "Paola Ruiz", "Tonchala", 2, 250000),
            new ReservaBusIntermunicipal("R-006", "Paola Ruiz", "Cucuta", "Pamplona", 25000)
        };

        double total = 0;
        System.out.println("=== CARRITO AGENCIA DE VIAJES CUCUTA ===");
        for (Reserva r : carrito) {
            double precio = r.calcularPrecio();
            System.out.println(r.getCodigo() + " | " + r.getCliente() + " | "
                               + r.getDescripcion() + " -> $" + precio);

            // instanceof + casting para el metodo propio de ReservaVuelo
            if (r instanceof ReservaVuelo) {
                ReservaVuelo vuelo = (ReservaVuelo) r;
                if (vuelo.esInternacional()) {
                    System.out.println("   Tipo de vuelo: INTERNACIONAL");
                } else {
                    System.out.println("   Tipo de vuelo: NACIONAL");
                }
            }
            total += precio;
        }

        System.out.println("TOTAL DEL CARRITO: $" + total);
    }
}
