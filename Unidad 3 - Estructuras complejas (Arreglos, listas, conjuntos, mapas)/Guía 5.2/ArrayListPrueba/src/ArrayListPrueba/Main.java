package ArrayListPrueba;
// author @dannita

import java.util.ArrayList;

public class Main {

    public static void main(String[] args) {

        Auto a1 = new Auto("ABC123", "Rojo");
        Auto a2 = new Auto("DEF456", "Negro");
        Auto a3 = new Auto("GHI789", "Verde");

        ArrayList<Auto> myCars = new ArrayList<>();

        System.out.println(myCars.size());
        System.out.println(myCars);
        System.out.println();

        myCars.add(a1);
        System.out.println(myCars.size());
        System.out.println(myCars);
        System.out.println();

        myCars.add(a2);
        System.out.println(myCars.size());
        System.out.println(myCars);
        System.out.println();

        myCars.add(a3);
        System.out.println(myCars.size());
        System.out.println(myCars);

        System.out.println("El segundo auto de la lista es: " + myCars.get(1));
        System.out.println();

        for (int i = 0; i < myCars.size(); i++) {
            System.out.println("Posición " + i + ": " + myCars.get(i));
        }

        System.out.println();
        myCars.remove(0);
        System.out.println(myCars.size());
        System.out.println(myCars);

    }
}
