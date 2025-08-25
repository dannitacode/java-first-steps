package Ejercicio2;
// author @dannita

import java.util.Objects;

public class Pelicula {

    private String titulo;
    private String director;
    private int duracion;

    public Pelicula(String titulo, String director, int duracion) {
        this.titulo = titulo;
        this.director = director;
        this.duracion = duracion;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getDirector() {
        return director;
    }

    public void setDirector(String director) {
        this.director = director;
    }

    public int getDuracion() {
        return duracion;
    }

    public void setDuracion(int duracion) {
        this.duracion = duracion;
    }

    @Override
    public int hashCode() {
        int hash = 5;
        hash = 47 * hash + Objects.hashCode(this.titulo);
        return hash;
    }

    @Override
    public boolean equals(Object obj) {
        if (obj instanceof Pelicula) {
            Pelicula otraPelicula = (Pelicula) obj;
            return this.titulo.equals(otraPelicula.titulo);
        } else {
            return false;
        }
    }

    @Override
    public String toString() {
        return "· Pelicula: " + "\nTitulo: " + titulo + "\nDirector: " + director + "\nDuracion: " + duracion + "hs\n";
    }
}
