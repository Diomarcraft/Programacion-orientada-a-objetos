package Polimorfismo.Ejercicio3_Areas;

public class Rectangulo extends Figura {
    private final double ancho, alto;

    public Rectangulo(double ancho, double alto) {
        this.ancho = ancho;
        this.alto = alto;
    }

    @Override
    public double calcularArea() {
        return ancho * alto;
    }

    @Override
    public String getNombre() {
        return "Rectangulo";
    }
}
