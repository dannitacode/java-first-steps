package Ejercicio2;
// author @dannita

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String opcion;
        Cine cine = new Cine("Roma SRL", "Rivadavia 325");

        do {
            System.out.println("Bienvenido al Cine Roma.");
            System.out.println("Ingrese los datos de la película.");
            System.out.println("Título: ");
            String titulo = sc.nextLine();
            System.out.println("Director: ");
            String director = sc.nextLine();
            System.out.println("Duración: ");
            int duracion = sc.nextInt();
            Pelicula pelicula = new Pelicula(titulo, director, duracion);
            cine.agregarPelicula(pelicula);
            sc.nextLine();
            System.out.println("¿Desea agregar otra película? (S/N)");
            opcion = sc.nextLine();
        } while (opcion.equalsIgnoreCase("S"));

        cine.listarTodo();
        System.out.println("Voy a mostrarte las películas que duren más de cierta cantidad de horas. Indica esa cantidad, por favor: ");
        int horas = sc.nextInt();
        cine.listarDuranMas(horas);
        cine.listarOrdenadasPorTituloAZ();
        cine.listarOrdenadasPorDirectorAZ();
        cine.listarMenorDuracionAMayorDuracion();

    }
}
