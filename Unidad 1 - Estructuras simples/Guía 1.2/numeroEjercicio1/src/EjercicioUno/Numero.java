package EjercicioUno;
// author @dannita

public class Numero {

    private int number;

    public Numero(int number) {
        this.number = number;
    }

    public boolean esPar() {
        return number % 2 == 0;
    }

    public boolean esPositivo() {
        return number >= 0;
    }

    public boolean esMultiploDe(int valor) {
        return number / valor == 0;
    }

    /* Operadores ternarios en línea 27. 
    *  Fuente de aprendizaje: https://youtu.be/Eyk2dZDRE8w
     */
    @Override
    public String toString() {
        return "Numero escogido: " + number + "\n¿Es par?: " + (esPar() ? "Sí" : "No") + "\n¿Es positivo?: " + (esPositivo() ? "Sí" : "No") + "\n¿Es múltiplo de 3?: " + (esMultiploDe(3) ? "Sí" : "No");
    }

}
