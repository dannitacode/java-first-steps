package Guia2;
// author @dannita

import java.util.Scanner;

public class GuiaC {

    public static Scanner entrada = new Scanner(System.in);

    public static void nota() {
        double nota;
        System.out.println("Ingrese la calificación del alumno: ");
        do {
            nota = entrada.nextDouble();
            if (nota < 0 || nota > 10) {
                System.out.println("No es una calificación válida. Inténtelo nuevamente.");
            } else {
                System.out.println("Bien, prosíga." + "\n");
            }
        } while (nota < 0 || nota > 10);
    }

    public static void limite() {
        int limite;
        int numero;
        int suma = 0;

        System.out.println("Ingrese un valor positivo que sirve como límite de suma: ");
        limite = entrada.nextInt();
        System.out.println("Ahora ingrese valores positivos para sumarlos: ");
        while (true) {
            numero = entrada.nextInt();

            if (numero >= limite) {
                System.out.println("No puede ingresar ese valor, intente con uno más pequeño.");
                continue; // Salto a la siguiente iteración del bucle.
            }
            if (suma + numero > limite) {
                System.out.println("No puede ingresar ese valor porque la suma superaría el límite, intente con uno más pequeño.");
                continue;
            }
            suma += numero;

            if (suma < limite) {
                System.out.println("Suma acumulada: " + suma + ". Aún puede ingresar más valores: ");
            } else {
                System.out.println("Ya no puede ingresar más valores.");
                System.out.println("Suma acumulada: " + suma + "\n");
                break;
            }
        }
    }

    public static void calculadora() {
        double n1;
        double n2;
        int opcion;
        String opcionSalida;

        System.out.println("Ingrese el primer numero: ");
        n1 = entrada.nextDouble();
        System.out.println("Ingrese el segundo numero: ");
        n2 = entrada.nextDouble();

        do {
            System.out.println("Escoja alguna de estas opciones de calculo para ambos numeros: ");
            System.out.println("1. Sumar" + "\n2. Restar" + "\n3. Multiplicar" + "\n4. Dividir" + "\n5. Salir");
            opcion = entrada.nextInt();

            switch (opcion) {
                case 1:
                    System.out.println("La suma entre ambos números es: " + (n1 + n2));
                    break;
                case 2:
                    System.out.println("La resta entre ambos números es: " + (n1 - n2));
                    break;
                case 3:
                    System.out.println("La multiplicación entre ambos números es: " + (n1 * n2));
                    break;
                case 4:
                    System.out.println("La división entre ambos números es: " + (n1 / n2));
                    break;
                case 5:
                    entrada.nextLine();
                    while (true) {
                        System.out.println("¿Está seguro de que desea salir?");
                        opcionSalida = entrada.nextLine();

                        if (opcionSalida.startsWith("S") || opcionSalida.startsWith("s")) {
                            System.out.println("Gracias por usar nuestra calculadora." + "\n");
                            return;

                        } else if (opcionSalida.startsWith("N") || opcionSalida.startsWith("n")) {
                            break;

                        } else {
                            System.out.println("Opción no válida." + "\n");
                        }
                    }
                    break;

                default:
                    System.out.println("Opcion no válida.");
            }

        } while (true);
    }

    public static void sumaYSuma() {
        int numero;
        int suma = 0;

        System.out.println("Ingrese numeros para sumarlos: ");
        for (int i = 0; i < 20; i++) {
            numero = entrada.nextInt();
            if (numero == 0) {
                System.out.println("Se capturó el número 0, no podrá seguir." + "\n");
                break;
            }

            if (numero < 0) {
                System.out.println("No puede sumar con números negativos.");
                continue;
            }

            suma += numero;
        }
        System.out.println("El programa ha finalizado. ");
        System.out.println("Suma acumulada: " + suma + "\n");
    }

    public static void dispositivo() {
        String cadenas;
        int correctas = 0;
        int incorrectas = 0;

        System.out.println("Ingrese cadenas de texto (o &&&&& para finalizar). ");
        System.out.println("Las cadenas de texto deben de tener un máximo de 5 carácteres y deben comenzar con 'X' y finalizar con 'O': ");
        while (true) {
            cadenas = entrada.nextLine();

            if (cadenas.equals("&&&&&")) {
                System.out.println("El programa ha finalizado. " + "\n");
                break;
            }

            if ((cadenas.length() == 5) && (cadenas.substring(0, 1).equalsIgnoreCase("X") && cadenas.substring(4, 5).equalsIgnoreCase("O"))) {
                correctas++;
            } else {
                incorrectas++;
            }
        }

        System.out.println("Cantidad de lecturas correctas recibidas: " + correctas);
        System.out.println("Cantidad de lecturas incorrectas recibidas: " + incorrectas + "\n");
    }

    public static void cuadradito() {
        int asteriscos;
        int i = 0;

        System.out.println("Inserte un valor, lo utilizaré para saber bien la medida del cuadrado construido bajo asteriscos: ");
        asteriscos = entrada.nextInt();
        while (i < asteriscos) {
            System.out.print("*");
            i++;
        }
        System.out.println();

        i = 0;
        while (i < asteriscos - 2) {
            System.out.print("*");

            int j = 0;
            while (j < asteriscos - 2) {
                System.out.print(" ");
                j++;
            }
            System.out.println("*");
            i++;
        }

        i = 0;
        while (i < asteriscos) {
            System.out.print("*");
            i++;
        }
        System.out.println();
    }

    public static void numerosYAsteriscos() {
        int numeros;
        int i = 0;

        System.out.println("Ingrese 4 numeros comprendidos entre 1 y 20: ");
        while (i < 4) {
            numeros = entrada.nextInt();

            if (numeros >= 1 && numeros <= 20) {
                System.out.print(numeros);
                for (int j = 0; j < numeros; j++) {
                    System.out.print("*");
                }
                i++;
                System.out.println();

            } else {
                System.out.println("Error. Ingrese números comprendidos entre 1 y 20.");
            }

        }

    }

}
