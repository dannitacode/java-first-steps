package G4_barcoEjerciciosExtras1;
// author @dannita

import java.time.LocalDate;

class BarcoAMotor extends Barco {

    private double potenciaDelMotor;
    private String tipoDeMotor;
    private int capacidadDePasajeros;
    private boolean cabinas;

    public BarcoAMotor(String aMatricula, int aEslora, LocalDate aAnioDeFabricacion, double potencia, String tipoMotor, int capacidad, boolean cabinas) {
        super(aMatricula, aEslora, aAnioDeFabricacion);
        potenciaDelMotor = potencia;
        tipoDeMotor = tipoMotor;
        capacidadDePasajeros = capacidad;
        this.cabinas = cabinas;

    }

    public double getPotenciaDelMotor() {
        return potenciaDelMotor;
    }

    public String getTipoDeMotor() {
        return tipoDeMotor;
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

    public void setPotenciaDelMotor(double potenciaDelMotor) {
        this.potenciaDelMotor = potenciaDelMotor;
    }

    public void setTipoDeMotor(String tipoDeMotor) {
        this.tipoDeMotor = tipoDeMotor;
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
        return super.moduloBase() + potenciaDelMotor;
    }

    @Override
    public String toString() {
        return "Barco a motor disponible: \n· Año de fabricacion: " + this.anioDeFabricacion + "\n· Matricula: " + this.matricula + "\n· Eslora: " + this.eslora + "\n· Potencia del motor: " + this.potenciaDelMotor + "\n· Tipo de motor: " + this.tipoDeMotor + "\n· Capacidad de pasajeros: " + this.capacidadDePasajeros + "\n· ¿Posee cabinas?: " + (this.cabinas ? "Sí" : "No");
    }

}
