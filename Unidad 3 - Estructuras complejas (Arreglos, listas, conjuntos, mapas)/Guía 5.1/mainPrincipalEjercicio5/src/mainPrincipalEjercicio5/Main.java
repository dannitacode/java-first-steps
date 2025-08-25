package mainPrincipalEjercicio5;
// author @dannita

class Main {

    public static void main(String[] args) {

        /*En un nuevo proyecto, en el método main de su clase principal, se pide realice un algoritmo que
compruebe si una matriz dada es anti simétrica. Se dice que una matriz A es anti simétrica cuando
ésta es igual a su propia traspuesta, pero cambiada de signo. Es decir, A es anti simétrica si A = -
AT. La matriz traspuesta de una matriz A se denota por AT y se obtiene cambiando sus filas por
columnas (o viceversa).*/
        int[][] matriz = new int[][]{
            {0, -2, 4},
            {2, 0, 2},
            {-4, -2, 0}
        };

        boolean aux = false;

        System.out.println("Matriz original: ");
        for (int[] f : matriz) {
            for (int c : f) {
                System.out.print(c + " ");
            }
            System.out.println();
        }

        System.out.println("\nMatriz traspuesta: ");
        for (int f = 0; f < matriz.length; f++) {
            for (int c = 0; c < matriz[f].length; c++) {
                System.out.print(matriz[c][f] + " ");
            }
            System.out.println();
        }
        System.out.println();

        for (int f = 0; f < matriz.length; f++) {
            for (int c = 0; c < matriz[f].length; c++) {
                if (matriz[f][c] != -matriz[c][f]) {
                    aux = true;
                }
            }
        }

        if (aux) {
            System.out.println("La matriz no es anti-simétrica.");
        } else {
            System.out.println("La matriz es anti-simétrica.");
        }

    }
}
