package Ejercicio3;
// author @dannita

public class Rueda {

    private String marca;
    private double presion;

    public Rueda(String marca, double presion) {
        this.marca = marca;
        this.presion = presion;
    }

    public double getPresion() {
        return presion;
    }

    public void inflarRueda() {
        presion = 28.0;
    }

    public void desinflarRueda() {
        presion -= 0.5;
        if (presion < 0) {
            presion = 0;
        }
    }

    public void pincharRueda() {
        presion = 0.0;
    }

    @Override
    public String toString() {
        return "\nMarca: " + marca + "\nPSI de rueda: " + presion;
    }
}
