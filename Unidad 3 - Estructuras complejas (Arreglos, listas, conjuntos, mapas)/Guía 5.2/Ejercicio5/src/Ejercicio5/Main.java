package Ejercicio5;
// author @dannita

import java.util.Scanner;

public class Main {

    /* Instanciar un Colegio.
 Definir un bucle que crea un objeto Alumno pidiéndole al usuario todos sus datos y
guardándolos en el objeto Alumno. Después, ese Alumno se guarda en el Colegio usado
el método de Colegio que usted implementó y se le pregunta al usuario si quiere crear otro
Alumno o no.
 Quitar uno de los alumnos cargados.
 Listar los alumnos ordenados por apellido.
 Listar los alumnos cuyo apellido comience con la letra que el usuario ingresará por teclado.
     */
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Colegio colegio = new Colegio();
        String opcion;
        Alumno alumno = null;

        do {
            System.out.println("Ingrese sus datos.");
            System.out.println("Apellido: ");
            String apellido = sc.nextLine();
            System.out.println("Nombre: ");
            String nombre = sc.nextLine();
            System.out.println("Año cursando: ");
            String anio = sc.nextLine();
            System.out.println("Legajo: ");
            long legajo = sc.nextLong();
            alumno = new Alumno(legajo, apellido, nombre, anio);
            colegio.agregarAlumno(alumno);
            sc.nextLine();
            System.out.println("¿Desea ingresar otro alumno? (S/N)");
            opcion = sc.nextLine();

        } while (opcion.equalsIgnoreCase("S"));

        colegio.listaAlumnosApellido();

        String opcion2;
        long legajo;
        System.out.println("¿Desea remover un alumno en base a su legajo? (S/N)");
        opcion2 = sc.nextLine();
        if (opcion2.equalsIgnoreCase("S")) {
            System.out.println("Ingrese el legajo: ");
            legajo = sc.nextLong();
            colegio.removerAlumno(legajo);
        }
        System.out.println("Buscar alumno en base a la inicial de su apellido...");
        char inicial = sc.next().charAt(0);
        colegio.listaAlumnosApellidosPorCaracter(inicial);
    }
}
