package G4_barcoEjerciciosExtras1;
// author @dannita

import java.time.LocalDate;

class Yate extends Barco {

    private double potenciaDelMotor;
    private String tipoDeMotor;
    private int numeroDeCamarotes;
    private int capacidadDePasajeros;

    public Yate(String aMatricula, int aEslora, LocalDate aAnioDeFabricacion, double potencia, String tipoMotor, int nroCamarotes, int capacidad) {
        super(aMatricula, aEslora, aAnioDeFabricacion);
        potenciaDelMotor = potencia;
        tipoDeMotor = tipoMotor;
        numeroDeCamarotes = nroCamarotes;
        capacidadDePasajeros = capacidad;

    }

    public double getPotenciaDelMotor() {
        return potenciaDelMotor;
    }

    public String getTipoDeMotor() {
        return tipoDeMotor;
    }

    public int getNumeroDeCamarotes() {
        return numeroDeCamarotes;
    }

    public int getCapacidadDePasajeros() {
        return capacidadDePasajeros;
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

    public void setPotenciaDelMotor(double potenciaDelMotor) {
        this.potenciaDelMotor = potenciaDelMotor;
    }

    public void setTipoDeMotor(String tipoDeMotor) {
        this.tipoDeMotor = tipoDeMotor;
    }

    public void setNumeroDeCamarotes(int numeroDeCamarotes) {
        this.numeroDeCamarotes = numeroDeCamarotes;
    }

    public void setCapacidadDePasajeros(int capacidadDePasajeros) {
        this.capacidadDePasajeros = capacidadDePasajeros;
    }

    public void setMatricula(String matricula) {
        this.matricula = matricula;
    }

    public void setEslora(int eslora) {
        this.eslora = eslora;
    }

    public void setAnioDeFabricacion(LocalDate anioDeFabricacion) {
        this.anioDeFabricacion = anioDeFabricacion;
    }

    @Override
    public double moduloBase() {
        return super.moduloBase() + potenciaDelMotor + numeroDeCamarotes;
    }

    @Override
    public String toString() {
        return "Yate disponible: \n· Año de fabricacion: " + this.anioDeFabricacion + "\n· Matricula: " + this.matricula + "\n· Eslora: " + this.eslora + "\n· Potencia del motor: " + this.potenciaDelMotor + "\n· Tipo de motor: " + this.tipoDeMotor + "\n· Número de camarotes: " + this.numeroDeCamarotes + "\n· Capacidad de pasajeros: " + this.capacidadDePasajeros;
    }

}
