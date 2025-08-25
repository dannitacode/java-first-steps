package Ejercicio6;
// author @dannita

public class Ropa extends Producto {

    private String tipoDeTela;

    public Ropa(long codigo, String descripcion, String marca, double precioLista, int stock, String tipoDeTela) {
        super(codigo, descripcion, marca, precioLista, stock);
        this.tipoDeTela = tipoDeTela;
    }

    @Override
    public void calcularPrecioPublico() {
        double incrementoPorcentaje = (40.0 / 100) * this.precioLista;
        precioLista = precioLista + incrementoPorcentaje;
    }

    @Override
    public String toString() {
        return String.format("Descripcion: %s \nMarca: %s \nCódigo: %d \nPrecio lista: %.2f \nStock: %d \nTipoDeTela: %s\n", descripcion, marca, codigo, precioLista, stock, tipoDeTela);
    }
}
