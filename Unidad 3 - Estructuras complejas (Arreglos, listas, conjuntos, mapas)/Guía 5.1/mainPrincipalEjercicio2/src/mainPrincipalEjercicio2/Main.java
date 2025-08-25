package mainPrincipalEjercicio2;
// author @dannita

class Main {

    public static void main(String[] args) {

        int[] vectorEnteros = new int[100];

        for (int i = 1; i < vectorEnteros.length; i++) {
            vectorEnteros[i] = 100 - i;
        }

        for (int i = 1; i < vectorEnteros.length; i++) {
            System.out.print(vectorEnteros[i] + " ");
        }
    }

}
