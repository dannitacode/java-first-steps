package CollectionPrueba;
// author @dannita

public class Main {

    public static void main(String[] args) {

        Concesionaria c = new Concesionaria("Carlito");
        Auto a1 = new Auto("1234", "Verde");
        Auto a2 = new Auto("5678", "Rojo");
        c.mostrarAutos();

        c.agregarAuto(a1);
        c.agregarAuto(a2);
        c.mostrarAutos();
        System.out.println("Remuevo un auto.");
        c.removerAuto(a1);
        c.mostrarAutos();

    }
}
