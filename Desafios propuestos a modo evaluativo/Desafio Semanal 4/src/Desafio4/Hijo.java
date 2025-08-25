package Desafio4;
// author @dannita

class Hijo extends Padre implements Madre, Tio, Hermano {

    private String nombre;
    private double billetera;
    public Celular celular;

    public Hijo(String name, Celular celular, Auto autoDelPapá) {
        super(autoDelPapá);
        nombre = name;
        this.billetera = 0;
        this.celular = celular;
    }

    public String getNombre() {
        return nombre;
    }

    public Celular getCelular() {
        return celular;
    }

    public Auto getAuto() {
        return auto;
    }

    public String getApellido() {
        return apellido;
    }

    public void conducirAuto(Auto auto) {
        System.out.println("Conduciendo un auto de un amigo (" + auto.getModelo() + ", " + auto.getPatente() + ").");
    }

    @Override
    public void jugarFutbol() {
        System.out.println("Sé jugar al fútbol gracias a mi hermano.");
    }

    @Override
    public int hacerGoles() {
        return 3;
    }

    @Override
    public void bailar() {
        System.out.println("Sé bailar como mi madre ♫");
    }

    @Override
    public int jugarLoteria() {
        System.out.println("¡Heredaste la Fortuna de 50000.0 de tu madre la 'La Rosa'!");
        billetera = billetera + Madre.FORTUNA;
        System.out.println("La cantidad de dinero que tienes ahora en tu billetera es de " + billetera + " U$S");
        System.out.println("Salió el número de la suerte ");
        return Madre.NROSUERTE;
    }

    @Override
    public void cantar() {
        super.cantar();
        System.out.print(". Y así canta Juan Carlos.\n");
    }

    @Override
    public void heredarDinero(double dinero) {
        billetera += dinero;
        System.out.println("¡Tío Lucas te regala estos dolaritos! " + dinero + " U$S");
        System.out.println("La cantidad de dinero que tienes ahora en tu billetera es de " + billetera + " U$S");

    }

}
