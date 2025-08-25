package EjercicioNueve;
// author @dannita

public class Fecha {

    private int dia;
    private int mes;
    private int año;

    public Fecha(int dia, int mes, int año) {
        this.dia = dia;
        this.mes = mes;
        this.año = año;
    }

    public int getAño() {
        return año;
    }

    public boolean esBisiesto() {
        return (this.año % 4 == 0 && this.año % 100 != 0) || (this.año % 400 == 0);
    }

    public int calcularAños(Fecha fecha2) {
        return Math.abs(this.año - fecha2.getAño());
    }

    public String toString(Fecha fecha2) {
        return "¿Es bisiesto el año " + getAño() + " de la primera fecha?: " + (esBisiesto() ? "Sí" : "No") + "\n¿Es bisiesto el año " + fecha2.getAño() + " de la segunda fecha?: " + (fecha2.esBisiesto() ? "Sí" : "No") + "\n¿Cuántos años pasaron entre la primera y la segunda fecha?: " + calcularAños(fecha2) + " años";
    }
}
