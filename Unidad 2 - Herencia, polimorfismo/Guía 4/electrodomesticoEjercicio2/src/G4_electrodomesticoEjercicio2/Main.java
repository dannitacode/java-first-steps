package G4_electrodomesticoEjercicio2;
// author @dannita

import javax.swing.JOptionPane;

public class Main {

    public static void main(String[] args) {

        Electrodomestico lavadora = new Lavadora(35, 1300, "Gris", 'B', 20);
        Electrodomestico televisor = new Televisor(80, false, 700, "Negro", 'C', 7);
        String str = lavadora.toString() + "\n" + televisor.toString();
        JOptionPane.showMessageDialog(null, str);
    }
}
