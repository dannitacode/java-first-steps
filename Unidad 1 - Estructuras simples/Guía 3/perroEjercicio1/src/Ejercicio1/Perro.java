package Ejercicio1;
// author @dannita

public class Perro {

    private String nombre;
    private String raza;
    private int edad;
    private String tamano;

    public Perro(String nombre, String raza, int edad, String tamano) {
        this.nombre = nombre;
        this.raza = raza;
        this.edad = edad;
        this.tamano = tamano;
    }

    public String getNombre() {
        return nombre;
    }

    public String getRaza() {
        return raza;
    }

    public int getEdad() {
        return edad;
    }

    public String getTamano() {
        return tamano;
    }

    @Override
    public String toString() {
        return "- " + nombre + " de raza " + raza + ", edad " + edad + " años, y de tamaño: " + tamano + ".";
    }
}
