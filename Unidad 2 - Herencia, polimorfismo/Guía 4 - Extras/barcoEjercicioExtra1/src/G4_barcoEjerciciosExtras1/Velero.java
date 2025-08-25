package G4_barcoEjerciciosExtras1;
// author @dannita

import java.time.LocalDate;

class Velero extends Barco {

    private int numeroDeMastiles;
    private String tipoDeVela;
    private int capacidadDePasajeros;
    private boolean cabinas;

    public Velero(String aMatricula, int aEslora, LocalDate aAnioDeFabricacion, int nroMast, String tipoVela, int capacidad, boolean cabinas) {
        super(aMatricula, aEslora, aAnioDeFabricacion);
        numeroDeMastiles = nroMast;
        tipoDeVela = tipoVela;
        capacidadDePasajeros = capacidad;
        this.cabinas = cabinas;

    }

    public int getNumeroDeMastiles() {
        return numeroDeMastiles;
    }

    public String getTipoDeVela() {
        return tipoDeVela;
    }

    public int getCapacidadDePasajeros() {
        return capacidadDePasajeros;
    }

    public boolean getCabinas() {
        return cabinas;
    }

    public String getMatricula() {
        return matricula;
    }

    public int getEslora() {
        return eslora;
    }

    public LocalDate getAnioDeFabricacion() {
        return anioDeFabricacion;
    }

    @Override
    public double moduloBase() {
        return super.moduloBase() + numeroDeMastiles;
    }

    @Override
    public String toString() {
        return "Velero disponible: \n· Año de fabricacion: " + this.anioDeFabricacion + "\n· Matricula: " + this.matricula + "\n· Eslora: " + this.eslora + "\n· Número de mástiles: " + this.numeroDeMastiles + "\n· Tipo de vela: " + this.tipoDeVela + "\n· Capacidad de pasajeros: " + this.capacidadDePasajeros + "\n· ¿Posee cabinas?: " + (this.cabinas ? "Sí" : "No");
    }

}
