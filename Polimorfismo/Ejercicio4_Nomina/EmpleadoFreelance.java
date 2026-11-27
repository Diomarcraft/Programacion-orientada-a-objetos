package Polimorfismo.Ejercicio4_Nomina;

public class EmpleadoFreelance extends Empleado {
    private final int proyectos;
    private final double pagoPorProyecto;

    public EmpleadoFreelance(String nombre, int proyectos, double pago) {
        super(nombre);
        this.proyectos = proyectos;
        this.pagoPorProyecto = pago;
    }

    @Override
    public double calcularSalario() {
        return proyectos * pagoPorProyecto;
    }
}
