package Polimorfismo.RetoIntegrador_ReservasViaje;

public class Reserva {
    private final String codigo;
    private final String cliente;

    public Reserva(String codigo, String cliente) {
        this.codigo = codigo;
        this.cliente = cliente;
    }

    public double calcularPrecio() {
        return 0;
    }

    public String getDescripcion() {
        return "Reserva generica";
    }

    public String getCodigo() { return codigo; }
    public String getCliente() { return cliente; }
}
