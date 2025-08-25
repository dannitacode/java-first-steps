package Ejercicio2;
// author @dannita

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Set;

public class Cine {

    private String nombre;
    private String direccion;
    private Set<Pelicula> proyecciones;

    public Cine(String nombre, String direccion) {
        this.nombre = nombre;
        this.direccion = direccion;
        this.proyecciones = new HashSet<>();
    }

    public void agregarPelicula(Pelicula p) {
        proyecciones.add(p);
    }

    public void listarTodo() {
        for (Pelicula aux : proyecciones) {
            System.out.println(aux);
        }
    }

    public void listarDuranMas(int horas) {
        System.out.println("Películas con mayor duracion: ");
        for (Pelicula p : proyecciones) {
            if (p.getDuracion() > horas) {
                System.out.println(p);
            }
        }
    }

    public void listarMenorDuracionAMayorDuracion() {
        System.out.println("Lista de películas de menor a mayor duracion: \n");
        ArrayList<Pelicula> aux = new ArrayList<>(proyecciones);
        aux.sort(Comparator.comparing(Pelicula::getDuracion));
        for (Pelicula p : aux) {
            System.out.println(p);
        }
    }

    public void listarOrdenadasPorTituloAZ() {
        System.out.println("Lista de películas ordenadas por título: \n");
        ArrayList<Pelicula> aux = new ArrayList<>(proyecciones);
        aux.sort(Comparator.comparing(Pelicula::getTitulo));
        for (Pelicula p : aux) {
            System.out.println(p);
        }
    }

    public void listarOrdenadasPorDirectorAZ() {
        System.out.println("Lista de los directores ordenados alfabéticamente: \n");
        ArrayList<Pelicula> aux = new ArrayList<>(proyecciones);
        aux.sort(Comparator.comparing(Pelicula::getDirector));
        for (Pelicula p : aux) {
            System.out.println(p);
        }
    }
}
