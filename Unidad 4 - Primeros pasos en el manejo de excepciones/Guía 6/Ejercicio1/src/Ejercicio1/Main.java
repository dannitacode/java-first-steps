package Ejercicio1;
// author @dannita

public class Main {
    /*
    Demuestre como provocar intencionalmente una excepción del tipo
NullPointerException, luego agregue las sentencias try/catch para mostrar el mensaje de
error.
     */
    public static void main(String[] args) {
        try {
            String nombre = null;
            System.out.println(nombre.length());
        } catch (NullPointerException npe) {
            System.out.println("Error: Se está intentando acceder a una variable de tipo String la cual se encuentra en estado inconsistente (Null).");
        }
    }
}
