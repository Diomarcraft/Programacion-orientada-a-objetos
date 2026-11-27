package Abstraccion.Ejercicio2_Nomina;

public class EmpleadoPorHoras extends Empleado {
    private final int horasTrabajadas;
    private final double tarifaPorHora;

    public EmpleadoPorHoras(String nombre, String documento, int horasTrabajadas,
                            double tarifaPorHora) {
        super(nombre, documento);
        this.horasTrabajadas = horasTrabajadas;
        this.tarifaPorHora = tarifaPorHora;
    }

    @Override
    public double calcularPago() {
        return horasTrabajadas * tarifaPorHora;
    }
}
