package viajeEjercicioExtra2;
// author @MatiasHauria

import javax.swing.JOptionPane;

class Auto extends Vehiculo {

    private String color;
    private double consumoCombustiblefinal;

    public Auto(String marca, String patente, Combustible combustible, String color) {
        super(marca, patente, combustible);
        this.color = color;
    }

    public double getConsumoCombustiblefinal() {
        return consumoCombustiblefinal;
    }

    public void setConsumoCombustiblefinal(double consumoCombustiblefinal) {
        this.consumoCombustiblefinal = consumoCombustiblefinal;
    }

    @Override
    public double CalcularCostoDeCombustible(int distancia) {
        double consumoCombustible = (distancia / 100) * 7;
        double consumofinal = consumoCombustible * combustible.getPrecio();
        consumoCombustiblefinal = consumofinal;
        JOptionPane.showMessageDialog(null, "El costo del consumo es de: " + consumofinal);
        return consumofinal;
    }

    @Override
    public Peaje getPeaje() {
        return Peaje.AutoyCamioneta;
    }
}
