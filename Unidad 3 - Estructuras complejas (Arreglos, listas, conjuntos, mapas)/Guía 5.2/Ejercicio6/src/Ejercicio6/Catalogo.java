package Ejercicio6;
// author @dannita

import java.util.ArrayList;
import java.util.List;

public class Catalogo {

    private List<Producto> productos;

    public Catalogo() {
        this.productos = new ArrayList<>();
    }

    public void agregarProducto(Producto producto) {
        productos.add(producto);
    }

    public void informeProductos() {
        int ropa = 0;
        int electrodomesticos = 0;
        int perfumeria = 0;
        for (Producto product : productos) {
            if (product instanceof Ropa) {
                ropa++;
            }

            if (product instanceof Electrodomestico) {
                electrodomesticos++;
            }

            if (product instanceof Perfumeria) {
                perfumeria++;
            }
        }
        System.out.println("Cantidad de productos en la categoría 'Ropa': " + ropa);
        System.out.println("Cantidad de productos en la categoría 'Electrodomestico': " + electrodomesticos);
        System.out.println("Cantidad de productos en la categoría 'Perfumeria': " + perfumeria);
    }

    public void lista() {
        System.out.println("---Indumentaria---");
        for (Producto product : productos) {
            if (product instanceof Ropa) {
                product.calcularPrecioPublico();
                System.out.println(product);
            }
        }
        System.out.println("---Electrodomésticos---");
        for (Producto product : productos) {
            if (product instanceof Electrodomestico) {
                product.calcularPrecioPublico();
                System.out.println(product);
            }
        }
        System.out.println("---Perfumeria---");
        for (Producto product : productos) {
            if (product instanceof Perfumeria) {
                product.calcularPrecioPublico();
                System.out.println(product);
            }
        }
    }
}
