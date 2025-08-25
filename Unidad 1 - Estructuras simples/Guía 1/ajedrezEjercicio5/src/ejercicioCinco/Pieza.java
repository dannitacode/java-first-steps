package ejercicioCinco;
// author @dannita

public class Pieza {

    private String tipoDePieza;
    private String color;
    private String posicion;

    public Pieza(String tipoDePieza, String color, String posicion) {
        this.tipoDePieza = tipoDePieza;
        this.color = color;
        this.posicion = posicion;
    }

    public void setPosicion(String nuevaPosicion) {
        this.posicion = nuevaPosicion;
    }

    public String getTipoDePieza() {
        return tipoDePieza;
    }

    public String getColor() {
        return color;
    }

    public String getPosicion() {
        return posicion;
    }

}
