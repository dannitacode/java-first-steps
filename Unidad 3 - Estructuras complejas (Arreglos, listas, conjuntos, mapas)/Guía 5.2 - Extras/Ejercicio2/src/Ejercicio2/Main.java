package Ejercicio2;
// author @dannita

import java.util.ArrayList;
import java.util.Scanner;

/*
Se debe, además, en el main, crear una lista de tipo CantanteFamoso y agregar 5 objetos de tipo
CantanteFamoso a la lista. Luego, se debe mostrar los nombres de cada cantante y su disco con
más ventas por pantalla.
Una vez agregado los 5, en otro bucle, crear un menú que le dé la opción al usuario de agregar un
cantante más, mostrar todos los cantantes, eliminar un cantante que el usuario elija o de salir del
programa. Al final se deberá mostrar la lista con todos los cambios. 
 */
public class Main {

    public static void main(String[] args) {
        ArrayList<CantanteFamoso> listaDeCantantes = new ArrayList<>();
        Scanner sc = new Scanner(System.in);

        listaDeCantantes.add(new CantanteFamoso("Lana Del Rey", "Ultraviolence"));
        listaDeCantantes.add(new CantanteFamoso("Olivia Rodrigo", "Guts"));
        listaDeCantantes.add(new CantanteFamoso("Anyma", "Genesys II"));
        listaDeCantantes.add(new CantanteFamoso("The Weeknd", "Dawn FM"));
        listaDeCantantes.add(new CantanteFamoso("Billie Eilish", "Happier Than Ever"));

        System.out.println("Cantantes: ");
        for (CantanteFamoso lista : listaDeCantantes) {
            System.out.println(lista);
        }

        int opcion;
        do {
            System.out.println("Menú: ");
            System.out.println("1. Agregar un cantante.");
            System.out.println("2. Mostar todos los cantantes.");
            System.out.println("3. Eliminar un cantante.");
            System.out.println("4. Salir del programa.");
            opcion = sc.nextInt();
            sc.nextLine();

            switch (opcion) {
                case 1:
                    System.out.println("Ingrese el nombre del cantante: ");
                    String nombre = sc.nextLine();
                    System.out.println("Ingrese su disco más vendido: ");
                    String disco = sc.nextLine();
                    listaDeCantantes.add(new CantanteFamoso(nombre, disco));
                    System.out.println("Cantante agregado.");
                    break;

                case 2:
                    System.out.println("Lista de cantantes: ");
                    for (CantanteFamoso lista : listaDeCantantes) {
                        System.out.println(lista);
                    }
                    break;

                case 3:
                    System.out.println("Ingrese el nombre del cantante que desea eliminar.");
                    String nombreElim = sc.nextLine();
                    boolean aux = false;

                    for (int i = 0; i < listaDeCantantes.size(); i++) {
                        if (listaDeCantantes.get(i).getNombre().equals(nombreElim)) {
                            aux = true;
                            listaDeCantantes.remove(i);
                            System.out.println("Cantante eliminado.");
                            break;
                        }
                    }
                    break;

                case 4:
                    System.out.println("Saliendo del programa...");
                    break;
                default:
                    System.out.println("Opción inválida. Intente de nuevo. ");
                    break;
            }
        } while (opcion != 4);

        System.out.println("Lista final de cantantes: ");
        for (CantanteFamoso lista : listaDeCantantes) {
            System.out.println(lista);
        }

    }
}
