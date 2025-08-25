package DesafioParte2;
// author @dannita

public abstract class Zapato {

    protected String nombre;
    protected Double precio;
    protected int stock;
    protected Double talle;

    public Zapato(String nombre, Double precio, int stock, Double talle) {
        this.nombre = nombre;
        this.precio = precio;
        this.stock = stock;
        this.talle = talle;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public Double getPrecio() {
        return precio;
    }

    public void setPrecio(Double precio) {
        this.precio = precio;
    }

    public int getStock() {
        return stock;
    }

    public void setStock(int stock) {
        this.stock = stock;
    }

    public Double getTalle() {
        return talle;
    }

    public void setTalle(Double talle) {
        this.talle = talle;
    }

    public abstract void calcularPrecio();

    public void mostrarInformacion() {
        System.out.println("Nombre: " + this.nombre);
        System.out.println("Precio: " + this.precio);
        System.out.println("Stock: " + this.stock);
        System.out.println("Talle: " + this.talle);
    }
}
