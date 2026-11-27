package Abstraccion.Ejercicio1_Figuras;

public class Circulo extends Figura {
    private final double radio;

    public Circulo(double radio) {
        super("Circulo");
        this.radio = radio;
    }

    @Override
    public double calcularArea() {
        return Math.PI * radio * radio;
    }
}
