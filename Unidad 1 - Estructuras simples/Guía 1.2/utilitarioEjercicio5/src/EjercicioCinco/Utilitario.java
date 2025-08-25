package EjercicioCinco;
// author @dannita

public class Utilitario {

    public static void dibujaCuadrado(int N) {
        for (int i = 0; i < N; i++) { // Puntitos de arriba
            System.out.print("*");
        }
        System.out.println();

        // El centro
        for (int i = 0; i < N - 2; i++) {
            System.out.print("*");
            for (int j = 0; j < N - 2; j++) {
                System.out.print(" ");
            }
            System.out.println("*");
        }

        for (int i = 0; i < N; i++) { // Puntitos de abajo
            System.out.print("*");
        }
        System.out.println();
    }

    public static void elMayorEs(int a, int b, int c) {
        if (a > b && a > c) {
            System.out.println(a + " es mayor que " + b + " y que " + c + ".");
        } else if (b > a && b > c) {
            System.out.println(b + " es mayor que " + a + " y que " + c + ".");
        } else if (c > a && c > b) {
            System.out.println(c + " es mayor que " + a + " y que " + b + ".");
        } else {
            System.out.println("Los valores son iguales entre sí.");
        }
    }

    public static void elDiaEs(int dia) {
        switch (dia) {
            case 1:
                System.out.println("1 ---> Lunes");
                break;
            case 2:
                System.out.println("2 ---> Martes.");
                break;
            case 3:
                System.out.println("3 ---> Miércoles.");
                break;
            case 4:
                System.out.println("4 ---> Jueves.");
                break;
            case 5:
                System.out.println("5 ---> Viernes.");
                break;
            case 6:
                System.out.println("6 ---> Sábado.");
                break;
            case 7:
                System.out.println("7 ---> Domingo.");
                break;
            default:
                System.out.println("No existe ese día.");
        }
    }
}
