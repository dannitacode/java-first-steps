package EjercicioSiete;

public class MainRobot {

    public static void main(String[] args) {
        Robot robot1 = new Robot("Tito");

        robot1.avanzar(5000);
        System.out.println(robot1);
        robot1.avanzar(1);
        System.out.println(robot1);
    }
}
