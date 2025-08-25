package Desafio1;
// author @dannita

public class PrestamoHipotecario {

    private double monto;
    private int plazo;
    private double tasaInteres;
    private double cuotaMensual;

    public PrestamoHipotecario(double monto, int plazo, double tasaInteres) {
        this.monto = monto;
        this.plazo = plazo;
        this.tasaInteres = tasaInteres;
        calcularCuota();
    }

    private void calcularCuota() {
        double interes = calcularInteres();
        cuotaMensual = monto + (interes / plazo);
    }

    private double calcularInteres() {
        double porcentaje;
        if (monto < 5000000) {
            porcentaje = monto * 0.15;
            return monto * tasaInteres + porcentaje;
        } else {
            porcentaje = monto * 0.25;
            return monto * tasaInteres + porcentaje;
        }
    }

    @Override
    public String toString() {
        return "Prestamo Hipotecario: " + "\n Monto:  " + monto + "\n Plazo: " + plazo + "\n Tasa de interes: " + tasaInteres
                + "\n Cuota mensual: " + cuotaMensual + "\n Calculo de interes: " + calcularInteres();
    }

    public void mostrarDetalles() {
        System.out.println(toString());
    }
}
