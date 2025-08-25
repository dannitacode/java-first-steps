package G4_calculosEjercicio3;
// author @dannita

public class Rectangulo implements CalculosFormas {

    private int base;
    private int altura;

    public Rectangulo(int b, int a) {
        base = b;
        altura = a;
    }

    @Override
    public double calcularArea() {
        return base * altura;
    }

    @Override
    public double calcularPerimetro() {
        return (base + altura) * 2;
    }

    @Override
    public String toString() {
        return String.format("---Rectángulo--- \nBase: %d cm \nAltura: %d cm \nÀrea: %.1f cm \nPerímetro: %.2f cm", base, altura, calcularArea(), calcularPerimetro());
    }

}
