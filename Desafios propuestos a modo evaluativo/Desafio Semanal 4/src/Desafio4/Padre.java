package Desafio4;
// author @dannita

class Padre {

    protected String nombre;
    protected String apellido;
    public Casa casa;
    public Auto auto;

    public Padre(Auto auto) {
        this.nombre = "Papá";
        this.apellido = "López";
        construirCasa();
        comprarAuto(auto);
    }

    public String getNombre() {
        return nombre;
    }

    public Casa getCasa() {
        return casa;
    }

    public Auto getAuto() {
        return auto;
    }

    public void construirCasa() {
        this.casa = new Casa("Centro. (2) pisos");
    }

    public void comprarAuto(Auto auto) {
        this.auto = auto;
    }

    public void cantar() {
        System.out.print("Así canta tu padre, Don " + apellido);

    }

}
