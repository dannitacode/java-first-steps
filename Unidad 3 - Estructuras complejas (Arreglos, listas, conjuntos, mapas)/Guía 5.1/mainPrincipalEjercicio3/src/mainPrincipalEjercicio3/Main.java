package mainPrincipalEjercicio3;
// author @dannita

import java.util.Scanner;

class Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = 10;
        int[] vectorValores = new int[n];
        int repetido = 0;
        boolean nro = false;

        for (int i = 0; i < vectorValores.length; i++) {
            vectorValores[i] = (int) (Math.random() * 10);
        }

        while (!nro) {

            System.out.println("Ingrese un numero (1-10) para buscar en el arreglo: ");
            int numero = sc.nextInt();
            while (numero > 10 || numero < 0) {
                if (numero > 10 || numero < 0) {
                    System.out.println("Por favor, ingrese un numero que respete el rango establecido.");
                    numero = sc.nextInt();
                }
            }
            for (int i = 0; i < vectorValores.length; i++) {
                if (vectorValores[i] == numero) {
                    System.out.println("El número " + numero + " se encontró en el índice " + i + " del arreglo.");
                    repetido++;
                    nro = true;
                }
            }

            if (!nro) {
                System.out.println("\nEl número " + numero + " no se encontró en el arreglo, intente nuevamente.");
            }
        }
        System.out.println("El número se repitió " + repetido + " vez/veces en el arreglo.");

    }

}
