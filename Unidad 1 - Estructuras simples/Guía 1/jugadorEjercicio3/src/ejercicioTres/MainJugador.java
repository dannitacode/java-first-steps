package ejercicioTres;
// author @dannita

public class MainJugador {

    public static void main(String[] args) {

        Jugador jug1 = new Jugador();

        jug1.setNombre("Juan");
        jug1.setPuntaje(140);
        jug1.setNacionalidad("Argentino");
        jug1.setEdad(29);

        System.out.println("Nombre: " + jug1.getNombre());
        System.out.println("Puntaje: " + jug1.getPuntaje());
        System.out.println("Nacionalidad: " + jug1.getNacionalidad());
        System.out.println("Edad: " + jug1.getEdad());

    }

}
