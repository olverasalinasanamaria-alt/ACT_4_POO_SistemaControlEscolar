# ACTIVIDAD 4  
# Sistema de Control Escolar  
## Programación Orientada a Objetos en Java  

---

## 1. Introducción

En esta actividad desarrollé un sistema de control escolar utilizando Programación Orientada a Objetos en Java.

Primero leí cuidadosamente el caso práctico donde se planteaba que una escuela necesitaba un sistema para manejar profesores, alumnos, cursos y materias. A partir de ese problema real, analicé cómo podía convertir esa situación en clases y objetos dentro de un programa.

Antes de comenzar a programar, pensé bien qué información necesitaba cada elemento y cómo se relacionaban entre sí. Después diseñé las clases, identifiqué el tipo de relación entre ellas (composición y agregación) y finalmente implementé todo en Java.


---

## 2. Análisis del problema

Después de leer el caso varias veces, entendí que el sistema debía manejar cuatro entidades principales:

- Profesores  
- Alumnos  
- Materias  
- Cursos  

### Profesor
Un profesor necesita:
- Nombre  
- Número de nómina  
- Sueldo por hora  
- Materia que imparte  

El sueldo semanal depende de:

```
Sueldo por hora × Horas semanales de la materia
```

Además, el profesor puede existir aunque no tenga materia asignada.

---

### Alumno
Un alumno necesita:
- Matrícula  
- Nombre  
- Edad  
- Curso al que pertenece  

---

### Materia
Cada materia necesita:
- Nombre  
- Clave  
- Créditos  
- Horas semanales  

---

### Curso
Un curso necesita:
- Nombre  
- Tres materias obligatoriamente  

El total de créditos del curso se obtiene sumando los créditos de sus tres materias.

---

## 3. Diseño de las clases

Diseñé cuatro clases principales:

- `Materia`
- `Curso`
- `Profesor`
- `Alumno`

---

### Clase Materia

Guarda:
- Nombre
- Clave
- Créditos
- Horas semanales

Incluye:
- Constructor por defecto
- Constructor con parámetros
- Constructor de copia
- Getters y setters
- Método `toString()`

El método `toString()` me permite mostrar toda la información de forma organizada.

---

### Clase Curso

Guarda:
- Nombre del curso
- Tres objetos `Materia`

Incluye el método:

```java
calcularCreditosTotales()
```

Este método suma los créditos de las tres materias.

También implementé:
- Constructor por defecto
- Constructor con parámetros
- Constructor de copia
- Método `toString()`

Aquí apliqué composición, ya que el curso está formado obligatoriamente por tres materias.

---

### Clase Profesor

Guarda:
- Nombre
- Número de nómina
- Sueldo por hora
- Materia asignada

Incluye el método:

```java
calcularSueldoSemanal()
```

Si el profesor no tiene materia asignada, el sueldo semanal es 0.

También agregué:
- Constructor por defecto
- Constructor con parámetros
- Constructor de copia
- Método `asignarMateria()`
- Método `toString()`

---

### Clase Alumno

Guarda:
- Matrícula
- Nombre
- Edad
- Curso

Incluye:
- Constructor por defecto
- Constructor con parámetros
- Constructor de copia
- Método `toString()`

---

## 4. Relaciones entre las clases

### Curso y Materia → Composición

El curso está compuesto por tres materias obligatoriamente.

Si el curso no existiera, esas materias no tendrían sentido dentro de ese curso específico.

---

### Alumno y Curso → Agregación

El alumno tiene un curso, pero el curso puede existir sin el alumno.

No dependen completamente uno del otro.

---

### Profesor y Materia → Agregación

El profesor puede existir sin materia asignada, y la materia puede existir sin profesor.

Por eso no es composición.

---

## 5. Encapsulamiento

En todas las clases declaré los atributos como:

```java
private
```

Esto lo hice para proteger la información.

Para acceder a los atributos utilicé getters y setters, aplicando correctamente el principio de encapsulamiento.

---

## 6. Constructores implementados

En cada clase incluí:

- Constructor por defecto  
- Constructor con parámetros  
- Constructor de copia  

El constructor de copia me permite crear un objeto nuevo basado en otro ya existente, evitando compartir referencias directamente.

---

## 7. Método `toString()`

Agregué el método `toString()` en todas las clases.

Gracias a esto, puedo imprimir la información completa de cada objeto usando:

```java
System.out.println(objeto);
```

Esto hace que la salida del programa sea más clara y profesional.

---

## 8. Códigos fuente (clase Main)

```java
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

            // Menú principal del sistema
            System.out.println("\n=================================");
            System.out.println("   SISTEMA DE CONTROL ESCOLAR");
            System.out.println("=================================");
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

```
En esta clase Main es donde controlo que todo mi sistema funcione correctamente mediante un menú interactivo.

Primero creo un objeto Scanner para poder pedir datos al usuario desde el teclado.

Después declaro las variables de tipo Materia, Curso, Profesor y Alumno, que son donde se van a guardar los objetos que el usuario vaya creando.

Luego utilizo un ciclo do-while para que el menú se repita hasta que el usuario decida salir del programa. Dentro del ciclo uso un switch para que, dependiendo de la opción que elija el usuario, se ejecute la acción correspondiente.

Si el usuario elige crear las materias, el sistema le pide los datos necesarios y se crean los tres objetos de tipo Materia.

Después se puede crear un objeto Curso usando esas tres materias. Aquí estoy aplicando composición, porque el curso está formado obligatoriamente por esas materias.

También se puede registrar un Profesor, que al inicio no tiene materia asignada. Luego, con otra opción del menú, uso el método asignarMateria() para asignarle una materia y así poder calcular su sueldo semanal.

Luego se puede crear un Alumno y registrarlo en el curso que ya fue creado.

Al final, cuando elijo la opción de mostrar información, uso System.out.println() para imprimir los objetos. Esto hace que se ejecute el método toString() de cada clase y se muestren todos los datos, incluyendo los cálculos automáticos como los créditos del curso y el sueldo del profesor.

De esta manera demuestro que las clases, los métodos y las relaciones entre objetos funcionan correctamente y que el sistema trabaja de forma interactiva.
---

## 9. Código fuente (clase alumno)

``` java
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
```

En esta clase Alumno yo represento a un estudiante dentro del sistema.

Primero declaro los atributos privados:

matricula para guardar su número de identificación.

nombre para su nombre.

edad para su edad.

curso para saber en qué curso está inscrito.

Aquí estoy aplicando agregación, porque un alumno tiene un curso, pero el curso puede existir aunque el alumno no exista.

Después hice tres constructores:

El constructor por defecto lo puse para poder crear un alumno vacío si lo necesito. Inicializo los valores en blanco o en cero y el curso en null.

El constructor con parámetros es el que uso normalmente. Aquí puedo crear un alumno ya con todos sus datos completos desde el inicio.

El constructor de copia me permite crear un nuevo alumno copiando los datos de otro alumno ya existente. Esto es parte de los requisitos de la actividad.

Luego sobrescribí el método toString().
Este método sirve para mostrar toda la información del alumno cuando lo imprimo con System.out.println().

También agregué una validación pequeña:

(curso != null ? curso.getNombre() : "Sin curso")


Con esto me aseguro de que si el alumno no tiene curso asignado, el programa no falle y simplemente muestre “Sin curso”.

En resumen, en esta clase yo defino cómo se crea un alumno, qué información guarda y cómo se muestra en pantalla dentro del sistema de control escolar.

---

## 10. Código fuente (clase curso)

``` java 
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
```

En esta clase Curso yo represento un curso dentro del sistema escolar.

Primero declaro los atributos privados:

nombre para guardar el nombre del curso.

materia1, materia2 y materia3 que son objetos de tipo Materia.

Aquí estoy aplicando composición, porque el curso está formado obligatoriamente por tres materias. El curso no puede existir sin esas materias.

Después hice los tres constructores que pide la actividad:

El constructor por defecto crea un curso vacío. Le asigno un nombre vacío y creo tres materias nuevas por defecto.

El constructor con parámetros es el que uso normalmente. Aquí recibo el nombre del curso y las tres materias. Uso el constructor de copia de Materia para asegurarme de que el curso tenga sus propias materias y no solo referencias externas.

El constructor de copia me permite crear un nuevo curso copiando los datos de otro curso ya existente, incluyendo copias de sus tres materias.

Luego hice el método funcional calcularCreditosTotales().
Este método suma los créditos de las tres materias para obtener los créditos totales del curso, tal como lo pide el caso práctico.

También incluí el método getNombre() para poder obtener el nombre del curso cuando lo necesite, por ejemplo desde la clase Alumno.

Finalmente sobrescribí el método toString().
Este método sirve para mostrar toda la información del curso, incluyendo la información de cada materia y el total de créditos calculado automáticamente.

En resumen, en esta clase yo defino cómo se compone un curso, cómo calcula sus créditos y cómo muestra toda su información dentro del sistema.

---

## 11. Código fuente (clase materia)

``` java
// Clase Materia
// Representa una materia dentro del sistema escolar
public class Materia {

    // Atributos de la materia
    private String nombre;
    private String clave;
    private int creditos;
    private int horasSemanales;

    // Constructor por defecto
    public Materia() {
        this.nombre = "";
        this.clave = "";
        this.creditos = 0;
        this.horasSemanales = 0;
    }

    // Constructor con parámetros
    public Materia(String nombre, String clave, int creditos, int horasSemanales) {
        this.nombre = nombre;
        this.clave = clave;
        this.creditos = creditos;
        this.horasSemanales = horasSemanales;
    }

    // Constructor de copia
    public Materia(Materia otra) {
        this.nombre = otra.nombre;
        this.clave = otra.clave;
        this.creditos = otra.creditos;
        this.horasSemanales = otra.horasSemanales;
    }

    // Getters
    public String getNombre() { return nombre; }
    public String getClave() { return clave; }
    public int getCreditos() { return creditos; }
    public int getHorasSemanales() { return horasSemanales; }

    // Setters
    public void setNombre(String nombre) { this.nombre = nombre; }
    public void setClave(String clave) { this.clave = clave; }
    public void setCreditos(int creditos) { this.creditos = creditos; }
    public void setHorasSemanales(int horasSemanales) { this.horasSemanales = horasSemanales; }

    // Método toString para mostrar información completa
    @Override
    public String toString() {
        return "\nMateria: " + nombre +
               "\nClave: " + clave +
               "\nCréditos: " + creditos +
               "\nHoras semanales: " + horasSemanales;
    }
}
```

En esta clase Materia yo represento una materia dentro del sistema escolar.

Primero declaro los atributos privados:

nombre para guardar el nombre de la materia.

clave para su identificador.

creditos que representan el valor académico.

horasSemanales que indican cuántas horas se imparte a la semana.

Los pongo como private para aplicar encapsulamiento y proteger la información.

Después implementé los tres constructores que pide la actividad:

El constructor por defecto crea una materia vacía, con valores en blanco o en cero.

El constructor con parámetros me permite crear una materia ya con todos sus datos completos desde el inicio.

El constructor de copia me permite crear una nueva materia copiando los datos de otra ya existente. Esto ayuda a evitar problemas cuando paso objetos entre clases.

Luego agregué los getters y setters.

Los getters me permiten obtener los valores de los atributos desde otras clases.
Los setters me permiten modificar esos valores si es necesario.

Finalmente sobrescribí el método toString().
Este método sirve para mostrar toda la información de la materia cuando la imprimo con System.out.println().

En resumen, esta clase define qué es una materia, qué información guarda y cómo se muestra dentro del sistema de control escolar.

---

## 12. Código fuente (clase profesor)

``` java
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
```
En esta clase Profesor yo represento a un docente dentro del sistema escolar.

Primero declaro los atributos privados:

nombre para guardar su nombre.

numeroNomina para su identificación dentro de la escuela.

sueldoPorHora para saber cuánto gana por cada hora que imparte.

materia que es el objeto de tipo Materia que enseña.

Aquí aplico agregación, porque el profesor puede existir aunque no tenga una materia asignada.

Después implementé los tres constructores que pide la actividad:

El constructor por defecto crea un profesor vacío, con valores inicializados en blanco o en cero y sin materia asignada.

El constructor con parámetros me permite crear un profesor ya con su nombre, número de nómina y sueldo por hora, pero todavía sin materia, porque según el caso práctico puede darse de alta antes de tener una asignada.

El constructor de copia me permite crear un nuevo profesor copiando los datos de otro profesor existente.

Luego hice el método asignarMateria().
Este método me permite asignarle una materia al profesor después de haberlo creado.

También implementé el método funcional calcularSueldoSemanal().
Aquí multiplico el sueldo por hora por las horas semanales de la materia.
Si el profesor no tiene materia asignada, regreso 0 para evitar errores.

Finalmente sobrescribí el método toString().
Este método muestra toda la información del profesor, incluyendo la materia que imparte y el sueldo semanal calculado automáticamente.

En resumen, esta clase define cómo se crea un profesor, cómo se le asigna una materia y cómo se calcula su sueldo semanal dentro del sistema.

---

## 13. Flujo del Programa

El sistema inicia mostrando un menú principal con diferentes opciones.

El flujo general funciona de la siguiente manera:

- El usuario selecciona una opción del menú.

- El sistema solicita los datos necesarios según la acción elegida.

- Se crean los objetos correspondientes.

- Los objetos quedan almacenados en memoria.

- Se pueden consultar los datos en cualquier momento.

- El programa continúa ejecutándose hasta que se selecciona la opción de salida.

La estructura de repetición permite que el sistema funcione de manera continua, simulando el comportamiento básico de un sistema real de control escolar.

### Evidencia visual del diagrama

![Diagrama de Secuencia](Imagenes/Diagrama.png)


---

## 14. Demostración del Funcionamiento

El programa permite:

- Registrar dinámicamente las materias del curso.

- Crear un curso compuesto por tres materias.

- Registrar un profesor y asignarle una materia.

- Registrar un alumno dentro del curso.

- Mostrar toda la información organizada en consola.

Cada vez que se selecciona la opción de mostrar información, se ejecutan los métodos toString() y los métodos funcionales como:

calcularCreditosTotales()

calcularSueldoSemanal()

Esto demuestra que las clases interactúan correctamente y que los cálculos se realizan en tiempo de ejecución.

---

### Evidencia visual del correcto funcionamiento

![Salida del programa, Imagen 1](Imagenes/Salida1.png)
![Salida del programa, Imagen 2](Imagenes/Salida2.png)
![Salida del programa, Imagen 3](Imagenes/Salida3.png)


---

## 15. Principios de POO aplicados

En esta actividad apliqué:

### Abstracción
Convertí un problema real en clases.

### Encapsulamiento
Protegí los atributos con `private`.

### Composición
El curso está compuesto por tres materias.

### Agregación
Alumno–Curso y Profesor–Materia pueden existir independientemente.

### Modularidad
Cada clase está separada en su propio archivo.

---

## 16. Lo que aprendí

Con esta actividad aprendí:

- Cómo analizar un problema antes de programar.
- Cómo diseñar clases correctamente.
- Cómo identificar relaciones entre objetos.
- La diferencia entre composición y agregación.
- Cómo usar constructores de diferentes tipos.
- Cómo aplicar encapsulamiento.
- Cómo usar el método `toString()`.
- Cómo estructurar un programa completo en Java.

---

## 17. Conclusión

En esta actividad logré crear un sistema de control escolar aplicando los conceptos de Programación Orientada a Objetos.

El programa representa las partes principales del sistema (Materia, Curso, Profesor y Alumno) y además funciona mediante un menú que permite controlar todo lo que se va haciendo paso a paso.

Durante el desarrollo apliqué conceptos como:

Abstracción

Encapsulamiento

Composición

Agregación

Modularidad

También utilicé métodos y estructuras de control para que el programa estuviera bien organizado y fuera fácil de entender.

Considero que el sistema cumple con lo que se pidió en la actividad y demuestra que entendí y apliqué correctamente los temas vistos en clase.