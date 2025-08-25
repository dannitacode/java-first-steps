package G4_animalEjercicio1;
// author @dannita

public class Animal {

    protected String nombre;
    protected String alimento;
    protected int edad;
    protected String raza;
    protected String tipo;

    public Animal(String n, String a, int e, String r, String t) {
        nombre = n;
        alimento = a;
        edad = e;
        raza = r;
        tipo = t;
    }

    public void metodoComer() {
        System.out.println("· " + nombre + ", de tipo " + tipo + " y de raza " + raza + ", se alimenta de " + alimento + ".\n");
    }

}
