package Herencia.Ejercicio4_Figuras;

// RETO: tercera clase hija
public class Triangulo extends Figura {
    private final double base;
    private final double altura;

    public Triangulo(String color, double base, double altura) {
        super(color);
        this.base = base;
        this.altura = altura;
    }

    @Override
    public double calcularArea() {
        return (base * altura) / 2;
    }
}
