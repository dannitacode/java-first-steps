package EjercicioDos;
// author @dannita

public class Cuadrilatero {

    private int alto;
    private int largo;

    public Cuadrilatero(int alto, int largo) {
        this.alto = alto;
        this.largo = largo;
    }

    public void setAlto(int alto) {
        this.alto = alto;
    }

    public void setLargo(int largo) {
        this.largo = largo;
    }

    public int getAlto() {
        return alto;
    }

    public int getLargo() {
        return largo;
    }

    public int calcularPerimetro() {
        return 2 * largo + 2 * alto;
    }

    public int calcularArea() {
        return largo * alto;
    }

    public boolean esUnCuadrado() {
        return largo == alto;
    }

    @Override
    public String toString() {

        if (esUnCuadrado()) {
            return "---Cuadrilátero con medidas iguales---" + "\n Alto: " + getAlto() + "\n Largo: " + getLargo() + "\n Perímetro: " + calcularPerimetro() + "\n Area: " + calcularArea() + "\n ¿Es un cuadrado?: " + (esUnCuadrado() ? "Sí" : "No");

        }
        return "---Cuadrilátero con medidas diferentes---" + "\n Alto: " + getAlto() + "\n Largo: " + getLargo() + "\n Perímetro: " + calcularPerimetro() + "\n Area: " + calcularArea() + "\n ¿Es un cuadrado?: " + (esUnCuadrado() ? "Sí" : "No");
    }
}
