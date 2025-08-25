package Ejercicio6;
// author @dannita

public class Perfumeria extends Producto {

    private double tamanioEnCC;

    public Perfumeria(long codigo, String descripcion, String marca, double precioLista, int stock, double tamanioEnCC) {
        super(codigo, descripcion, marca, precioLista, stock);
        this.tamanioEnCC = tamanioEnCC;
    }

    @Override
    public void calcularPrecioPublico() {
        double porcentaje = 20.0 / 100;
        precioLista = precioLista * (1.0 + (tamanioEnCC / 100) * porcentaje);
    }

    @Override
    public String toString() {
        return String.format("Descripcion: %s \nMarca: %s \nCódigo: %d \nPrecio lista: %.2f \nStock: %d \nTamaño: %scc\n", descripcion, marca, codigo, precioLista, stock, tamanioEnCC);
    }

}
