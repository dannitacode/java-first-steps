package Ejercicio1;
// author @dannita

public class Main {

    public static void main(String[] args) {

        Persona persona1 = new Persona("Danna", "García", 19, "46545409");
        Perro perro1 = new Perro("Bruno", "Labrador", 9, "Grande");
        Perro perro2 = new Perro("Ulises", "Ovejero Alemán", 11, "Grande");
        Perro perro3 = new Perro("Docky", "Salchicha", 2, "Pequeño");
        Perro perro4 = new Perro("Fernando", "Labrador", 12, "Grande");

        persona1.adoptarPerro(perro1);
        persona1.adoptarPerro(perro2);
        persona1.adoptarPerro(perro3);

        System.out.println(persona1);
        persona1.adoptarPerro(perro4);

        System.out.println(persona1.perroMasGrande());

    }
}
