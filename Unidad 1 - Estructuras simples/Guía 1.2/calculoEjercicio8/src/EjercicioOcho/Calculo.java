package EjercicioOcho;
// author @dannita

public class Calculo {

    private int numeroPrimoOCompuesto;
    private int valorAbs;
    private int coeficienteA, coeficienteB, coeficienteC;

    public Calculo(int numeroPrimoOCompuesto, int valorAbs, int coeficienteA, int coeficienteB, int coeficienteC) {
        this.numeroPrimoOCompuesto = numeroPrimoOCompuesto;
        this.valorAbs = valorAbs;
        this.coeficienteA = coeficienteA;
        this.coeficienteB = coeficienteB;
        this.coeficienteC = coeficienteC;
    }

    public int getNumeroPrimoOCompuesto() {
        return numeroPrimoOCompuesto;
    }

    public int getValorAbs() {
        return valorAbs;
    }

    public int getCoeficienteA() {
        return coeficienteA;
    }

    public int getCoeficienteB() {
        return coeficienteB;
    }

    public int getCoeficienteC() {
        return coeficienteC;
    }

    public boolean esPrimo() {
        int numero = this.numeroPrimoOCompuesto;

        if (numero == 1) {
            return false;
        } else if (numero == 2) {
            return true;
        } else {
            for (int i = 2; i < numero; i++) {
                if (numero % i == 0) {
                    return false;
                }
            }
        }
        return true;
    }

    public int valorAbsoluto() {
        int numero2 = this.valorAbs;

        if (numero2 < 0) {
            return numero2 = numero2 * -1;
        }
        return numero2;
    }

    public String calcularRaices() {
        StringBuilder stringResultado = new StringBuilder();
        int a = this.coeficienteA;
        int b = this.coeficienteB;
        int c = this.coeficienteC;

        if (a == 0) {
            return "El coeficiente 'a' no puede ser 0.";
        }
        double discriminante = b * b - 4 * a * c;
        if (discriminante > 0) {
            stringResultado.append("Como el discriminante es igual a ").append(discriminante).append(", la ecuación contiene dos raíces reales diferentes.\n");
            double x1 = (-b + Math.sqrt(discriminante)) / (2 * a);
            double x2 = (-b - Math.sqrt(discriminante)) / (2 * a);
            stringResultado.append("La primera raíz es: ").append(x1).append("\n");
            stringResultado.append("La segunda raíz es: ").append(x2).append("\n");

        } else if (discriminante == 0) {
            stringResultado.append("Como el discriminante es igual a ").append(discriminante).append(", la ecuación contiene una raíz real doble.\n");
            double x = -b / (2 * a);
            stringResultado.append("Su raiz doble es: ").append(x).append("\n");

        } else {
            stringResultado.append("Como el discriminante es negativo, es decir ").append(discriminante).append(", no contiene raíces reales.\n");

        }
        return stringResultado.toString();
    }

    @Override
    public String toString() {
        return "¿El numero " + this.numeroPrimoOCompuesto + " es primo?: " + (esPrimo() ? "Sí, es primo." : "No, es compuesto.") + "\n¿Cuál es el valor absoluto de " + this.valorAbs + "?: " + this.valorAbsoluto() + "\nDado los coeficientes " + this.coeficienteA + ", " + this.coeficienteB + ", " + this.coeficienteC + ", " + "¿cuáles son sus raíces?: " + this.calcularRaices();
    }
}
