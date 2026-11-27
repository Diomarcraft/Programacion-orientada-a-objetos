package Polimorfismo.Ejercicio3_Areas;

public class Cuadrado extends Figura {
    private final double lado;

    public Cuadrado(double lado) {
        this.lado = lado;
    }

    @Override
    public double calcularArea() {
        return lado * lado;
    }

    @Override
    public String getNombre() {
        return "Cuadrado";
    }
}
