package Desafio3;
// author @dannita

import java.time.LocalDate;
import java.time.LocalTime;

public class Main {

    public static void main(String[] args) {
        Persona unaPersona = new Persona("Juan", "Pérez", 25, 1.75);
        String[] integrantes = {"Danna García", "Dave Natalia", "Pedro Denaro", "Karina Altamirano", "Ignacio Álvarez"};
        unaPersona.hablar(integrantes);

        System.out.println("Nombre: " + unaPersona.getNombre() + " " + unaPersona.getApellido() + "\nEdad: " + unaPersona.getEdad() + " anios." + "\nAltura: " + unaPersona.getAltura());

        Reloj unReloj = new Reloj(LocalDate.now(), LocalTime.of(14, 30), "ABC145", "Xiaomi Pro", 0.0, 0.0);
        unaPersona.comprarReloj(unReloj);
        System.out.println("Reloj creado con fecha: " + unReloj.getDia() + " y hora: " + unReloj.getHora());
        unaPersona.comer("una pizza napolitana");

        unaPersona.decirHora();

        System.out.println("Hora antes de incrementar: " + unaPersona.reloj.getHora());
        unaPersona.reloj.incrementarHora();

        System.out.println("Hora después de incrementar: " + unaPersona.reloj.getHora());
        unaPersona.reloj.traducirFrecuencia();
        unaPersona.reloj.limpiarPantalla();

        System.out.println("Frecuencia cardíaca: " + unReloj.medirCardio() + " latidos por minuto");
        System.out.println("Número de pasos: " + unReloj.cuentaPasos(10.0, 10.0, 0.75));

    }
}
