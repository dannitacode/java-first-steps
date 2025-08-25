package Ejercicio4;
// author @dannita

public class Main {

    public static void main(String[] args) {
        String numero = "20.5";
        try {
            int parseNum = Integer.parseInt(numero);
            System.out.println(parseNum);
        } catch (NumberFormatException nfe) {
            System.out.println("Error: " + nfe.getMessage());
        }
    }
}
