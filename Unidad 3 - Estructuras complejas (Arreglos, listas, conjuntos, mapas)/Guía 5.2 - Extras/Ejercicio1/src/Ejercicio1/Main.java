package Ejercicio1;
// author @dannita

import java.util.List;
import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    /*
    Diseñar un programa que lea una serie de valores numéricos enteros desde el teclado y los
guarde en un ArrayList de tipo Integer. La lectura de números termina cuando se introduzca el
valor -99. Este valor no se guarda en el ArrayList. A continuación, el programa mostrará por
pantalla el número de valores que se han leído, su suma y su media (promedio). 
     */
    public static void main(String[] args) {
        List<Integer> lista = new ArrayList<>();
        Scanner sc = new Scanner(System.in);
        int numero;
        int suma = 0;
        double promedio;
        System.out.println("Ingrese números enteros: ");
        do {
            numero = sc.nextInt();
            if (numero != -99) {
                lista.add(numero);
                suma += numero;
            }
            promedio = suma / lista.size();
        } while (numero != -99);
        promedio = suma / lista.size();
        System.out.println("Se ha ingresado el número -99 y ha salido del programa.");
        System.out.println("Números ingresados: " + lista);
        System.out.println("Suma: " + suma);
        System.out.println("Promedio: " + promedio);
    }
}
