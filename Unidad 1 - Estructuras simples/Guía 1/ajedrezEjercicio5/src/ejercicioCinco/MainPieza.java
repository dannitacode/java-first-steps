package ejercicioCinco;
// author @dannita

public class MainPieza {

    public static void main(String[] args) {

        Pieza pza1 = new Pieza("Caballo", "Blanco", "b1");

        System.out.println("Pieza: " + pza1.getTipoDePieza());
        System.out.println("Color: " + pza1.getColor());
        System.out.println("Posicion: " + pza1.getPosicion());

        pza1.setPosicion("c3");

        System.out.println("Nueva posicion: " + pza1.getPosicion());

    }

}
