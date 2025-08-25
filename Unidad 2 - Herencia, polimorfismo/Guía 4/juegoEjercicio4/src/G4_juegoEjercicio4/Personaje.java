package G4_juegoEjercicio4;
// author @dannita

abstract class Personaje {

    protected Position ubicacion;
    protected String nick;
    protected int vidas = 3;
    protected int energia = 100;
    protected char orientacion = 'N';

    public Personaje(Position p, String n) {
        ubicacion = p;
        nick = n;
    }

    public void disparar(int shoot) {
        int consumoEnergia = shoot * 10;
        if (energia >= consumoEnergia) {
            energia -= consumoEnergia;
            System.out.println(nick + " disparó: " + shoot + " veces. Energía restante: " + energia);
        } else {
            System.out.println("Energía insuficiente. " + nick + " no puede continuar disparando.");
        }
    }

    public void girar(char newOrientation) {
        System.out.println("Orientación actual de " + nick + ": " + orientacion);
        while (orientacion != newOrientation) {
            switch (orientacion) {
                case 'N':
                    orientacion = 'E';
                    break;
                case 'E':
                    orientacion = 'S';
                    break;
                case 'S':
                    orientacion = 'O';
                    break;
                case 'O':
                    orientacion = 'N';
                    break;
                default:
                    System.out.println("Dirección desconocida.");
                    break;

            }
            System.out.println("Nueva orientación de " + nick + ": " + orientacion);
        }
    }

    public void avanzar(int pasos) {
        for (int i = 0; i < pasos; i++) {
            switch (orientacion) {
                case 'N':
                    ubicacion.setY(ubicacion.getY() + 1);
                    break;
                case 'S':
                    ubicacion.setY(ubicacion.getY() - 1);
                    break;
                case 'E':
                    ubicacion.setX(ubicacion.getX() + 1);
                    break;
                case 'O':
                    ubicacion.setX(ubicacion.getX() - 1);
                    break;
            }

        }
        System.out.println(nick + " avanzó a la position de: (" + ubicacion.getX() + ", " + ubicacion.getY() + ").");

    }

}
