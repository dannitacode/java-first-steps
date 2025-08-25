package Comparator;
// author @dannita

import Comparator.Utilidades.Comparador;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class GestorPersona {

    private List<Persona> listaPersonas;

    public GestorPersona() {
        this.listaPersonas = new ArrayList<>();
    }

    public void agregarPersona(Persona persona) {
        listaPersonas.add(persona);
    }

    public void ordenarPorNombre() {
        System.out.println("Personas ordenadas alfabéticamente.");
        Collections.sort(listaPersonas, Comparador.POR_NOMBRE);
        for (Persona lista : listaPersonas) {
            System.out.println(lista);
        }
        System.out.println();
    }

    public void ordenarPorEdad() {
        System.out.println("Personas ordenadas por órden ascendente en base a su edad.");
        Collections.sort(listaPersonas, Comparador.POR_EDAD);
        for (Persona lista : listaPersonas) {
            System.out.println(lista);
        }
        System.out.println();
    }

    public void ordenarPorPais() {
        System.out.println("Personas ordenadas por su país de manera alfabética.");
        Collections.sort(listaPersonas, Comparador.POR_PAIS);
        for (Persona lista : listaPersonas) {
            System.out.println(lista);
        }
        System.out.println();
    }

    public void mostrarPersona() {
        for (Persona lista : listaPersonas) {
            System.out.println(lista);
        }
    }

}
