package DesafioFinal;
// author @dannita

import java.time.LocalDate;
import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) throws InputMismatchException, Exception {
        Scanner sc = new Scanner(System.in);
        Carrera triatlonGarcia = new Carrera(LocalDate.now(), "Larga", "Carretera");
        int contador = 0;

        try {
            do {
                System.out.println("Numero de participante: ");
                int numeroParticipante = sc.nextInt();
                if (numeroParticipante < 0) {
                    throw new InputMismatchException();
                }
                sc.nextLine();
                System.out.println("Nombre: ");
                String nombre = sc.nextLine();
                System.out.println("Postura (1 - 3): ");
                int postura = sc.nextInt();
                if (postura <= 0 || postura > 3) {
                    throw new InputMismatchException();
                }
                System.out.println("Resistencia (0 - 60): ");
                int resistencia = sc.nextInt();
                if (resistencia < 0 || resistencia > 60) {
                    throw new InputMismatchException();
                }
                System.out.println("Velocidad (0 - 100): ");
                int velocidad = sc.nextInt();
                if (velocidad < 0 || velocidad > 100) {
                    throw new InputMismatchException();
                }
                System.out.println("Fuerza (0,1 - 10,0)");
                double fuerza = sc.nextDouble();
                if (fuerza < 0 || fuerza > 10) {
                    throw new InputMismatchException();
                }
                System.out.println("Nro de serie de bicicleta: ");
                int nroSerie = sc.nextInt();
                if (nroSerie < 0) {
                    throw new InputMismatchException("El numero de serie no puede ser negativo.");
                }
                System.out.println("Rodado (20 - 26 - 29): ");
                int rodado = sc.nextInt();
                if (rodado < 0) {
                    throw new InputMismatchException("La postura no puede ser negativa.");
                }
                Bicicleta bicicleta = new Bicicleta(nroSerie, rodado);
                Triatleta triatleta = new Triatleta(postura, resistencia, velocidad, fuerza, numeroParticipante, nombre);
                triatlonGarcia.agregarAtleta(triatleta);
                triatleta.nadar();
                triatleta.correr();
                triatleta.pedalear(bicicleta);
                contador++;

            } while (contador < 3);

        } catch (InputMismatchException ime) {
            System.out.println("Error en datos de atleta!");
        } catch (Exception e) {
            System.out.println("Error en datos de atleta!");
        } finally {
            System.out.println("Buena suerte en la carrera...");
        }

        System.out.println("Atletas ordenados por nombre de forma descendente: ");
        triatlonGarcia.ordenPorNombre();
        System.out.println("Atletas: ");
        triatlonGarcia.mostrarAtleta();

        System.out.println("Atletas ordenados por tiempo de forma ascendente (podio): ");
        triatlonGarcia.ordenPorTiempoTotal();

        // podio
        try {
            for (int i = 0; i < 4; i++) { // DARÍA INDEXOUTOFBOUNDS
                Triatleta aux = triatlonGarcia.getAtletas().get(i);
                System.out.println((i + 1) + " lugar:" + aux.getNombre() + " con su tiempo de: " + aux.getTiempoTotal());
            }
        } catch (IndexOutOfBoundsException asd) {
            System.out.println(asd.fillInStackTrace());
        }

    }
}
