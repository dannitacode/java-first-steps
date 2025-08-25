package EjercicioOcho;
// author @dannita

import javax.swing.JOptionPane;

public class MainCalculo {

    public static void main(String args[]) {

        Calculo utilitario = new Calculo(12, -90, 1, 0, 9);
        String info = utilitario.toString();

        JOptionPane.showMessageDialog(null, utilitario);
    }
}
