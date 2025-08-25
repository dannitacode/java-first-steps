package DesafioParte2;
// author @dannita

import Utilidades.Oferta;

public class Zapatilla extends Zapato implements Oferta {

    private String marca;
    private String color;

    public Zapatilla(String nombre, Double precio, int stock, double talle, String marca, String color) {
        super(nombre, precio, stock, talle);
        this.marca = marca;
        this.color = color;
    }

    @Override
    public void calcularPrecio() {
        this.precio += (this.precio * 0.20);
    }

    @Override
    public void calcularDescuento(double porcentaje) {
        double desc = this.precio * (porcentaje / 100);
        setPrecio(this.precio - desc);
    }

    @Override
    public void mostrarInformacion() {
        System.out.println("Nombre: " + this.nombre);
        System.out.println("Precio: " + this.precio);
        System.out.println("Stock: " + this.stock);
        System.out.println("Talle: " + this.talle);
        System.out.println("Marca: " + this.marca);
        System.out.println("Color: " + this.color);
    }

}
