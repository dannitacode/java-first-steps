package DesafioParte3;
// author @dannita

public class Presidente extends Candidato implements Campaña {

    private String pais;

    public Presidente(String nombre, String pais, String partido, int votos) {
        super(nombre, partido, votos);
        this.pais = pais;
    }

    @Override
    void mostrarInformacion() {
        System.out.println("Nombre: " + this.nombre);
        System.out.println("Pais: " + this.pais);
        System.out.println("Partido: " + this.partido);
        System.out.println("Votos: " + this.votos + "\n");
    }

    @Override
    public void promoverCandidato(String mensaje) {
        System.out.println(mensaje);
    }

}
