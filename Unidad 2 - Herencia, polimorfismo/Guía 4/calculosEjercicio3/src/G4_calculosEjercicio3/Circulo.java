package G4_calculosEjercicio3;
// author @dannita

public class Circulo implements CalculosFormas {

    private double area;
    private double diametro;
    private double perimetro;
    private double radio;

    public Circulo(double d, double r) {
        diametro = d;
        radio = r;
    }

    @Override
    public double calcularArea() {
        area = CalculosFormas.PI * Math.pow(radio, 2);
        return area;
    }

    @Override
    public double calcularPerimetro() {
        perimetro = CalculosFormas.PI * diametro;
        return perimetro;
    }

    @Override
    public String toString() {
        return String.format("---Circulo---\nRadio: %.1f cm \nÀrea: %.2f cm \nPerímetro: %.2f cm", radio, calcularArea(), calcularPerimetro());
    }

}
