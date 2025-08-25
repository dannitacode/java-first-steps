package Ejercicio2;
// author @dannita

public class Main {

    public static void main(String[] args) {
        int[] vector = {10, 20, 30};

        try {
            for (int i = 0; i <= 3; i++) {
                System.out.println(vector[i]);
            }
        } catch (Exception e) {
            System.out.println("Error: " + e.fillInStackTrace());
        }

    }
}
