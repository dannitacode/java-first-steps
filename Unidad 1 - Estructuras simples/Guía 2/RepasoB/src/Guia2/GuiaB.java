package Guia2;
// author @dannita

import java.util.Scanner;

public class GuiaB {

    public static Scanner entrada = new Scanner(System.in);

    public static void mayor() {
        System.out.println("Ingrese el primer numero: ");
        int n1 = entrada.nextInt();
        System.out.println("Ingrese el segundo numero: ");
        int n2 = entrada.nextInt();

        if (n1 > n2) {
            System.out.println(n1 + " es mayor que " + n2 + "\n");
        } else {
            System.out.println(n2 + " es mayor que " + n1 + "\n");
        }
    }

    public static void parOImpar() {
        System.out.println("Ingrese un numero: ");
        int n1 = entrada.nextInt();
        if (n1 % 2 == 0) {
            System.out.println("El numero ingresado es par." + "\n");
        } else {
            System.out.println("El numero ingresado es impar." + "\n");
        }
    }

    public static void clave() {
        entrada.nextLine();
        String correcta = "eureka";
        String clave;
        System.out.println("Ingrese la clave: ");
        do {
            clave = entrada.nextLine();
            if (clave.equals(correcta)) {
                System.out.println("La clave es correcta." + "\n");
            } else {
                System.out.println("La clave es incorrecta. Intente nuevamente.");
            }

        } while (!clave.equals(correcta));
    }

    public static void cadena() {
        String cadena;
        System.out.println("Ingrese una frase o palabra de ocho carácteres: ");
        do {
            cadena = entrada.nextLine();
            if (cadena.length() == 8) {
                System.out.println("Correcto, prosiga." + "\n");
            } else {
                System.out.println("Incorrecto, échele ganas e intente nuevamente.");
            }

        } while (cadena.length() != 8);
    }

    public static void comienzaCon() {
        String frase;
        System.out.println("Ingrese una frase o palabra que comience con la letra 'A': ");
        do {
            frase = entrada.nextLine();
            if (frase.startsWith("a") || frase.startsWith("A")) {
                System.out.println("Correcto, prosiga." + "\n");
            } else {
                System.out.println("Incorrecto, échele ganas e intente nuevamente.");
            }

        } while (!frase.startsWith("a") && !frase.startsWith("A"));
    }

    public static void tipoDeMotor() {
        int tipo;
        System.out.println("Bienvenido.");
        do {
            System.out.println("Ingrese el tipo de motor de bomba que desea para mover fluidos: ");
            tipo = entrada.nextInt();
            switch (tipo) {
                case 1:
                    System.out.println("El valor ingresado corresponde a una bomba de agua.");
                    break;
                case 2:
                    System.out.println("El valor ingresado corresponde a una bomba de gasolina.");
                    break;
                case 3:
                    System.out.println("El valor ingresado corresponde a una bomba de hormigón.");
                    break;
                case 4:
                    System.out.println("El valor ingresado corresponde a una bomba de pasta alimenticia.");
                    break;
                default:
                    System.out.println("No existe un valor válido que incluya ese tipo de bomba.");
            }
        } while (tipo > 4 || tipo < 0);
    }
}
