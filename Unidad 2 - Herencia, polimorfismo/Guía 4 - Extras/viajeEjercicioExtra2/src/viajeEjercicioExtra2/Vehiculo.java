package viajeEjercicioExtra2;
// author @MatiasHauria

public abstract class Vehiculo {

    protected String marca;
    protected String patente;
    protected Combustible combustible;

    public Vehiculo(String marca, String patente, Combustible combustible) {
        this.marca = marca;
        this.patente = patente;
        this.combustible = combustible;
    }

    public abstract double CalcularCostoDeCombustible(int distancia);

    public abstract Peaje getPeaje();
}
