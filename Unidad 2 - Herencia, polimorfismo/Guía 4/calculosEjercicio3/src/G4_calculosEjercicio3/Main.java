package G4_calculosEjercicio3;
// author @dannita

import javax.swing.JOptionPane;

public class Main {

    public static void main(String[] args) {
        CalculosFormas circulo = new Circulo(18, 7);
        CalculosFormas rectangulo = new Rectangulo(8, 3);
        String str = circulo.toString() + "\n" + rectangulo.toString();

        JOptionPane.showMessageDialog(null, str);
    }
}
