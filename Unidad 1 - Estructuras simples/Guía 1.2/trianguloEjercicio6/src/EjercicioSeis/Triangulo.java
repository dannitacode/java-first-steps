package EjercicioSeis;
// author @dannita

public class Triangulo {

    private double ladoA, ladoB, ladoC;

    public Triangulo(double ladoA, double ladoB, double ladoC) {
        this.ladoA = ladoA;
        this.ladoB = ladoB;
        this.ladoC = ladoC;
    }

    public double getLadoA() {
        return ladoA;
    }

    public double getLadoB() {
        return ladoB;
    }

    public double getLadoC() {
        return ladoC;
    }

    public boolean esUnTriangulo() {
        return (ladoA + ladoB > ladoC && ladoA + ladoC > ladoB && ladoB + ladoC > ladoA);

    }

    public String tipoTriangulo() {
        if (!esUnTriangulo()) {
            return "No. Con esas medidas no puede representar un triángulo.";
        }

        if (ladoA == ladoB && ladoB == ladoC) {
            return "Es un triángulo equilatero.";
        } else if (ladoA == ladoB || ladoB == ladoC || ladoC == ladoA) {
            return "Es un triángulo isósceles.";
        } else {
            return "Es un triángulo escaleno.";
        }

    }
    
    /*
    * Primeros acercamientos con cadenas formateadas.
    * Fuente de aprendizaje: https://youtu.be/niVZZId-rns
    */
    
    @Override
    public String toString() {

        if (!esUnTriangulo()) {
            return String.format("Lado A: %.1f \nLado B: %.1f \nLado C: %.1f \n¿Es un triángulo?: %s", this.ladoA, this.ladoB, this.ladoC, (esUnTriangulo() ? "Sí" : "No"));

        }
        return String.format("Lado A: %.1f \nLado B: %.1f \nLado C: %.1f \n¿Es un triángulo?: %s \nTipo de triángulo: %s", this.ladoA, this.ladoB, this.ladoC, (esUnTriangulo() ? "Sí" : "No"), tipoTriangulo());
    }
}
