package Guia2;
// author @dannita

import java.util.Scanner;

public class GuiaA {

    public static Scanner entrada = new Scanner(System.in);

    public static void suma() {
        System.out.println("Ingrese el primer numero: ");
        int n1 = entrada.nextInt();
        System.out.println("Ingrese el segundo numero: ");
        int n2 = entrada.nextInt();
        int suma = n1 + n2;
        System.out.println("La suma de ambos numeros es: " + suma + "\n");
    }

    public static void nombre() {
        entrada.nextLine();
        System.out.println("¿Cómo es su nombre?");
        String nombre = entrada.nextLine();
        System.out.println("Bienvenid@, " + nombre + "\n");
    }

    public static void frase() {
        System.out.println("Ingrese una frase: ");
        String frase = entrada.nextLine();
        String mayuscula = frase.toUpperCase();
        System.out.println("Frase en mayúsculas: " + mayuscula);
        String minuscula = frase.toLowerCase();
        System.out.println("Frase en minúsculas: " + minuscula + "\n");
    }

    public static void celsiusAFahrenheit() {
        System.out.println("Ingrese la temperatura del día en formato Celsius: ");
        double celsius = entrada.nextDouble();
        double fahrenheit = 32 + ((9 * celsius) / 5);
        System.out.println("La temperatura a formato Fahrenheit es: " + fahrenheit + "\n");
    }

    public static void numero() {
        System.out.println("Ingrese un numero: ");
        int numero = entrada.nextInt();
        numero = Math.abs(numero);
        System.out.println("El doble del numero ingresado es: " + Math.pow(numero, 2));
        System.out.println("El tiple del numero ingresado es: " + Math.pow(numero, 3));
        System.out.println("La raíz cuadrada del numero ingresado es: " + Math.sqrt(numero));

    }
}
