package viajeEjercicioExtra2;
// author @MatiasHauria

public class Main {

    public static void main(String[] args) throws Exception {
        Combustible Gnc = new GNC(400, "Gnc");
        Vehiculo auto1 = new Auto("Fiat", "PDC-293", Gnc, "Blanco");
        Viaje viaje1 = new Viaje("San Luis", "San Jeronimo", 200, Gnc, auto1, 2);
        viaje1.CalculoDistancia();
        viaje1.CalculoPeajes();
        viaje1.CalculoCostoCombustible();
        viaje1.CalculoCostoTotal();
    }
}
