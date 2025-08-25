package EjercicioDos;
// author @dannita

import javax.swing.JOptionPane;

public class MainCuadrilatero {

    public static void main(String[] args) {

        Cuadrilatero c1 = new Cuadrilatero(/*alto*/50, 70 /*largo*/);

        c1.setAlto(70);

        JOptionPane.showMessageDialog(null, c1);

    }
}
