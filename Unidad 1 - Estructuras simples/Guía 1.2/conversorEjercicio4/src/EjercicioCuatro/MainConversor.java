package EjercicioCuatro;
// author @dannita

public class MainConversor {

    public static void main(String[] args) {

        int tasaDolar = 1100;
        System.out.println("Dolares a pesos: " + Conversor.convertirAPesos(500, tasaDolar));
        System.out.println("Pesos a dolares: " + Conversor.convertirADolares(27500, tasaDolar));
    }
}
