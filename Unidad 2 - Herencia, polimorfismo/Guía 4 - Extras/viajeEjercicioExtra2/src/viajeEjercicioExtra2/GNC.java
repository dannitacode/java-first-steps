package viajeEjercicioExtra2;
// author @MatiasHauria

class GNC extends Combustible {

    private boolean menosContaminante;

    public GNC(double precio, String tipoNombre) {
        super(precio, tipoNombre);
        this.menosContaminante = true;
    }

}
