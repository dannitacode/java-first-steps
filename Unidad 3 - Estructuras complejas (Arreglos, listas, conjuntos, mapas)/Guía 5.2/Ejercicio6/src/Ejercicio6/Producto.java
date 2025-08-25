package Ejercicio6;
// author @dannita

public abstract class Producto {

    protected long codigo;
    protected String descripcion;
    protected String marca;
    protected double precioLista;
    protected int stock;

    public Producto(long codigo, String descripcion, String marca, double precioLista, int stock) {
        this.codigo = codigo;
        this.descripcion = descripcion;
        this.marca = marca;
        this.precioLista = precioLista;
        this.stock = stock;
    }

    public abstract void calcularPrecioPublico();

}
