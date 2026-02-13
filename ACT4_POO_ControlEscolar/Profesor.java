// Clase Profesor
// RELACIÓN: Agregación (el profesor puede existir sin materia)

public class Profesor {

    private String nombre;
    private String numeroNomina;
    private double sueldoPorHora;
    private Materia materia;

    // Constructor por defecto
    public Profesor() {
        this.nombre = "";
        this.numeroNomina = "";
        this.sueldoPorHora = 0;
        this.materia = null;
    }

    // Constructor con parámetros
    public Profesor(String nombre, String numeroNomina, double sueldoPorHora) {
        this.nombre = nombre;
        this.numeroNomina = numeroNomina;
        this.sueldoPorHora = sueldoPorHora;
        this.materia = null;
    }

    // Constructor de copia
    public Profesor(Profesor otro) {
        this.nombre = otro.nombre;
        this.numeroNomina = otro.numeroNomina;
        this.sueldoPorHora = otro.sueldoPorHora;
        this.materia = otro.materia;
    }

    // Asignar materia
    public void asignarMateria(Materia materia) {
        this.materia = materia;
    }

    // Calcular sueldo semanal
    public double calcularSueldoSemanal() {
        if (materia == null) {
            return 0;
        }
        return sueldoPorHora * materia.getHorasSemanales();
    }

    @Override
    public String toString() {
        String infoMateria = (materia != null) ? materia.getNombre() : "Sin materia asignada";

        return "\n ~ :D INFORMACIÓN DEL PROFESOR :D ~" +
               "\nNombre: " + nombre +
               "\nNúmero de nómina: " + numeroNomina +
               "\nSueldo por hora: $" + sueldoPorHora +
               "\nMateria que imparte: " + infoMateria +
               "\nSueldo semanal calculado: $" + calcularSueldoSemanal();
    }
}
