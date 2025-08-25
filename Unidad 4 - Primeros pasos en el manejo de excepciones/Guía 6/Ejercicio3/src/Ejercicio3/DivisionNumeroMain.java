package Ejercicio3;
// author @dannita

import java.util.Scanner;

public class DivisionNumeroMain {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Número 1: ");
        String n1 = sc.nextLine();
        System.out.println("Número 2: ");
        String n2 = sc.nextLine();
        int num1 = Integer.parseInt(n1);
        int num2 = Integer.parseInt(n2);
        int resultado = num1 / num2;
        System.out.println("Resultado: " + resultado);
    }
}
