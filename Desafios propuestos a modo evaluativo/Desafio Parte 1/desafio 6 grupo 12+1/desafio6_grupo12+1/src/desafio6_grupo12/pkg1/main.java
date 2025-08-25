package desafio6_grupo12.pkg1;

import clases.Bota;
import clases.Sandalia;
import clases.Zapateria;
import clases.Zapatilla;
import clases.Zapato;
import java.util.InputMismatchException;
import java.util.Scanner;

public class main {

    public static Zapato pedirDatos(String tipo) throws InputMismatchException, Exception {
        Scanner scan = new Scanner(System.in);
        if (!tipo.equalsIgnoreCase("zapatilla") && !tipo.equalsIgnoreCase("sandalia") && !tipo.equalsIgnoreCase("bota")) {
            throw new Exception("Tipo de zapato no válido.");
        }

        if (tipo.equalsIgnoreCase("zapatillas")) {

            System.out.println("Ingresa el nombre de la zapatilla");

            String nombre = scan.nextLine();

            System.out.println("Ingresa el precio de la zapatilla");
            double precio = scan.nextDouble();
            if (precio < 0) {
                throw new Exception("el precio no puede ser negativo ");
            }

            System.out.println("Ingresa el stock de la zapatilla ");
            int stock = scan.nextInt();
            if (stock < 0) {
                throw new Exception("el stock no puede ser negativo ");

            }
            System.out.println("Ingresa la marca de la zapatilla");
            String marca = scan.nextLine();
            System.out.println("Ingresa el color de la zapatilla");
            String color = scan.nextLine();
            return new Zapatilla(nombre, precio, stock, marca, color);
        } else if (tipo.equalsIgnoreCase("sandalia")) {

            System.out.println("Ingresa el nombre de la sandalia");

            String nombre = scan.nextLine();
            System.out.println("Ingresa el precio de la sandalia");
            double precio = scan.nextDouble();
            if (precio < 0) {
                throw new Exception("el precio no puede ser negativo ");
            }
            System.out.println("Ingresa el stock de la sandalia ");

            int stock = scan.nextInt();
            if (stock < 0) {
                throw new Exception("el stock no puede ser negativo ");

            }
            System.out.println("Ingresa el estilo de la sandalia");

            String estilo = scan.nextLine();
            System.out.println("Tienen plataforma?(s/n)");
            char aux = scan.nextLine().charAt(0);
            if (aux != 's' || aux != 'S' || aux != 'n' || aux != 'N') {
                throw new Exception("La opcion no es la esperada ");

            }
            boolean plataforma = false;
            if (aux == 'S' || aux == 's') {
                plataforma = true;
            }
            return new Sandalia(nombre, precio, stock, estilo, plataforma);
        } else if (tipo.equalsIgnoreCase("bota")) {
            System.out.println("Ingresa el nombre de la bota");
            String nombre = scan.nextLine();
            System.out.println("Ingresa el precio de la bota");
            double precio = scan.nextDouble();
            if (precio < 0) {
                throw new Exception("el precio no puede ser negativo ");
            }
            System.out.println("Ingresa el stock de la bota ");
            int stock = scan.nextInt();
            if (stock < 0) {
                throw new Exception("el stock no puede ser negativo ");

            }
            System.out.println("Ingresa el material de la bota");
            String material = scan.nextLine();
            System.out.println("Ingresa la talla de la bota");
            int talla = scan.nextInt();
            return new Bota(nombre, precio, stock, material, talla);

        }
        return null;

    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int contador = 0;
        Zapateria zapateria = new Zapateria();

        try {

            do {
                System.out.println("Ingrese el tipo de calzado (sandalia, bota, zapatilla): ");
                String tipo = sc.nextLine();
                zapateria.agregarZapato(pedirDatos(tipo));

                contador++;

            } while (contador < 5);

        } catch (InputMismatchException e) {
            System.out.println("Error de tipo de datos");
        } catch (Exception e) {
            System.out.println("Error general " + e.getMessage());
        } finally {
            System.out.println("En bloque finally");
        }
        for (Zapato aux : zapateria.getInventario()) {
            if (aux instanceof Zapatilla) {
                System.out.println("precio antes del descuento" + aux.getPrecio());
                ((Zapatilla) aux).calcularDescuento(15);
                System.out.println("nuevo precio despues del descuento" + aux.getPrecio());

            }
        }
        zapateria.contarCategoria();
        zapateria.ordenarPorPrecio();
        zapateria.mostrarInventario();
    }

}
