package viajeEjercicioExtra2;
// author @MatiasHauria

class Diesel extends Combustible {

    private boolean masDenso;

    public Diesel(double precio, String tipoNombre) {
        super(precio, tipoNombre);
        this.masDenso = true;
    }

}
