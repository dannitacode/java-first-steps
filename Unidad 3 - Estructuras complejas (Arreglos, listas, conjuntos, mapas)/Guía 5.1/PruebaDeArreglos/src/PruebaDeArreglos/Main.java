package PruebaDeArreglos;
// author @dannita

public class Main {

    public static void main(String[] args) {

        // Arreglo
        int[] arreglo = {10, 20, 30};

        for (int i = 0; i < arreglo.length; i++) {
            System.out.println("Índice " + i + ": " + arreglo[i]);
        }

        for (int i = 0; i < arreglo.length; i++) {
            arreglo[i] = arreglo[i] + 1;
        }

        for (int fila : arreglo) {
            System.out.println(fila);
        }

        // Matriz
        int[][] matriz = {
            {1, 2, 3},
            {4, 5, 6}
        };

        for (int f = 0; f < matriz.length; f++) {

            for (int c = 0; c < matriz[f].length; c++) {
                System.out.println("Matriz[" + f + "] [" + c + "]: " + matriz[f][c]);
            }
        }

        for (int f = 0; f < matriz.length; f++) {

            for (int c = 0; c < matriz[f].length; c++) {
                matriz[f][c] = matriz[f][c] + 1;
            }
        }

        for (int[] fila : matriz) {
            for (int valor : fila) {
                System.out.println(valor);
            }
        }

        int[] vector = new int[3];

        for (int i = 0; i < vector.length; i++) {
            vector[i] = 0;
        }

        for (int i = 0; i < vector.length; i++) {
            System.out.println(vector[i]);
        }

        Estudiantes[] est = new Estudiantes[2];

        Estudiantes p = new Estudiantes("Maira", "Rotte", 20);
        Estudiantes p1 = new Estudiantes("Juan", "Díaz", 30);
        est[0] = p;
        est[1] = p1;

        for (Estudiantes estu : est) {
            System.out.println(estu);
        }

    }
}
