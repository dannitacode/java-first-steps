package Ejercicio3;
// author @dannita

import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;

public class Libreria {

    public static void main(String[] args) {
        Set<Libro> listaLibros = new HashSet<>();
        Scanner sc = new Scanner(System.in);
        int opcionInt;
        String opcionString;

        do {
            System.out.println("Menú: ");
            System.out.println("1. Agregar libro.");
            System.out.println("2. Prestar libro.");
            System.out.println("3. Devolver libro.");
            System.out.println("4. Listar Libros.");
            System.out.println("5. Salir.");
            opcionInt = sc.nextInt();
            sc.nextLine();

            switch (opcionInt) {
                case 1:
                    do {
                        System.out.println("Ingrese el título del libro: ");
                        String titulo = sc.nextLine();
                        System.out.println("Ingrese el autor del libro: ");
                        String autor = sc.nextLine();
                        Libro libro = new Libro(titulo, autor);
                        listaLibros.add(libro);
                        libro.setNumeroDeEjemplares(libro.getNumeroDeEjemplares() + 1);
                        System.out.println("Libro agregado con éxito.");
                        System.out.println("¿Desea agregar otro libro? (S/N)");
                        opcionString = sc.nextLine();

                    } while (opcionString.equalsIgnoreCase("S"));
                    break;

                case 2:
                    System.out.println("Ingrese el título del libro: ");
                    String titulo = sc.nextLine();
                    boolean aux = false;
                    for (Libro lista : listaLibros) {
                        if (lista.getTitulo().equalsIgnoreCase(titulo) && lista.getNumeroDeEjemplares() > 0) {
                            aux = true;
                            lista.setNumeroDeEjemplaresPrestados(lista.getNumeroDeEjemplaresPrestados() + 1);
                            lista.setNumeroDeEjemplares(lista.getNumeroDeEjemplares() - 1);
                            System.out.println("Libro prestado con éxito.");
                            break;
                        }
                    }
                    if (!aux) {
                        System.out.println("No se encontró el libro en la lista o no se halló en la lista de ejemplares disponibles.");
                    }
                    break;

                case 3:
                    System.out.println("Ingrese el título del libro: ");
                    titulo = sc.nextLine();
                    aux = false;
                    for (Libro lista : listaLibros) {
                        if (lista.getTitulo().equalsIgnoreCase(titulo) && lista.getNumeroDeEjemplaresPrestados() != 0) {
                            aux = true;
                            lista.setNumeroDeEjemplaresPrestados(lista.getNumeroDeEjemplaresPrestados() - 1);
                            lista.setNumeroDeEjemplares(lista.getNumeroDeEjemplares() + 1);
                            System.out.println("Libro devuelto con éxito.");
                            break;
                        }
                    }
                    if (!aux) {
                        System.out.println("No se encontró el libro en la lista o no se halló en la lista de ejmplares prestados.");
                    }
                    break;

                case 4:
                    System.out.println("Lista de los libros: ");
                    for (Libro lista : listaLibros) {
                        System.out.println(lista);
                    }
                    break;

                case 5:
                    System.out.println("Saliendo del programa...");
                    break;

                default:
                    System.out.println("Opción incorrecta.");
            }
        } while (opcionInt != 5);
    }

}
