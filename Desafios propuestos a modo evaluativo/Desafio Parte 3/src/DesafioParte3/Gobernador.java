package DesafioParte3;
// author @dannita

public class Gobernador extends Candidato implements Campaña {

    private String provincia;

    public Gobernador(String nombre, String provincia, String partido, int votos) {
        super(nombre, partido, votos);
        this.provincia = provincia;
    }

    @Override
    void mostrarInformacion() {
        System.out.println("Nombre: " + this.nombre);
        System.out.println("Provincia: " + this.provincia);
        System.out.println("Partido: " + this.partido);
        System.out.println("Votos: " + this.votos + "\n");
    }

    @Override
    public void promoverCandidato(String mensaje) {
        System.out.println(mensaje);
    }

}
