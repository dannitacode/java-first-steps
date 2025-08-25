package Desafio3;
// author @dannita

import java.time.LocalTime;

public class Persona {

    private String nombre;
    private String apellido;
    private int edad;
    private double altura;
    public Reloj reloj;

    public Persona(String nombre, String apellido, int edad, double altura) {

        this.nombre = nombre;
        this.apellido = apellido;
        this.edad = edad;
        this.altura = altura;
        this.reloj = null;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;

    }

    public String getApellido() {
        return apellido;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    public int getEdad() {
        return edad;

    }

    public void setEdad(int edad) {
        this.edad = edad;
    }

    public double getAltura() {
        return altura;
    }

    public void setAltura(double altura) {
        this.altura = altura;
    }

    public void comprarReloj(Reloj nuevoReloj) {
        this.reloj = nuevoReloj;
        System.out.println(nombre + " " + apellido + " se ha comprado un reloj nuevo.");
    }

    public void hablar(String[] integrantes) {
        System.out.println("Los integrantes del grupo 24 son: ");
        for (int i = 0; i < integrantes.length; i++) {
            System.out.println((i + 1) + ". " + integrantes[i]);
        }
        System.out.println("El grupo 24 tiene " + integrantes.length + " integrantes.\n");
    }

    public void decirHora() {
        if (reloj != null) {
            System.out.println(nombre + " la hora actual es " + reloj.getHora());
        } else {
            System.out.println(nombre + " no tiene reloj para ver la hora.");
        }
    }

    public void comer(String alimento) {
        if (reloj == null) {
            System.out.println(nombre + " está comiendo " + alimento + ", pero no tiene reloj para ver la hora.");

        } else {
            LocalTime horaDeComer = reloj.getHora();
            System.out.println(nombre + " está comiendo " + alimento + " a las " + horaDeComer);
            System.out.println("La próxima comida será en 3 horas y media.");

        }
    }
}
