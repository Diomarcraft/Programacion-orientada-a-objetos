package Polimorfismo.Ejercicio3_Areas;

public class Circulo extends Figura {
    private final double radio;

    public Circulo(double radio) {
        this.radio = radio;
    }

    @Override
    public double calcularArea() {
        return Math.PI * radio * radio;
    }

    @Override
    public String getNombre() {
        return "Circulo";
    }
}
