package Desafio3;
// author @dannita

import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.Random;

public class Reloj {

    private LocalDate dia;
    private LocalTime hora;
    private String numSerie;
    private String modelo;
    private double x1;
    private double y1;

    public Reloj(LocalDate dia, LocalTime hora, String numSerie, String modelo, double x1, double y1) {
        this.dia = dia;
        this.hora = hora.withNano(0);
        this.numSerie = numSerie;
        this.modelo = modelo;
        this.x1 = 0;
        this.y1 = 0;
    }

    public LocalDate getDia() {
        return dia;
    }

    public LocalTime getHora() {
        return hora;
    }

    public double getX1() {
        return x1;
    }

    public double getY1() {
        return y1;
    }

    public void incrementarDia() {
        dia = dia.plusDays(1);
    }

    public void incrementarHora() {
        hora = hora.plusHours(1);
    }

    public void traducirFrecuencia() {
        DateTimeFormatter formato12Horas = DateTimeFormatter.ofPattern("hh:mm a");
        String formateada = hora.format(formato12Horas);
        System.out.println("Hora en formato AM/PM: " + formateada);
    }

    public void limpiarPantalla() {
        System.out.println("La hora es: " + hora);
        System.out.println("El día es: " + dia);
    }

    public double medirCardio() {
        Random latido = new Random();
        return latido.nextInt(41) + 60;
    }

    public int cuentaPasos(double x2, double y2, double longitudPaso) {
        if (longitudPaso < 0.4 || longitudPaso > 0.9) {
            longitudPaso = 0.75;
        }

        double distancia = Math.sqrt(Math.pow(x2 - x1, 2) + Math.pow(y2 - y1, 2));
        int numPasos = (int) (distancia / longitudPaso);

        this.x1 = x2;
        this.y1 = y2;

        System.out.println("Distancia recorrida: " + String.format("%.1f", distancia) + " metros");
        System.out.println("Longitud de paso: " + String.format("%.1f", longitudPaso) + " metros/paso");

        return numPasos;
    }

}
