package mainPrincipalEjercicio6;
// author @dannita

import java.util.Scanner;

class Cuadrado {

    static Scanner sc = new Scanner(System.in);
    static int numero = 0;
    static int sumaDiagonal1;
    static int sumaDiagonal2;
    static int sumaFila0;
    static int sumaFila1;
    static int sumaFila2;
    static int sumaColumna0;
    static int sumaColumna1;
    static int sumaColumna2;

    /* 
    Un cuadrado mágico 3 x 3 es una matriz 3 x 3 formada por números del 1 al 9 donde la suma
de sus filas, sus columnas y sus diagonales son idénticas. Crear un programa que permita introducir
un cuadrado por teclado y determine si este cuadrado es mágico o no. El programa deberá
comprobar que los números introducidos son correctos, es decir, están entre el 1 y el 9.
     */
    static void ingresos(int[][] matriz) {
        System.out.println("Matriz 3 x 3.");

        while (numero < 1 || numero > 9) {
            for (int f = 0; f < matriz.length; f++) {
                for (int c = 0; c < matriz[f].length; c++) {
                    do {
                        System.out.printf("Introduzca el numero en la posición [%d] [%d]", f, c);
                        numero = sc.nextInt();
                        if (numero < 1 || numero > 9) {
                            System.out.println("ERROR: El número tiene que ser mayor que 1 y menor que 9.");
                        }
                    } while (numero < 1 || numero > 9);

                    matriz[f][c] = numero;
                }
            }
        }
    }

    static void muestra(int[][] matriz) {
        System.out.println();
        for (int f = 0; f < matriz.length; f++) {
            for (int c = 0; c < matriz[f].length; c++) {
                System.out.print(matriz[f][c] + " ");
            }
            System.out.println();
        }
        System.out.println();
    }

    static void suma(int[][] matriz) {
        sumaFila0 = matriz[0][0] + matriz[0][1] + matriz[0][2];
        sumaFila1 = matriz[1][0] + matriz[1][1] + matriz[1][2];
        sumaFila2 = matriz[2][0] + matriz[2][1] + matriz[2][2];

        sumaColumna0 = matriz[0][0] + matriz[1][0] + matriz[2][0];
        sumaColumna1 = matriz[0][1] + matriz[1][1] + matriz[2][1];
        sumaColumna2 = matriz[0][2] + matriz[1][2] + matriz[2][2];

        sumaDiagonal1 = matriz[0][0] + matriz[1][1] + matriz[2][2];
        sumaDiagonal2 = matriz[0][2] + matriz[1][1] + matriz[2][0];

        if (sumaFila0 == sumaFila1 && sumaFila1 == sumaFila2 && sumaColumna0 == sumaColumna1 && sumaColumna1 == sumaColumna2 && sumaDiagonal1 == sumaDiagonal2 && sumaDiagonal1 == sumaFila0) {
            System.out.println("Es un cuadrado mágico.");
        } else {
            System.out.println("No es un cuadrado mágico.");
        }
    }
}
