package EjercicioDiez;
// author @dannita

import javax.swing.JOptionPane;

public class MainPensador {

    public static void main(String[] args) {

        Pensador pensador1 = new Pensador(-3915, 53, 53, 790, 790);
        String info = "------Numeros y más numeros------\n" + pensador1.toString();

        JOptionPane.showMessageDialog(null, info);
    }
}
