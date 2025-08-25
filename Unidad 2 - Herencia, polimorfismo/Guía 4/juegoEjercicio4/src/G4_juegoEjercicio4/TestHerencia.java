package G4_juegoEjercicio4;
// author @dannita

class TestHerencia {

    public static void main(String[] args) {

        Guerrero guerrero = new Guerrero(new Position(100, 200), "Thor", true);

        guerrero.girar('O');
        guerrero.avanzar(3);
        guerrero.girar('N');
        guerrero.avanzar(10);
        guerrero.disparar(8);
        guerrero.disparar(2);
        guerrero.disparar(1);

    }
}
