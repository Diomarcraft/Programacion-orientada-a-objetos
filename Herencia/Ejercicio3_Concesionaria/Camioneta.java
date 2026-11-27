package Herencia.Ejercicio3_Concesionaria;

// RETO: tercera clase hija
public class Camioneta extends Vehiculo {
    private final double capacidadCarga; // en kg

    public Camioneta(String marca, String modelo, double precio, double capacidadCarga) {
        super(marca, modelo, precio);
        this.capacidadCarga = capacidadCarga;
    }

    @Override
    public void describir() {
        super.describir();
        System.out.println("Tipo: Camioneta - " + String.format("%,.0f", capacidadCarga) + " kg de carga");
    }
}
