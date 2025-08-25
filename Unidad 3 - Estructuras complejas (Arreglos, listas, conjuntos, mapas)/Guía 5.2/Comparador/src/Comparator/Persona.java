package Comparator;
// author @dannita

public class Persona {

    private String nombre;
    private String pais;
    private String dni;
    private int edad;

    public Persona() {
    }

    public Persona(String nombre, String pais, String dni, int edad) {
        this.nombre = nombre;
        this.pais = pais;
        this.dni = dni;
        this.edad = edad;
    }

    public String getNombre() {
        return nombre;
    }

    public String getPais() {
        return pais;
    }

    public String getDni() {
        return dni;
    }

    public int getEdad() {
        return edad;
    }

    @Override
    public String toString() {
        return "-Persona- " + "\nNombre: " + nombre + "\nPais: " + pais + "\nDNI: " + dni + "\nEdad: " + edad + "\n";
    }

}
