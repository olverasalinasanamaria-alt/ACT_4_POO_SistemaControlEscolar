// Clase Alumno
// RELACIÓN: Agregación (un alumno tiene un curso)

public class Alumno {

    private String matricula;
    private String nombre;
    private int edad;
    private Curso curso;

    // Constructor por defecto
    public Alumno() {
        this.matricula = "";
        this.nombre = "";
        this.edad = 0;
        this.curso = null;
    }

    // Constructor con parámetros
    public Alumno(String matricula, String nombre, int edad, Curso curso) {
        this.matricula = matricula;
        this.nombre = nombre;
        this.edad = edad;
        this.curso = curso;
    }

    // Constructor de copia
    public Alumno(Alumno otro) {
        this.matricula = otro.matricula;
        this.nombre = otro.nombre;
        this.edad = otro.edad;
        this.curso = otro.curso;
    }

    @Override
    public String toString() {
        return "\n ~ :D INFORMACIÓN DEL ALUMNO :D ~" +
               "\nNombre: " + nombre +
               "\nMatrícula: " + matricula +
               "\nEdad: " + edad +
               "\nCurso inscrito: " + (curso != null ? curso.getNombre() : "Sin curso");
    }
}
