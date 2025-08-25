package arregloEjercicio1;
// author @dannita

class Arreglo {

    public static void sumarLista(int[] vectorSuma) {
        int suma = 0;
        double promedio = 0;

        for (int i = 0; i < vectorSuma.length; i++) {
            System.out.println("Índice " + i + ": " + vectorSuma[i]);
            suma += vectorSuma[i];
            promedio = (double) suma / vectorSuma.length;
        }
        System.out.println("Suma: " + suma);
        System.out.println("Promedio: " + promedio + "\n");
    }

    public static void buscarMayor(int[][] matrizMayor) {
        int aux = 0;
        System.out.println("Matriz: ");

        for (int f = 0; f < matrizMayor.length; f++) {
            for (int c = 0; c < matrizMayor[f].length; c++) {
                System.out.print(matrizMayor[f][c] + " ");

                if (matrizMayor[f][c] > aux) {
                    aux = matrizMayor[f][c];
                }
            }
            System.out.println();
        }
        System.out.println("Número más grande de la matriz: " + aux + "\n");
    }

    public static void cuentaVocales(String arregloVocales) {
        int contadorVocales = 0;
        System.out.println("Palabra: " + arregloVocales);
        arregloVocales = arregloVocales.toUpperCase();

        for (int f = 0; f < arregloVocales.length(); f++) {
            if (arregloVocales.charAt(f) == 'A' || arregloVocales.charAt(f) == 'E' || arregloVocales.charAt(f) == 'I' || arregloVocales.charAt(f) == 'O' || arregloVocales.charAt(f) == 'U') {
                contadorVocales++;
            }
        }
        System.out.println("Cantidad de vocales: " + contadorVocales + "\n");
    }

    public static void cuentaCaracter(String arreglo, char caracter) {
        int contadorCaracter = 0;
        System.out.println("Arreglo: " + arreglo);
        arreglo = arreglo.toLowerCase();
        String charAString = String.valueOf(caracter).toLowerCase();

        for (int f = 0; f < arreglo.length(); f++) {
            if (arreglo.charAt(f) == caracter) {
                contadorCaracter++;
            }
        }
        System.out.println("Cantidad de veces que se repite el carácter '" + caracter + "': " + contadorCaracter + "\n");
    }
}
