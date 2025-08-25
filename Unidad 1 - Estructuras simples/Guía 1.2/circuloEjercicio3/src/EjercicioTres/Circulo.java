package EjercicioTres;
// author @dannita

public class Circulo {

    private double radio;

    public Circulo(double radio) {
        this.radio = radio;
    }

    public double getRadio() {
        return radio;
    }

    public double calcularArea() {
        return Math.PI * Math.pow(radio, 2);
    }

    public double calcularPerimetro() {
        return 2 * radio * Math.PI;
    }

    @Override
    public String toString() {
        return "-------Círculo-------" + "\n Radio: " + getRadio() + "\n Area: " + calcularArea() + "\n Perimetro: " + calcularPerimetro();
    }

}
