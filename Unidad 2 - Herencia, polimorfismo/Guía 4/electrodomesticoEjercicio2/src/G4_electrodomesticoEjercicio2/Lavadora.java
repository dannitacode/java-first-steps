package G4_electrodomesticoEjercicio2;
// author @dannita

public class Lavadora extends Electrodomestico {

    protected double carga;

    public Lavadora() {
    }

    public Lavadora(double carga, double precio, String color, char consumo, double peso) {
        super(precio, color, consumo, peso);
        this.carga = carga;
        precioFinal();
    }

    public double getCarga() {
        return carga;
    }

    public void setCarga(double carga) {
        this.carga = carga;
    }

    @Override
    public double precioFinal() {
        if (carga > 30) {
            super.precioFinal();
            precio = precio + 500;
        }
        return precio;
    }

    @Override
    public String toString() {
        return "---Lavadora Drean Concept Neo Fuzzy---" + "\nConsumo energético: " + getConsumoEnergetico() + "\nColor: " + getColor() + "\nPrecio: $" + precio;
    }

}
