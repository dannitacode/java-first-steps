package G4_juegoEjercicio4;
// author @dannita

class Guerrero extends Personaje {

    protected boolean caballo;

    public Guerrero(Position p, String nick, boolean horse) {
        super(p, nick);
        caballo = horse;
    }

    @Override
    public void avanzar(int pasos) {
        if (caballo == true) {
            pasos *= 10;
            super.avanzar(pasos);
        } else {
            super.avanzar(pasos);
        }
    }

    @Override
    public void disparar(int shoot) {
        super.disparar(shoot);
        if (caballo == true && energia < 30) {
            caballo = false;
            System.out.println(nick + " perdió el caballo por baja energía.");
        }
    }

}
