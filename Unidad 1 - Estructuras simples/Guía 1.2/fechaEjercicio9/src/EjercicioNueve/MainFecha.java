package EjercicioNueve;
// author @dannita

import javax.swing.JOptionPane;

public class MainFecha {

    public static void main(String[] args) {

        Fecha fecha1 = new Fecha(30, 5, 2025);
        Fecha fecha2 = new Fecha(18, 5, 2000);

        JOptionPane.showMessageDialog(null, fecha1.toString(fecha2));
    }
}
