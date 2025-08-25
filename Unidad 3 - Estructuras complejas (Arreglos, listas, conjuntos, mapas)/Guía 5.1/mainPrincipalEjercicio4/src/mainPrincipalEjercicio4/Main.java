package mainPrincipalEjercicio4;
// author @dannita

class Main {

    public static void main(String[] args) {
        int[][] matriz = new int[4][4];

        for (int f = 0; f < matriz.length; f++) {
            for (int c = 0; c < matriz[f].length; c++) {
                matriz[f][c] = (int) (Math.random() * 10);
            }
        }

        System.out.println("Matriz original: ");
        for (int f = 0; f < matriz.length; f++) {
            for (int c = 0; c < matriz[f].length; c++) {
                System.out.print(matriz[f][c] + " ");
            }
            System.out.println();
        }
        System.out.println();

        System.out.println("Matriz traspuesta: ");
        for (int f = 0; f < matriz.length; f++) {
            for (int c = 0; c < matriz[f].length; c++) {
                System.out.print(matriz[c][f] + " ");
            }
            System.out.println();
        }

    }

}
