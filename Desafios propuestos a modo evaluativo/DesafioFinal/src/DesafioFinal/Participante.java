package DesafioFinal;
// author @dannita

public abstract class Participante {

    protected int numeroDeParticipante;
    protected String nombre;

    public Participante(int numeroDeParticipante, String nombre) {
        this.numeroDeParticipante = numeroDeParticipante;
        this.nombre = nombre;
    }

    public void mostrarInfo() {
        System.out.println("Número de participante: " + this.numeroDeParticipante);
        System.out.println("Nombre: " + this.nombre);
    }

}
