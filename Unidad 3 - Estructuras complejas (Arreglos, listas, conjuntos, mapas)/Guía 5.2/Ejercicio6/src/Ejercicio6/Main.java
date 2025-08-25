package Ejercicio6;
// author @dannita

public class Main {

    public static void main(String[] args) {

        Catalogo catalogo = new Catalogo();
        Producto producto1 = new Ropa(9230479, "Suéter", "Le Utthe", 12589.99, 6, "Lana");
        Producto producto2 = new Ropa(7230478, "Camisa", "Tiza", 18890.99, 4, "Seda");

        Producto producto3 = new Perfumeria(2347518, "Aero", "Kaiak", 30789.99, 18, 125);
        Producto producto4 = new Perfumeria(1884020, "One Million", "Paco Rabanne", 40999.99, 13, 100);

        Producto producto5 = new Electrodomestico(9090902, "Secadora de Pelo", "Feeling Good", 200590.99, 4, 1200);
        Producto producto6 = new Electrodomestico(6394709, "Cabina para Uñas", "Liliana", 129999.99, 8, 42);

        System.out.println("Agregando productos al catálogo...");
        catalogo.agregarProducto(producto1);
        catalogo.agregarProducto(producto2);
        catalogo.agregarProducto(producto3);
        catalogo.agregarProducto(producto4);
        catalogo.agregarProducto(producto5);
        catalogo.agregarProducto(producto6);
        catalogo.informeProductos();
        catalogo.lista();
    }
}
