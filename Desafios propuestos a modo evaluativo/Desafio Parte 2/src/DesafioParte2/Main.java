package DesafioParte2;
// author @dannita

import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {

    public static Zapato pedirDatos(String tipo) throws InputMismatchException, Exception {
        Zapato zapato = null;
        if (!tipo.equalsIgnoreCase("zapatilla") && !tipo.equalsIgnoreCase("sandalia") && !tipo.equalsIgnoreCase("bota")) {
            throw new InputMismatchException("El tipo de zapato que ingresó no es válido.");
        }
        Scanner sc = new Scanner(System.in);
        if (tipo.equalsIgnoreCase("zapatilla")) {
            System.out.println("Ingrese el nombre de la zapatilla: ");
            String nombre = sc.nextLine();
            System.out.println("Ingrese el precio de la zapatilla: ");
            double precio = sc.nextDouble();
            if (precio < 0) {
                throw new InputMismatchException("El precio no puede ser negativo.");
            }
            System.out.println("Ingrese el stock disponible de ese modelo de zapatilla: ");
            int stock = sc.nextInt();
            if (stock < 0) {
                throw new InputMismatchException("El stock no puede ser negativo.");
            }
            System.out.println("Ingrese el talle de la zapatilla: ");
            double talle = sc.nextDouble();
            if (talle < 0) {
                throw new InputMismatchException("El talle no puede ser negativo.");
            }
            sc.nextLine();
            System.out.println("Ingrese la marca de la zapatilla: ");
            String marca = sc.nextLine();
            System.out.println("Ingrese el color de la zapatilla: ");
            String color = sc.nextLine();
            zapato = new Zapatilla(nombre, precio, stock, talle, marca, color);

        } else if (tipo.equalsIgnoreCase("sandalia")) {
            System.out.println("Ingrese el nombre de la sandalia: ");
            String nombre = sc.nextLine();
            System.out.println("Ingrese el precio de la sandalia: ");
            double precio = sc.nextDouble();
            if (precio < 0) {
                throw new InputMismatchException("El precio no puede ser negativo.");
            }
            System.out.println("Ingrese el stock disponible de ese modelo de sandalia: ");
            int stock = sc.nextInt();
            if (stock < 0) {
                throw new InputMismatchException("El stock no puede ser negativo.");
            }
            System.out.println("Ingrese el talle de la sandalia: ");
            double talle = sc.nextDouble();
            if (talle < 0) {
                throw new InputMismatchException("El talle no puede ser negativo.");
            }
            sc.nextLine();
            System.out.println("Ingrese el estilo de la sandalia: ");
            String estilo = sc.nextLine();
            zapato = new Sandalia(nombre, precio, stock, talle, estilo);

        } else if (tipo.equalsIgnoreCase("bota")) {
            System.out.println("Ingrese el nombre de la bota: ");
            String nombre = sc.nextLine();
            System.out.println("Ingrese el precio de la bota: ");
            double precio = sc.nextDouble();
            if (precio < 0) {
                throw new InputMismatchException("El precio no puede ser negativo.");
            }
            System.out.println("Ingrese el stock disponible de ese modelo de bota: ");
            int stock = sc.nextInt();
            if (stock < 0) {
                throw new InputMismatchException("El stock no puede ser negativo.");
            }
            System.out.println("Ingrese el talle de la bota: ");
            double talle = sc.nextDouble();
            if (talle < 0) {
                throw new InputMismatchException("El talle no puede ser negativo.");
            }
            sc.nextLine();
            System.out.println("Ingrese el tipo de caña de la bota: ");
            String tipoDeCania = sc.nextLine();
            zapato = new Bota(nombre, precio, stock, talle, tipoDeCania);
        }

        return zapato;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int contador = 0;
        Zapateria zapateria = new Zapateria();
        System.out.println("Procesaremos 5 tipos de calzados.");
        try {
            do {
                System.out.println("Ingrese el tipo de calzado que desea procesar (zapatilla, sandalia, bota).");
                String tipo = sc.nextLine();
                zapateria.agregarZapato(pedirDatos(tipo));
                contador++;
            } while (contador < 6);

        } catch (InputMismatchException ime) {
            System.out.println("Error: ha ingresado un tipo de dato incorrecto. " + ime.getMessage());
        } catch (Exception e) {
            System.out.println("Error general. " + e.getMessage());
        } finally {
            System.out.println("En bloque finally.");
        }

        for (Zapato aux : zapateria.getInventario()) {
            if (aux instanceof Zapatilla) {
                System.out.println("Precio de la zapatila anterior al descuento: " + aux.getPrecio());
                ((Zapatilla) aux).calcularDescuento(15);
                System.out.println("Precio de la zapatila posterior al descuento: " + aux.getPrecio());
                System.out.println();
            }
        }

        zapateria.contarCategoria();
        zapateria.mostrarInventario();
        System.out.println(zapateria.sumaTotal());
        System.out.println();
        zapateria.ordenarPorPrecio();

    }
}
