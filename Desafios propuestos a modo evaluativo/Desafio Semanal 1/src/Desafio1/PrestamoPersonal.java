package Desafio1;
// author @dannita

public class PrestamoPersonal {

    private double monto;
    private int plazo;
    private double tasaInteres;
    private double cuotaMensual;

    public PrestamoPersonal(double monto, int plazo, double tasaInteres) {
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
        return (monto * tasaInteres) / 100;
    }

    @Override
    public String toString() {
        return "Prestamo Personal: " + "\n Monto:  " + monto + "\n Plazo: " + plazo + "\n Tasa de interes: " + tasaInteres
                + "\n Cuota mensual: " + cuotaMensual + "\n Calculo de interes: " + calcularInteres();
    }

    public void mostrarDetalles() {
        System.out.println(toString());
    }
}
