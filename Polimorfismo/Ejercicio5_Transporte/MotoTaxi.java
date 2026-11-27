package Polimorfismo.Ejercicio5_Transporte;

public class MotoTaxi extends Vehiculo {
    public MotoTaxi(String placa) { super(placa); }

    @Override
    public void mover() {
        System.out.println("MotoTaxi " + placa +
                           " recorre el barrio a 40 km/h.");
    }

    // Metodo propio de MotoTaxi
    public void recogerPasajero() {
        System.out.println("MotoTaxi " + placa + ": pasajero recogido, a ponerse el casco.");
    }
}
