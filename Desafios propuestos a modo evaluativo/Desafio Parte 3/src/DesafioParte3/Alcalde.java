package DesafioParte3;
// author @dannita

public class Alcalde extends Candidato implements Campaña {

    private String ciudad;

    public Alcalde(String nombre, String ciudad, String partido, int votos) {
        super(nombre, partido, votos);
        this.ciudad = ciudad;
    }

    @Override
    void mostrarInformacion() {
        System.out.println("Nombre: " + this.nombre);
        System.out.println("Ciudad: " + this.ciudad);
        System.out.println("Partido: " + this.partido);
        System.out.println("Votos: " + this.votos + "\n");
    }

    @Override
    public void promoverCandidato(String mensaje) {
        System.out.println(mensaje);
    }

}
