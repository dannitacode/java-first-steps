package viajeEjercicioExtra2;
// author @MatiasHauria

public class Combustible {

    protected double precioPorLitro;
    protected String tipoNombre;

    public Combustible(double precio, String tipoNombre) {
        this.precioPorLitro = precio;
        this.tipoNombre = tipoNombre;
    }

    public double getPrecio() {
        return precioPorLitro;
    }

    public void setPrecio(double precio) {
        this.precioPorLitro = precio;
    }

    public String getTipoNombre() {
        return tipoNombre;
    }

    public void setTipoNombre(String tipoNombre) {
        this.tipoNombre = tipoNombre;
    }

}
