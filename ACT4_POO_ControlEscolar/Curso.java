// Clase Curso
// Representa un curso compuesto por exactamente 3 materias
// RELACIÓN: Composición (el curso está formado por 3 materias)

public class Curso {

    private String nombre;
    private Materia materia1;
    private Materia materia2;
    private Materia materia3;

    // Constructor por defecto
    public Curso() {
        this.nombre = "";
        this.materia1 = new Materia();
        this.materia2 = new Materia();
        this.materia3 = new Materia();
    }

    // Constructor con parámetros
    public Curso(String nombre, Materia m1, Materia m2, Materia m3) {
        this.nombre = nombre;
        this.materia1 = new Materia(m1);
        this.materia2 = new Materia(m2);
        this.materia3 = new Materia(m3);
    }

    // Constructor de copia
    public Curso(Curso otro) {
        this.nombre = otro.nombre;
        this.materia1 = new Materia(otro.materia1);
        this.materia2 = new Materia(otro.materia2);
        this.materia3 = new Materia(otro.materia3);
    }

    // Método funcional para calcular créditos totales
    public int calcularCreditosTotales() {
        return materia1.getCreditos() +
               materia2.getCreditos() +
               materia3.getCreditos();
    }

    public String getNombre() { return nombre; }

    @Override
    public String toString() {
        return "\n ~ :D INFORMACIÓN DEL CURSO :D ~" +
               "\nNombre del curso: " + nombre +
               "\n" + materia1 +
               "\n" + materia2 +
               "\n" + materia3 +
               "\nCréditos totales del curso: " + calcularCreditosTotales();
    }
}
