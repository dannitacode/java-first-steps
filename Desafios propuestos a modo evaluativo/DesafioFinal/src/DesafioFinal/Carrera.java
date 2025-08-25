package DesafioFinal;
// author @dannita

import Utilidades.Comparador;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Carrera {

    private LocalDate fecha;
    private String distancia;
    private String circuito;
    private List<Triatleta> atletas;

    public Carrera(LocalDate fecha, String distancia, String circuito) {
        this.fecha = fecha;
        this.distancia = distancia;
        this.circuito = circuito;
        this.atletas = new ArrayList<>();
    }

    public List<Triatleta> getAtletas() {
        return atletas;
    }

    public void agregarAtleta(Triatleta participante) {
        atletas.add(participante);
    }

    public void mostrarAtleta() {
        for (Triatleta atleta : atletas) {
            atleta.mostrarInfo();
        }
    }

    public void ordenPorNombre() {
        Collections.sort(atletas, Comparador.POR_NOMBRE);
        for (Triatleta atleta : atletas) {
            System.out.println(atleta.getNombre());
        }
    }

    public void ordenPorTiempoTotal() {
        Collections.sort(atletas, Comparador.POR_TIEMPO_TOTAL);
        for (Triatleta atleta : atletas) {
            atleta.mostrarInfo();
        }
    }
}
