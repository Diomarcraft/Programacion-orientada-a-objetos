package Herencia.Ejercicio4_Figuras;

public class Rectangulo extends Figura {
    private final double ancho;
    private final double alto;

    public Rectangulo(String color, double ancho, double alto) {
        super(color);
        this.ancho = ancho;
        this.alto = alto;
    }

    @Override
    public double calcularArea() {
        return ancho * alto;
    }
}
