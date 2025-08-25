package G4_barcoEjerciciosExtras1;
// author @dannita

import java.time.LocalDate;
import java.time.Month;
import java.util.Scanner;

public class Main {

    private static void mostrarMenu() {
        System.out.println("\n¡Bienvenid@ a nuestro catálogo de alquiler de barcos!");
        System.out.println("1. Velero.");
        System.out.println("2. A Motor.");
        System.out.println("3. Yate.");
        System.out.println("4. Salir.");
    }

    public static void crearAlquiler(Alquiler alquiler, Scanner entrada) {
        System.out.println("\nIngrese su nombre: ");
        String nombre = entrada.nextLine();
        System.out.println("Ingrese su documento: ");
        String documento = entrada.nextLine();

        System.out.println("Ingrese la fecha de inicio del alquiler.");
        System.out.println("Ingrese el día (1-31): ");
        int d = entrada.nextInt();

        System.out.println("Ingrese el mes (1-12): ");
        int m = entrada.nextInt();

        System.out.println("Ingrese el año: ");
        int yr = entrada.nextInt();

        System.out.println("Ahora ingrese la fecha en la que ejecutará la devolución del barco: ");
        System.out.println("Ingrese el día (1-31): ");
        int d2 = entrada.nextInt();

        System.out.println("Ingrese el mes (1-12): ");
        int m2 = entrada.nextInt();

        System.out.println("Ingrese el año: ");
        int yr2 = entrada.nextInt();
        entrada.nextLine();

        alquiler.setNombre(nombre);
        alquiler.setDocumento(documento);
        LocalDate fechaDeAlquiler = LocalDate.of(yr, m, d);
        alquiler.setFechaDeAlquiler(fechaDeAlquiler);
        LocalDate fechaDeDevolucion = LocalDate.of(yr2, m2, d2);
        alquiler.setFechaDeDevolucion(fechaDeDevolucion);
        double precioFinal = alquiler.costoAlquiler();
        alquiler.setPrecioFinal(precioFinal);
        alquiler.mostrarDetalles();
    }

    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        int opcion;

        Barco velero = new Velero("6-GIR-1-223-2024", 12, LocalDate.of(2008, Month.JANUARY, 7), 1, "Vela mayor y foque", 6, false);
        Alquiler alquilerVelero = new Alquiler("Amarre de costado, en muelle 5.", velero);
        Barco aMotor = new BarcoAMotor("7-VAL-3-452-2021", 10, LocalDate.of(2015, Month.JUNE, 12), 250, "Motor fuera de borda", 4, true);
        Alquiler alquilerBMotor = new Alquiler("Amarre a proa, en muelle 3.", aMotor);
        Barco yate = new Yate("9-BCN-9-872-2018", 20, LocalDate.of(2020, Month.SEPTEMBER, 1), 800, "Motor intraborda", 5, 10);
        Alquiler alquilerYate = new Alquiler("Amarre en boya, en muelle 9.", yate);

        do {
            mostrarMenu();
            System.out.println("Seleccione el tipo de barco que desea alquilar: ");
            opcion = entrada.nextInt();

            switch (opcion) {

                case 1:
                    entrada.nextLine();
                    System.out.println(velero.toString());
                    System.out.println("¿Desea alquilarlo?");
                    String opcion2 = entrada.nextLine();
                    if (opcion2.startsWith("S") || opcion2.startsWith("s")) {
                        crearAlquiler(alquilerVelero, entrada);
                    } else {
                        break;
                    }
                    break;
                case 2:
                    entrada.nextLine();
                    System.out.println(aMotor.toString());
                    System.out.println("¿Desea alquilarlo?");
                    opcion2 = entrada.nextLine();
                    if (opcion2.startsWith("S") || opcion2.startsWith("s")) {
                        crearAlquiler(alquilerBMotor, entrada);
                    } else {
                        break;
                    }
                    break;
                case 3:
                    entrada.nextLine();
                    System.out.println(yate.toString());
                    System.out.println("¿Desea alquilarlo?");
                    opcion2 = entrada.nextLine();
                    if (opcion2.startsWith("S") || opcion2.startsWith("s")) {
                        crearAlquiler(alquilerYate, entrada);
                    } else {
                        break;
                    }
                    break;
                case 4:
                    System.out.println("¡Esperamos verlo pronto nuevamente!\n");
                    break;
                default:
                    System.out.println("Opcion incorrecta.");
            }
        } while (opcion != 4);

    }
}
