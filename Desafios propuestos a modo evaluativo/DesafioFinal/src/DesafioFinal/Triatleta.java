package DesafioFinal;
// author @dannita

import java.util.Random;

public class Triatleta extends Participante implements Nadador, Corredor, Ciclista {

    private double tiempoTotal;
    private int postura;
    private double resistencia;
    private int velocidad;
    private double fuerza;

    public Triatleta(int postura, int resistencia, int velocidad, double fuerza, int numeroDeParticipante, String nombre) {
        super(numeroDeParticipante, nombre);
        this.tiempoTotal = 0.0;
        this.postura = postura;
        this.resistencia = resistencia;
        this.velocidad = velocidad;
        this.fuerza = fuerza;
    }

    public int getPostura() {
        return postura;
    }

    public double getResistencia() {
        return resistencia;
    }

    public int getVelocidad() {
        return velocidad;
    }

    public double getFuerza() {
        return fuerza;
    }

    public static int getCADENCIA() {
        return CADENCIA;
    }

    public static String getESTILO_DE_NADO() {
        return ESTILO_DE_NADO;
    }

    public int getNumeroDeParticipante() {
        return numeroDeParticipante;
    }

    public double getTiempoTotal() {
        return tiempoTotal;
    }

    public String getNombre() {
        return nombre;
    }

    @Override
    public void nadar() {
        System.out.println("Tramo de nado: " + ESTILO_DE_NADO);
        calculoTiempos();
    }

    @Override
    public void correr() {
        System.out.println("Resistencia: " + this.resistencia);
        calculoTiempos();
    }

    @Override
    public double calcularPotencia() {
        return this.fuerza * this.velocidad;
    }

    @Override
    public void pedalear(Bicicleta bicicleta) {
        System.out.println("Sprint de Triatlón: " + this.postura + "\nRodado: " + bicicleta.getRodado());
        calculoTiempos();
    }

    public void calculoTiempos() {
        Random aux = new Random();
        this.tiempoTotal += 1.0 + aux.nextDouble() * 29.0;
    }

    public void mostrarInfo() {
        System.out.println("Número de participante: " + this.numeroDeParticipante);
        System.out.println("Nombre: " + this.nombre);
        System.out.println("Tiempo total: " + this.tiempoTotal);
        System.out.println("Postura: " + this.postura);
        System.out.println("Resistencia: " + this.resistencia);
        System.out.println("Velocidad: " + this.velocidad);
        System.out.println("Fuerza: " + this.fuerza);
    }

}
