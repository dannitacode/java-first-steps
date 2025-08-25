package G4_electrodomesticoEjercicio2;
// author @dannita

public class Televisor extends Electrodomestico {

    protected double pulgadas;
    protected boolean sintonizadorTDT;

    public Televisor() {
    }

    public Televisor(double pulgadas, boolean sintonizador, double precio, String color, char consumo, double peso) {
        super(precio, color, consumo, peso);
        this.pulgadas = pulgadas;
        this.sintonizadorTDT = sintonizador;
        precioFinal();
    }

    public double getPulgadas() {
        return pulgadas;
    }

    public boolean getSintonizadorTDT() {
        return sintonizadorTDT;
    }

    public void setPulgadas(double pulgadas) {
        this.pulgadas = pulgadas;
    }

    public void setSintonizadorTDT(boolean sintonizadorTDT) {
        this.sintonizadorTDT = sintonizadorTDT;
    }

    @Override
    public double precioFinal() {
        double porcentaje = 0.30;
        if (pulgadas > 40) {
            super.precioFinal();
            double endCost = precio * porcentaje;
            precio += endCost;
        }

        if (sintonizadorTDT == true) {
            super.precioFinal();
            precio = precio + 500;
        }

        return precio;
    }

    @Override
    public String toString() {
        return "---Smart TV Samsung Neo QLED 8K---" + "\nConsumo energético: " + getConsumoEnergetico() + "\nColor: " + getColor() + "\nPrecio: $" + precio;
    }

}
