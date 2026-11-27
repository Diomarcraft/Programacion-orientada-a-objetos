package Polimorfismo.Ejercicio4_Nomina;

public class EmpleadoTiempoCompleto extends Empleado {
    private final double salarioMensual;

    public EmpleadoTiempoCompleto(String nombre, double salario) {
        super(nombre);
        this.salarioMensual = salario;
    }

    @Override
    public double calcularSalario() {
        return salarioMensual;
    }
}
