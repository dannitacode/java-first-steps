package Ejercicio5;
// author @dannita

public class Alumno {

    private long legajo;
    private String apellido;
    private String nombre;
    private String anio;

    public Alumno(long legajo, String apellido, String nombre, String anio) {
        this.legajo = legajo;
        this.apellido = apellido;
        this.nombre = nombre;
        this.anio = anio;
    }

    public long getLegajo() {
        return legajo;
    }

    public void setLegajo(long legajo) {
        this.legajo = legajo;
    }

    public String getApellido() {
        return apellido;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getAnio() {
        return anio;
    }

    public void setAnio(String anio) {
        this.anio = anio;
    }

    @Override
    public String toString() {
        return "\n---Alumno---\nLegajo: " + legajo + "\nApellido: " + apellido + "\nNombre: " + nombre + "\nCursando: " + anio + " año";
    }

}
