package DesafioParte3;
// author @dannita

import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.List;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) throws InputMismatchException, NullPointerException {
        Scanner sc = new Scanner(System.in);
        final int TAM = 6;
        Candidato[] listaCandidatos = new Candidato[TAM];
        int contadorP = 0;
        int contadorG = 0;
        int contadorA = 0;

        try {
            do {
                System.out.println("---Candidato Presidente---");
                System.out.println("Nombre: ");
                String nombre = sc.nextLine();
                System.out.println("País: ");
                String pais = sc.nextLine();
                System.out.println("Partido: ");
                String partido = sc.nextLine();
                System.out.println("Votos: ");
                int votos = sc.nextInt();
                if (votos < 0) {
                    throw new InputMismatchException("Error: Los votos no tienen que ser negativos.");
                }
                sc.nextLine();
                Candidato candidatoP = new Presidente(nombre, pais, partido, votos);
                for (int i = 0; i < listaCandidatos.length; i++) {
                    if (listaCandidatos[i] == null) {
                        listaCandidatos[i] = candidatoP;
                        contadorP++;
                        break;
                    }
                }
            } while (contadorP < 2);

            do {
                System.out.println("---Candidato Gobernador---");
                System.out.println("Nombre: ");
                String nombre = sc.nextLine();
                System.out.println("Provincia: ");
                String provincia = sc.nextLine();
                System.out.println("Partido: ");
                String partido = sc.nextLine();
                System.out.println("Votos: ");
                int votos = sc.nextInt();
                if (votos < 0) {
                    throw new InputMismatchException("Error: Los votos no tienen que ser negativos.");
                }
                sc.nextLine();
                Candidato candidatoG = new Gobernador(nombre, provincia, partido, votos);
                for (int i = 0; i < listaCandidatos.length; i++) {
                    if (listaCandidatos[i] == null) {
                        listaCandidatos[i] = candidatoG;
                        contadorG++;
                        break;
                    }
                }
            } while (contadorG < 2);

            do {
                System.out.println("---Candidato Alcalde---");
                System.out.println("Nombre: ");
                String nombre = sc.nextLine();
                System.out.println("Ciudad: ");
                String ciudad = sc.nextLine();
                System.out.println("Partido: ");
                String partido = sc.nextLine();
                System.out.println("Votos: ");
                int votos = sc.nextInt();
                if (votos < 0) {
                    throw new InputMismatchException("Error: Los votos no tienen que ser negativos.");
                }
                sc.nextLine();
                Candidato candidatoA = new Alcalde(nombre, ciudad, partido, votos);
                for (int i = 0; i < listaCandidatos.length; i++) {
                    if (listaCandidatos[i] == null) {
                        listaCandidatos[i] = candidatoA;
                        contadorA++;
                        break;
                    }
                }
            } while (contadorA < 2);

            for (Candidato lista : listaCandidatos) {
                lista.incrementarVotos(listaCandidatos);
                lista.mostrarInformacion();
            }

        } catch (InputMismatchException ime) {
            System.out.println(ime.getMessage());
        } catch (NullPointerException npe) {
        } finally {
            System.out.println("Vote con conciencia.");
        }

        List<Gobernador> listaGobernadores = new ArrayList<>();
        Gobernador auxG = null;
        for (int i = 0; i < listaCandidatos.length; i++) {
            if (listaCandidatos[i] instanceof Gobernador) {
                auxG = (Gobernador) listaCandidatos[i];
                listaGobernadores.add(auxG);
            }
        }
        List<Alcalde> listaAlcaldes = new ArrayList<>();
        Alcalde auxA = null;
        for (int i = 0; i < listaCandidatos.length; i++) {
            if (listaCandidatos[i] instanceof Alcalde) {
                auxA = (Alcalde) listaCandidatos[i];
                listaAlcaldes.add(auxA);
            }
        }

        for (Alcalde lista : listaAlcaldes) {
            lista.getPartido();
            lista.promoverCandidato("Estamos juntos.");
        }

        System.out.println("Lista gobernadores: ");
        int countB = 0;
        while (countB < listaGobernadores.size()) {
            for (Gobernador lista : listaGobernadores) {
                lista.mostrarInformacion();
                countB++;
            }
        }

        System.out.println("Lista alcaldes: ");
        int countA = 0;
        while (countA < listaGobernadores.size()) {
            for (Alcalde lista : listaAlcaldes) {
                lista.mostrarInformacion();
                countA++;
            }
        }
    }
}
