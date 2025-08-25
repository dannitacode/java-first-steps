package Ejercicio5;
// author @dannita

import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int intentos = 0;
        int numero;
        int numeroAleatorio = (int) (Math.random() * 500) + 1;
        System.out.println("Juego de adivinanzas. Un número cae del cielo y usted tiene que adivinar qué numero cayó...");
        try {
            do {
                System.out.println("¡Adivine el número!: ");
                numero = sc.nextInt();
                if (numero > numeroAleatorio) {
                    System.out.println("Mmmm, su número es más grande del que cayó. Inténtelo nuevamente.");
                    intentos++;
                } else if (numero < numeroAleatorio) {
                    System.out.println("Mmmm, su número es más pequeño del que cayó. Inténtelo nuevamente.");
                    intentos++;
                } else if (numero == numeroAleatorio) {
                    System.out.println("¡Usted ha adivinado el número! El número es: " + numeroAleatorio);
                    intentos++;
                }
            } while (numero != numeroAleatorio);
            System.out.println("Cantidad de intentos: " + intentos);
        } catch (InputMismatchException ime) {
            intentos++;
            System.out.println(ime.fillInStackTrace());
            System.out.println("Cantidad de intentos: " + intentos);
        }
    }
}
