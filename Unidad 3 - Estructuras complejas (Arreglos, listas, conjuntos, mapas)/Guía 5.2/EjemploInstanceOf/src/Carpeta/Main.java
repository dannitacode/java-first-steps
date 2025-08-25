package Carpeta;
// author @dannita

public class Main {

    public static void main(String[] args) {

        Object objeto = new Circulo();
        comprobar(objeto);
    }

    public static void comprobar(Object objeto) {
        if (objeto instanceof FiguraGeometrica) {
            System.out.println("Es una figura geometrica.");
        } else {
            System.out.println("No es una figura geométrica.");
        }
    }
}
