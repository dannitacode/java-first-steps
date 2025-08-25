package DesafioParte2;
// author @dannita

import Utilidades.Comparador;
import java.util.Arrays;

public class Zapateria {

    Zapato[] inventario;

    public Zapateria() {
        inventario = new Zapato[5];
    }

    public Zapato[] getInventario() {
        return inventario;
    }

    public void agregarZapato(Zapato zapato) {
        try {
            for (int i = 0; i <= 5; i++) {
                if (inventario[i] == null) {
                    inventario[i] = zapato;
                    break;
                }
            }
        } catch (ArrayIndexOutOfBoundsException i) {
            System.out.println(i.fillInStackTrace());
        }
    }

    public void mostrarInventario() {
        for (Zapato inv : inventario) {
            inv.mostrarInformacion();
            System.out.println();
        }
    }

    public void contarCategoria() {
        int contador1 = 0;
        int contador2 = 0;
        int contador3 = 0;
        System.out.println("---Contador de inventario---");
        for (int i = 0; i < inventario.length; i++) {
            if (inventario[i] instanceof Zapatilla) {
                contador1++;
            }
            if (inventario[i] instanceof Sandalia) {
                contador2++;
            }
            if (inventario[i] instanceof Bota) {
                contador3++;
            }
        }
        System.out.println("Cantidad de elementos en la categoría de 'Zapatilla': " + contador1);
        System.out.println("Cantidad de elementos en la categoría de 'Sandalia': " + contador2);
        System.out.println("Cantidad de elementos en la categoría de 'Bota': " + contador3);
        System.out.println();
    }

    public double sumaTotal() {
        double suma = 0;
        for (Zapato zapato : inventario) {
            suma += zapato.getPrecio();
        }
        System.out.print("- Suma total del inventario: ");
        return suma;
    }

    public void ordenarPorPrecio() {
        Arrays.sort(inventario, Comparador.ordernaPorPrecio);
        System.out.println("---Inventario ordenado por precio ascendente---");
        for (Zapato inv : inventario) {
            inv.mostrarInformacion();
        }
    }

}
