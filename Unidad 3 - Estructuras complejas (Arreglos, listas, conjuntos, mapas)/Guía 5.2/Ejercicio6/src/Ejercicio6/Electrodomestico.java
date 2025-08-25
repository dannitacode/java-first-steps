package Ejercicio6;
// author @dannita

public class Electrodomestico extends Producto {

    private int consumoEnW;

    public Electrodomestico(long codigo, String descripcion, String marca, double precioLista, int stock, int consumoEnW) {
        super(codigo, descripcion, marca, precioLista, stock);
        this.consumoEnW = consumoEnW;
    }

    @Override
    public void calcularPrecioPublico() {
        double incrementoPorcentaje = (25.0 / 100) * this.precioLista;
        precioLista = precioLista + incrementoPorcentaje;
    }

    @Override
    public String toString() {
        return String.format("Descripcion: %s \nMarca: %s \nCódigo: %d \nPrecio lista: %.2f \nStock: %d \nConsumo: %sW\n", descripcion, marca, codigo, precioLista, stock, consumoEnW);
    }

}
