package Ejercicio3;
// author @dannita

public class Auto {

    private String marca;
    private String modelo;
    private String color;
    private String patente;
    private double combustible;
    public Rueda rueda1;
    public Rueda rueda2;
    public Rueda rueda3;
    public Rueda rueda4;

    public Auto(String marca, String modelo, String color, String patente, Rueda rueda1, Rueda rueda2, Rueda rueda3, Rueda rueda4) {
        this.marca = marca;
        this.modelo = modelo;
        this.color = color;
        this.patente = patente;
        this.combustible = 50.0;
        this.rueda1 = rueda1;
        this.rueda2 = rueda2;
        this.rueda3 = rueda3;
        this.rueda4 = rueda4;
    }

    public void avanzar(double metros) {
        double consumo = metros / 10;
        if (rueda1.getPresion() == 0.0 && rueda2.getPresion() == 0.0 && rueda3.getPresion() == 0.0 && rueda4.getPresion() == 0.0) {
            System.out.println("El auto no puede avanzar.");
            return;
        }
        if (combustible >= consumo) {
            combustible -= consumo;
            System.out.println("El auto avanzó " + metros + " metros. \n- Combustible restante: " + combustible + " litros.");
        } else {
            System.out.println("El auto ya no tiene suficiente gasolina para avanzar.");
        }
    }

    public void retroceder(double metros) {
        double consumo = metros / 10;
        if (rueda1.getPresion() == 0.0 && rueda2.getPresion() == 0.0 && rueda3.getPresion() == 0.0 && rueda4.getPresion() == 0.0) {
            System.out.println("El auto no puede retroceder.");
            return;
        }
        if (combustible >= consumo) {
            combustible -= consumo;
            System.out.println("El auto retrocedió " + metros + " metros. \n- Combustible restante: " + combustible + " litros.");
        } else {
            System.out.println("El auto ya no tiene suficiente gasolina para retroceder.");
        }
    }

    public void llenarTanque() {
        if (combustible == 0) {
            System.out.println("\nEl dueño del auto sacó de su baúl un bidón de gasolina para recargarlo al auto.");
            System.out.println("Recargando...");
            combustible = 50;
        }
    }

    public String combustibleActual() {
        return "El combustible actual del auto es de " + combustible + " litros.";
    }

    public void inflarRuedas() {
        System.out.println("\nEl dueño del auto hizo una parada en el mecánico para inflar sus ruedas.");
        rueda1.inflarRueda();
        rueda2.inflarRueda();
        rueda3.inflarRueda();
        rueda4.inflarRueda();
        System.out.println("Estado de las ruedas actualmente: " + "\n- Rueda superior izquierda: " + rueda1.getPresion() + "\n- Rueda superior derecha: " + rueda2.getPresion() + "\n- Rueda inferior izquierda: " + rueda3.getPresion() + "\n- Rueda inferior derecha: " + rueda4.getPresion() + "\n");
    }

    public void desinflarRuedas(Rueda rueda) {
        if (rueda == rueda1) {
            rueda1.desinflarRueda();
            System.out.println("Se desinfló la rueda superior izquierda. PSI actual: " + rueda1.getPresion() + "\n");
        } else if (rueda == rueda2) {
            rueda2.desinflarRueda();
            System.out.println("Se desinfló la rueda superior derecha. PSI actual: " + rueda2.getPresion() + "\n");
        } else if (rueda == rueda3) {
            rueda3.desinflarRueda();
            System.out.println("Se desinfló la rueda inferior izquierda. PSI actual: " + rueda3.getPresion() + "\n");
        } else {
            rueda4.desinflarRueda();
            System.out.println("Se desinfló la rueda inferior derecha. PSI actual: " + rueda4.getPresion() + "\n");
        }
    }

    public void pincharRuedas(Rueda rueda) {
        if (rueda == rueda1) {
            rueda1.pincharRueda();
            System.out.println("Se pinchó la rueda superior izquierda. PSI actual: " + rueda1.getPresion());
        } else if (rueda == rueda2) {
            rueda2.pincharRueda();
            System.out.println("Se pinchó la rueda superior derecha. PSI actual: " + rueda2.getPresion());
        } else if (rueda == rueda3) {
            rueda3.pincharRueda();
            System.out.println("Se pinchó la rueda inferior izquierda. PSI actual: " + rueda3.getPresion());
        } else {
            rueda4.pincharRueda();
            System.out.println("Se pinchó la rueda inferior derecha. PSI actual: " + rueda4.getPresion() + "\n");
        }
        if (rueda1.getPresion() == 0.0 && rueda2.getPresion() == 0.0 && rueda3.getPresion() == 0.0 && rueda4.getPresion() == 0.0) {
            System.out.println("El dueño del auto debe llamar a una grúa o acudir a un mecánico.\n");

        }
    }

    @Override
    public String toString() {
        return "------Auto------" + "\nMarca: " + marca + "\nModelo: " + modelo + "\nColor: " + color + "\nPatente: " + patente + "\n------Ruedas------" + "\n- Rueda superior izquierda: " + rueda1.toString() + "\n- Rueda superior derecha: " + rueda2.toString() + "\n- Rueda inferior izquierda: " + rueda3.toString() + "\n- Rueda inferior derecha: " + rueda4.toString() + "\n\n" + combustibleActual();
    }
}
