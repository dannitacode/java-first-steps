package Desafio1;
// author @dannita

import java.util.Scanner;

public class MainPrestamos {

    private static void mostrarMenu() {
        System.out.println("¡Bienvenido!");
        System.out.println("1. Prestamo Personal");
        System.out.println("2. Prestamo Hipotecario");
        System.out.println("3. Prestamo Vehicular");
        System.out.println("4. Salir");
    }

    public static void crearPrestamo(int numero, Scanner scanner) {
        System.out.print("Ingrese su Monto: ");
        double monto = scanner.nextDouble();

        System.out.print("Ingrese su plazo en días: ");
        int plazo = scanner.nextInt();

        System.out.print("Ingrese su tasa de Interés: ");
        double interes = scanner.nextDouble();

        if (numero == 1) {
            PrestamoPersonal prestamoP = new PrestamoPersonal(monto, plazo, interes);
            prestamoP.mostrarDetalles();
        } else if (numero == 2) {
            PrestamoHipotecario prestamoH = new PrestamoHipotecario(monto, plazo, interes);
            prestamoH.mostrarDetalles();
        } else {
            PrestamoVehicular prestamoV = new PrestamoVehicular(monto, plazo, interes);
            prestamoV.mostrarDetalles();
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int option;

        do {
            mostrarMenu();
            System.out.print("Ingrese la opción de préstamo: ");
            option = scanner.nextInt();

            switch (option) {
                case 1:
                case 2:
                case 3:
                    crearPrestamo(option, scanner);
                    break;
                case 4:
                    System.out.println("Gracias por usar nuestro servicio de prestamos. Esperamos verlo pronto nuevamente.");
                    break;
                default:
                    System.out.println("Opción incorrecta.");
            }
        } while (option != 4);

        scanner.close();
    }
}
