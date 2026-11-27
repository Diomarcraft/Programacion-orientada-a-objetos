package Polimorfismo.Ejercicio3_Areas;

public class MainAreas {
    public static void main(String[] args) {
        Figura[] figuras = {
            new Cuadrado(4),
            new Circulo(3),
            new Triangulo(5, 6),
            new Rectangulo(3, 7),   // Reto: rectangulos sin tocar el bucle
            new Rectangulo(10, 2.5)
        };

        double areaTotal = 0;
        for (Figura f : figuras) {
            double area = f.calcularArea();
            System.out.println("Area parcial: " + area);
            areaTotal += area;
        }

        System.out.println("AREA TOTAL: " + areaTotal);

        // Reto extra
        Figura mayor = encontrarMayorArea(figuras);
        System.out.println("Figura con mayor area: " + mayor.getNombre()
                           + " (" + mayor.calcularArea() + ")");
    }

    public static Figura encontrarMayorArea(Figura[] figuras) {
        Figura mayor = figuras[0];
        for (Figura f : figuras) {
            if (f.calcularArea() > mayor.calcularArea()) {
                mayor = f;
            }
        }
        return mayor;
    }
}
