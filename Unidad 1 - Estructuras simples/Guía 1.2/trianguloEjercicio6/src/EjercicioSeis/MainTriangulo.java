package EjercicioSeis;
// author @dannita

import javax.swing.JOptionPane;

public class MainTriangulo {

    public static void main(String args[]) {

        Triangulo trianguloValido = new Triangulo(11, 11, 9);
        Triangulo trianguloInvalido = new Triangulo(1, 2, 3);

        String detalles = "---Triángulo válido---\n" + trianguloValido.toString() + "\n\n" + "---Triángulo inválido---\n" + trianguloInvalido.toString();

        JOptionPane.showMessageDialog(null, detalles);
    }
}
