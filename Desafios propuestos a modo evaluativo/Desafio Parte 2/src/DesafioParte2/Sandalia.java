package DesafioParte2;
// author @dannita

public class Sandalia extends Zapato {

    private String estilo;

    public Sandalia(String nombre, Double precio, int stock, double talle, String estilo) {
        super(nombre, precio, stock, talle);
        this.estilo = estilo;
    }

    @Override
    public void calcularPrecio() {
        precio += (precio * 0.10);
    }

    @Override
    public void mostrarInformacion() {
        System.out.println("Nombre: " + this.nombre);
        System.out.println("Precio: " + this.precio);
        System.out.println("Stock: " + this.stock);
        System.out.println("Talle: " + this.talle);
        System.out.println("Estilo: " + this.estilo);
    }
}
