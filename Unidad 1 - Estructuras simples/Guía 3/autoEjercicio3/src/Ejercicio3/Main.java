package Ejercicio3;
// author @dannita

public class Main {

    public static void main(String[] args) {

        Rueda rueda1 = new Rueda("Good Year", 20.0);
        Rueda rueda2 = new Rueda("Good Year", 27.0);
        Rueda rueda3 = new Rueda("Good Year", 22.0);
        Rueda rueda4 = new Rueda("Good Year", 28.0);
        Auto auto1 = new Auto("Eco Sport", "2007", "Rojo", "GKQ 441", rueda1, rueda2, rueda3, rueda4);

        System.out.println(auto1.toString());
        auto1.avanzar(200);
        auto1.retroceder(200);
        auto1.avanzar(100);
        auto1.llenarTanque();
        System.out.println(auto1.combustibleActual());
        auto1.inflarRuedas();
        auto1.desinflarRuedas(rueda1);
        auto1.desinflarRuedas(rueda4);
        auto1.avanzar(200);
        auto1.pincharRuedas(rueda1);
        auto1.pincharRuedas(rueda2);
        auto1.pincharRuedas(rueda3);
        auto1.pincharRuedas(rueda4);
        auto1.avanzar(200);
        auto1.retroceder(200);
    }
}
