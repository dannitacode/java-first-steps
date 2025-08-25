package Desafio4;
// author @dannita

class Auto {

    private String patente;
    private String modelo;
    private double combustible;

    public Auto(String matricula, String model) {
        patente = matricula;
        modelo = model;
        this.combustible = 50.0;
    }

    public String getPatente() {
        return patente;
    }

    public String getModelo() {
        return modelo;
    }

    public double getCombustible() {
        return combustible;
    }

}
