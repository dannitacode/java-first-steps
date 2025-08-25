package DesafioParte3;
// author @dannita

public abstract class Candidato {

    protected String nombre;
    protected String partido;
    protected int votos;

    public Candidato(String nombre, String partido, int votos) {
        this.nombre = nombre;
        this.partido = partido;
        this.votos = votos;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getPartido() {
        return partido;
    }

    public void setPartido(String partido) {
        this.partido = partido;
    }

    public int getVotos() {
        return votos;
    }

    public void setVotos(int votos) {
        this.votos = votos;
    }

    abstract void mostrarInformacion();

    void incrementarVotos(Candidato listaCandidatos[]) {
        int numero = (int) (Math.random() * 6);
        for (int i = 0; i < 30; i++) {
            if (numero == 0) {
                this.votos++;
                listaCandidatos[0].setVotos(votos);
            } else if (numero == 1) {
                this.votos++;
                listaCandidatos[1].setVotos(votos);
            } else if (numero == 2) {
                this.votos++;
                listaCandidatos[2].setVotos(votos);
            } else if (numero == 3) {
                this.votos++;
                listaCandidatos[3].setVotos(votos);
            } else if (numero == 4) {
                this.votos++;
                listaCandidatos[4].setVotos(votos);
            } else if (numero == 5) {
                this.votos++;
                listaCandidatos[5].setVotos(votos);
            } else if (numero == 6) {
                this.votos++;
                listaCandidatos[6].setVotos(votos);
            }
        }
    }

}
