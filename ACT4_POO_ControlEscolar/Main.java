// Clase principal del sistema
// Aquí se controla el flujo general del programa mediante un menú de opciones

import java.util.Scanner; // Se importa Scanner para capturar datos desde teclado

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in); 
        // Objeto Scanner para permitir la entrada de datos del usuario

        // Declaración de objetos principales del sistema
        Materia m1 = null, m2 = null, m3 = null;
        Curso curso1 = null;
        Profesor profesor1 = null;
        Alumno alumno1 = null;

        int opcion; 
        // Variable que almacenará la opción seleccionada del menú

        do {

            // Menú principal del sistema;D
            System.out.println(" ~ :D SISTEMA DE CONTROL ESCOLAR :D ~");
            System.out.println("1. Crear Materias");
            System.out.println("2. Crear Curso");
            System.out.println("3. Registrar Profesor");
            System.out.println("4. Asignar Materia al Profesor");
            System.out.println("5. Registrar Alumno");
            System.out.println("6. Mostrar Información");
            System.out.println("7. Salir");
            System.out.print("Seleccione una opción: ");

            opcion = sc.nextInt(); 
            // Se guarda la opción elegida por el usuario
            sc.nextLine(); 
            // Limpieza del buffer

            switch (opcion) {

                case 1:
                    // Se crean las tres materias obligatorias del curso

                    System.out.println("\n--- Crear Materia 1 ---");
                    m1 = crearMateria(sc);

                    System.out.println("\n--- Crear Materia 2 ---");
                    m2 = crearMateria(sc);

                    System.out.println("\n--- Crear Materia 3 ---");
                    m3 = crearMateria(sc);

                    System.out.println("Materias creadas correctamente.");
                    break;

                case 2:
                    // Se crea el curso únicamente si ya existen las tres materias

                    if (m1 != null && m2 != null && m3 != null) {

                        System.out.print("Nombre del curso: ");
                        String nombreCurso = sc.nextLine();

                        curso1 = new Curso(nombreCurso, m1, m2, m3);

                        System.out.println("Curso creado correctamente.");

                    } else {
                        System.out.println("Primero deben crearse las tres materias.");
                    }
                    break;

                case 3:
                    // Registro del profesor

                    System.out.print("Nombre del profesor: ");
                    String nombreProf = sc.nextLine();

                    System.out.print("Número de nómina: ");
                    String nomina = sc.nextLine();

                    System.out.print("Sueldo por hora: ");
                    double sueldo = sc.nextDouble();
                    sc.nextLine();

                    profesor1 = new Profesor(nombreProf, nomina, sueldo);

                    System.out.println("Profesor registrado correctamente.");
                    break;

                case 4:
                    // Asignación de materia al profesor

                    if (profesor1 != null && m1 != null) {

                        System.out.println("Seleccione la materia a asignar:");
                        System.out.println("1. " + m1.getNombre());
                        System.out.println("2. " + m2.getNombre());
                        System.out.println("3. " + m3.getNombre());

                        int opMateria = sc.nextInt();
                        sc.nextLine();

                        switch (opMateria) {
                            case 1: profesor1.asignarMateria(m1); break;
                            case 2: profesor1.asignarMateria(m2); break;
                            case 3: profesor1.asignarMateria(m3); break;
                            default: System.out.println("Opción inválida.");
                        }

                        System.out.println("Materia asignada correctamente.");

                    } else {
                        System.out.println("Debe registrarse primero el profesor y las materias.");
                    }
                    break;

                case 5:
                    // Registro del alumno

                    if (curso1 != null) {

                        System.out.print("Matrícula: ");
                        String matricula = sc.nextLine();

                        System.out.print("Nombre del alumno: ");
                        String nombreAl = sc.nextLine();

                        System.out.print("Edad: ");
                        int edad = sc.nextInt();
                        sc.nextLine();

                        alumno1 = new Alumno(matricula, nombreAl, edad, curso1);

                        System.out.println("Alumno registrado correctamente.");

                    } else {
                        System.out.println("Debe crearse primero el curso.");
                    }
                    break;

                case 6:
                    // Mostrar toda la información del sistema

                    if (curso1 != null) System.out.println(curso1);
                    if (profesor1 != null) System.out.println(profesor1);
                    if (alumno1 != null) System.out.println(alumno1);
                    break;

                case 7:
                    System.out.println("Sistema finalizado correctamente.");
                    break;

                default:
                    System.out.println("Opción inválida.");
            }

        } while (opcion != 7);
        // El programa se mantiene en ejecución hasta que el usuario elige salir

        sc.close(); 
        // Se cierra el objeto Scanner
    }

    // Método auxiliar que centraliza la creación de materias
    public static Materia crearMateria(Scanner sc) {

        System.out.print("Nombre: ");
        String nombre = sc.nextLine();

        System.out.print("Clave: ");
        String clave = sc.nextLine();

        System.out.print("Créditos: ");
        int creditos = sc.nextInt();

        System.out.print("Horas semanales: ");
        int horas = sc.nextInt();
        sc.nextLine();

        return new Materia(nombre, clave, creditos, horas);
    }
}

