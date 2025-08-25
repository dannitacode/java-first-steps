package Ejercicio4;
// author @dannita

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Map<Integer, String> mapamundi = new HashMap<>();
        Scanner sc = new Scanner(System.in);
        int contador = 0;

        System.out.println("Ingrese 10 códigos postales y su correspondiente ciudad: ");
        do {
            System.out.println("Código postal: ");
            int codigo = sc.nextInt();
            sc.nextLine();
            System.out.println("Ciudad: ");
            String ciudad = sc.nextLine();
            mapamundi.put(codigo, ciudad);
            System.out.println("Ciudad agregada con éxito.");
            contador++;
        } while (contador < 10);

        System.out.println("---Lista de ciudades---");
        for (Map.Entry<Integer, String> entry : mapamundi.entrySet()) {
            System.out.println("Código postal: " + entry.getKey());
            System.out.println("Ciudad: " + entry.getValue() + "\n");
        }

        boolean aux = false;
        do {
            System.out.println("Ingrese un código postal para ver su ciudad asociada: ");
            int codigo = sc.nextInt();
            if (mapamundi.containsKey(codigo)) {
                aux = true;
                System.out.println("Ciudad asociada: " + mapamundi.get(codigo));
            }
            if (!aux) {
                System.out.println("No existe una ciudad asociada con ese código postal. Inténtelo nuevamente.");
            }
        } while (!aux);

        System.out.println("Agregue una ciudad más con su código postal correspondiente: ");
        System.out.println("Código: ");
        int codigo = sc.nextInt();
        sc.nextLine();
        System.out.println("Ciudad: ");
        String ciudad = sc.nextLine();
        mapamundi.put(codigo, ciudad);
        System.out.println("Ciudad agregada con éxito.");

        int contador2 = 0;
        System.out.println("Elimine 3 ciudades que desee en base a su código postal: ");
        do {
            System.out.println("Código: ");
            codigo = sc.nextInt();
            if (mapamundi.containsKey(codigo)) {
                mapamundi.remove(codigo);
                contador2++;
                System.out.println("Ciudad eliminada con éxito.");
            } else {
                System.out.println("No se encontró la ciudad asociada con ese código.");
            }
        } while (contador2 < 3);

        System.out.println("---Lista de ciudades---");
        for (Map.Entry<Integer, String> entry : mapamundi.entrySet()) {
            System.out.println("Código postal: " + entry.getKey());
            System.out.println("Ciudad: " + entry.getValue() + "\n");
        }
    }
}
