package mainPrincipalEjercicio7;
// author @dannita

import java.util.Scanner;

class Interna {

    static Scanner entrada = new Scanner(System.in);
    static int count = 0;
    static int pos1;
    static int pos2;
    static int pos3;
    static int pos4;
    static int pos5;
    static int pos6;
    static int pos7;
    static int pos8;
    static int pos9;
    static boolean aux = false;
    static int fl;
    static int cl;

    static void cargaGrande(int[][] M) {
        for (int f = 0; f < M.length; f++) {
            for (int c = 0; c < M[f].length; c++) {
                M[f][c] = (int) (Math.random() * 90) + 10;
            }
        }
    }

    static void muestraGrande(int[][] M) {
        System.out.println("Matriz 10x10 generada: ");
        for (int f = 0; f < M.length; f++) {
            for (int c = 0; c < M[f].length; c++) {
                System.out.print(M[f][c] + " ");
            }
            System.out.println();
        }
    }

    static void cargaPequeña(int[][] P) {
        int numero;
        System.out.println("Ahora armemos la matriz pequeña 3x3.");
        for (int f = 0; f < P.length; f++) {
            for (int c = 0; c < P[f].length; c++) {
                do {
                    System.out.printf("Ingrese los valores en la posición [%d][%d]: ", f, c);
                    numero = entrada.nextInt();
                    if (numero < 10 || numero > 99) {
                        System.out.println("Error. El número tiene que ser de entre 10 y 99.");
                    }

                } while (numero < 10 || numero > 99);

                P[f][c] = numero;
            }
        }
    }

    static void muestraPequeña(int[][] P) {
        System.out.println("Matriz 3x3 generada: ");
        for (int f = 0; f < P.length; f++) {
            for (int c = 0; c < P[f].length; c++) {
                System.out.print(P[f][c] + " ");
            }
            System.out.println();
        }
    }

    static void comprobacion(int[][] P, int[][] M) { // My mind will explote.
        for (int f = 0; f < M.length; f++) {
            for (int c = 0; c < M[f].length - 2; c++) {
                if (P[0][0] == M[f][c]) {
                    pos1 = M[f][c];
                    if (P[0][1] == M[f][c + 1]) {
                        pos2 = M[f][c + 1];
                        if (P[0][2] == M[f][c + 2]) {
                            pos3 = M[f][c + 2];
                            if (P[1][0] == M[f + 1][c]) {
                                pos4 = M[f + 1][c];
                                if (P[1][1] == M[f + 1][c + 1]) {
                                    pos5 = M[f + 1][c + 1];
                                    if (P[1][2] == M[f + 1][c + 2]) {
                                        pos6 = M[f + 1][c + 2];
                                        if (P[2][0] == M[f + 2][c]) {
                                            pos7 = M[f + 2][c];
                                            if (P[2][1] == M[f + 2][c + 1]) {
                                                pos8 = M[f + 2][c + 1];
                                                if (P[2][2] == M[f + 2][c + 2]) {
                                                    pos9 = M[f + 2][c + 2];
                                                    aux = true;
                                                    if (P[0][0] == M[f][c]) {
                                                        fl = f;
                                                        cl = c;
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }

        if (aux) {
            System.out.printf("La matriz P se encuentra contenida en M. La misma comienza en la fila [%d] de la columna [%d]\n", fl, cl);
        } else {
            System.out.print("La matriz P no se encuentra contenida en M.");
        }
    }

}
