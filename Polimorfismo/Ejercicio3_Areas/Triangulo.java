package Polimorfismo.Ejercicio3_Areas;

public class Triangulo extends Figura {
    private final double base, altura;

    public Triangulo(double base, double altura) {
        this.base = base;
        this.altura = altura;
    }

    @Override
    public double calcularArea() {
        return (base * altura) / 2;
    }

    @Override
    public String getNombre() {
        return "Triangulo";
    }
}
