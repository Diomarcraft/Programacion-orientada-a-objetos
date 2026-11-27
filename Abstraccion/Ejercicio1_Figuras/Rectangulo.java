package Abstraccion.Ejercicio1_Figuras;

public class Rectangulo extends Figura {
    private final double ancho;
    private final double alto;

    public Rectangulo(double ancho, double alto) {
        super("Rectangulo");
        this.ancho = ancho;
        this.alto = alto;
    }

    @Override
    public double calcularArea() {
        return ancho * alto;
    }
}
