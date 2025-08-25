package Desafio4;
// author @dannita

public class Main {

    public static void main(String[] args) {

        Auto cascajo = new Auto("123LATA", "Renault 12");
        Auto autoCheto = new Auto("Ford Focus", "999POWR");

        Celular celular = new Celular("Movistar", "351002292", 2000);

        Padre padre = new Padre(autoCheto);
        System.out.println("Papá me dejó ésta casa en zona " + padre.getCasa().getZona());

        Hijo hijo = new Hijo("Juan Carlos", celular, cascajo);
        System.out.println("Soy el hijo Juan Carlos, heredé de mi padre el apellido: " + hijo.getApellido());
        System.out.println("Papá me dejó este auto modelo: " + hijo.getAuto().getModelo());

        hijo.conducirAuto(autoCheto);
        hijo.jugarFutbol();
        hijo.bailar();
        hijo.jugarLoteria();
        hijo.cantar();
        hijo.heredarDinero(5000);
        hijo.jugarFutbol();
        System.out.println("Jugando al fútbol. Hoy he hecho " + hijo.hacerGoles() + " goles.");
    }
}
