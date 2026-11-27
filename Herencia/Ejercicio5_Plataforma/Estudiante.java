package Herencia.Ejercicio5_Plataforma;

public class Estudiante extends Usuario {
    private final int cursosInscritos;

    public Estudiante(String nombre, String correo, int cursos) {
        super(nombre, correo);
        this.cursosInscritos = cursos;
    }

    @Override
    public void iniciarSesion() {
        super.iniciarSesion(); // Saludo del padre
        System.out.println("Tienes " + cursosInscritos +
                           " cursos disponibles para estudiar.");
    }
}
