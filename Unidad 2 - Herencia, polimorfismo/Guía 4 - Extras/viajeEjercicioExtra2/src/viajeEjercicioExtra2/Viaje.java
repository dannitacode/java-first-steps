package viajeEjercicioExtra2; 
// author @MatiasHauria

import javax.swing.JOptionPane;

public class Viaje {

    private String ciudadOrigen;
    private String ciudadDestino;
    private int kmOrigen;
    private int kmDestino;
    private int distanciaCiudades;
    private Combustible tipoCombustible;
    private Vehiculo vehiculo;
    private int cantidadPeajes;
    private boolean mismaRuta;

    public Viaje(String ciudadOrigen, int kmOrigen, String ciudadDestino, int kmDestino, Combustible tipoCombustible, Vehiculo vehiculo, int cantidadPeajes) {
        this.ciudadOrigen = ciudadOrigen;
        this.ciudadDestino = ciudadDestino;
        this.kmOrigen = kmOrigen;
        this.kmDestino = kmDestino;
        this.tipoCombustible = tipoCombustible;
        this.vehiculo = vehiculo;
        this.cantidadPeajes = cantidadPeajes;
        this.mismaRuta = false;
    }

    public Viaje(String ciudadOrigen, String ciudadDestino, int distanciaCiudades, Combustible tipoCombustible,
            Vehiculo vehiculo, int cantidadPeajes) {
        this.ciudadOrigen = ciudadOrigen;
        this.ciudadDestino = ciudadDestino;
        this.distanciaCiudades = distanciaCiudades;
        this.tipoCombustible = tipoCombustible;
        this.vehiculo = vehiculo;
        this.cantidadPeajes = cantidadPeajes;
        this.mismaRuta = true;
    }

    public void CalculoDistancia() {
        if (mismaRuta == false) {
            this.distanciaCiudades = kmDestino - kmOrigen;
            JOptionPane.showMessageDialog(null, "La distancia es de: " + distanciaCiudades);
        } else {
            JOptionPane.showMessageDialog(null, "La distancia es de: " + distanciaCiudades);
        }
    }

    public double CalculoCostoCombustible() {
        return vehiculo.CalcularCostoDeCombustible(distanciaCiudades);
    }

    public double CalculoPeajes() {
        if (vehiculo.getPeaje() == Peaje.AutoyCamioneta) {
            double costoPeaje = cantidadPeajes * 800;
            JOptionPane.showMessageDialog(null, "El valor de los peajes seria de: " + costoPeaje);
            return costoPeaje;
        } else {
            double costoPeaje2 = cantidadPeajes * 1000;
            return costoPeaje2;
        }

    }

    public double CalculoCostoTotal() {
        double costoFinal = CalculoCostoCombustible() + CalculoPeajes();
        JOptionPane.showMessageDialog(null, "El costo Total seria de: " + costoFinal);
        return costoFinal;

    }

}
