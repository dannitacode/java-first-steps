package Comparator;
// author @dannita

public class Main {

    public static void main(String[] args) {

        GestorPersona gestor = new GestorPersona();
        gestor.agregarPersona(new Persona("Danna", "Argentina", "46545409", 19));
        gestor.agregarPersona(new Persona("Xocas", "España", "23202780", 30));
        gestor.agregarPersona(new Persona("Nicolás", "Argentina", "6439857", 32));
        gestor.agregarPersona(new Persona("Agustín", "Argentina", "29853970", 24));
        gestor.mostrarPersona();
        gestor.ordenarPorNombre();
        gestor.ordenarPorEdad();
        gestor.ordenarPorPais();
    }
}
