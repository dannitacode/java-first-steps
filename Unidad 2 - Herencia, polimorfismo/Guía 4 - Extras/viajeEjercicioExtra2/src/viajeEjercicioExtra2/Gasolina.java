package viajeEjercicioExtra2;
// author @MatiasHauria

class Gasolina extends Combustible {

    private boolean inflamable;

    public Gasolina(double precio, String tipoNombre) {
        super(precio, tipoNombre);
        this.inflamable = true;
    }

}
