package viajeEjercicioExtra2;
// author @MatiasHauria

import javax.swing.JOptionPane;

class Camion extends Vehiculo {

    private double capacidadDeCarga;

    public Camion(String marca, String patente, Combustible combustible) {
        super(marca, patente, combustible);
        this.capacidadDeCarga = 12;
    }

    @Override
    public double CalcularCostoDeCombustible(int distancia) {
        double consumoCombustible = (distancia / 100) * 12;
        double consumofinal = consumoCombustible * combustible.getPrecio();
        JOptionPane.showMessageDialog(null, "El costo del combustible es de: " + consumofinal);
        return consumofinal;
    }

    @Override
    public Peaje getPeaje() {
        return Peaje.Camion;
    }

}
