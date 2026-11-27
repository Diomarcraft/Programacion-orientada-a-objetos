package Herencia.Ejercicio5_Plataforma;

public class Instructor extends Usuario {
    private final String especialidad;

    public Instructor(String nombre, String correo, String especialidad) {
        super(nombre, correo);
        this.especialidad = especialidad;
    }

    @Override
    public void iniciarSesion() {
        super.iniciarSesion();
        System.out.println("Panel del instructor de " + especialidad +
                           " listo. Revisa tus estudiantes.");
    }
}
