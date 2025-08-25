package DesafioParte2;
// author @dannita

public class Bota extends Zapato {

    private String tipoDeCania;

    public Bota(String nombre, Double precio, int stock, double talle, String tipoDeCania) {
        super(nombre, precio, stock, talle);
        this.tipoDeCania = tipoDeCania;
    }

    @Override
    public void calcularPrecio() {
        precio += (precio * 0.05);
    }

    @Override
    public void mostrarInformacion() {
        System.out.println("Nombre: " + this.nombre);
        System.out.println("Precio: " + this.precio);
        System.out.println("Stock: " + this.stock);
        System.out.println("Talle: " + this.talle);
        System.out.println("Tipo de caña: " + this.tipoDeCania);
    }
}
