package EjercicioDiez;
// author @dannita

public class Pensador {

    private int numeroInvertido;
    private int numeroAInvertir;
    private int buscarParAnterior;
    private int buscarParPosterior;
    private int buscarPrimerDigito;
    private int buscarUltimoDigito;

    public Pensador(int numeroAInvertir, int buscarParAnterior, int buscarParPosterior, int buscarPrimerDigito, int buscarUltimoDigito) {
        this.numeroAInvertir = numeroAInvertir;
        this.buscarParAnterior = buscarParAnterior;
        this.buscarParPosterior = buscarParPosterior;
        this.buscarPrimerDigito = buscarPrimerDigito;
        this.buscarUltimoDigito = buscarUltimoDigito;
    }

    public int getNumeroInvertido() {
        return numeroInvertido;
    }

    public int getNumeroAInvertir() {
        return numeroAInvertir;
    }

    public int getBuscarParAnterior() {
        return buscarParAnterior;
    }

    public int getBuscarParPosterior() {
        return buscarParPosterior;
    }

    public int getBuscarPrimerDigito() {
        return buscarPrimerDigito;
    }

    public int getBuscarUltimoDigito() {
        return buscarUltimoDigito;
    }

    public int invertir() {
        int numeroInvertido = 0;
        int numeroAInvertir = this.numeroAInvertir;
        while (numeroAInvertir != 0) {
            numeroInvertido = numeroInvertido * 10 + numeroAInvertir % 10;
            numeroAInvertir /= 10;
        }
        return (numeroAInvertir < 0) ? -numeroInvertido : numeroInvertido;
    }

    public int parAntes() {
        int buscarParAnterior = this.buscarParAnterior;
        buscarParAnterior = Math.abs(buscarParAnterior);
        if (buscarParAnterior % 2 == 0) {
            return buscarParAnterior -= 2;
        } else {
            return buscarParAnterior -= 1;
        }
    }

    public int parPosterior() {
        int buscarParPosterior = this.buscarParPosterior;
        buscarParPosterior = Math.abs(buscarParPosterior);
        if (buscarParPosterior % 2 == 0) {
            return buscarParPosterior += 2;
        } else {
            return buscarParPosterior += 1;
        }
    }

    public int primerDigito() {
        int buscarPrimerDigito = this.buscarPrimerDigito;
        buscarPrimerDigito = Math.abs(buscarPrimerDigito);
        while (buscarPrimerDigito >= 10) {
            buscarPrimerDigito /= 10;
        }
        return buscarPrimerDigito;
    }

    public int ultimoDigito() {
        int buscarUltimoDigito = this.buscarUltimoDigito;
        buscarUltimoDigito = Math.abs(buscarUltimoDigito);
        buscarUltimoDigito %= 10;
        return buscarUltimoDigito;
    }

    @Override
    public String toString() {
        return "El número a invertir es: " + this.numeroAInvertir + "\nNúmero invertido: " + this.invertir() + "\n\nEl par anterior del número " + this.buscarParAnterior + " es: " + this.parAntes() + "\nEl par posterior del número " + this.buscarParPosterior + " es: " + this.parPosterior() + "\n\nEl primer dígito del número " + this.buscarPrimerDigito + " es: " + this.primerDigito() + "\nEl último dígito del número " + this.buscarUltimoDigito + " es: " + this.ultimoDigito();
    }
}
