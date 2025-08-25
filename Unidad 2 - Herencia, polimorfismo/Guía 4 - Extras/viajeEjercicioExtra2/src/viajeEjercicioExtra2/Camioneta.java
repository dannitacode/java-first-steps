package viajeEjercicioExtra2;
// author @MatiasHauria

import javax.swing.JOptionPane;

class Camioneta extends Vehiculo {

    private boolean cajadeCarga = true;

    public Camioneta(String marca, String patente, Combustible combustible) {
        super(marca, patente, combustible);
        this.cajadeCarga = true;
    }

    @Override
    public double CalcularCostoDeCombustible(int distancia) {
        double consumoCombustible = (distancia / 100) * 10;
        double consumofinal = consumoCombustible * combustible.getPrecio();
        JOptionPane.showMessageDialog(null, "el Costo del combustible seria de: " + consumofinal);
        return consumofinal;
    }

    @Override
    public Peaje getPeaje() {
        return Peaje.AutoyCamioneta;
    }

}
