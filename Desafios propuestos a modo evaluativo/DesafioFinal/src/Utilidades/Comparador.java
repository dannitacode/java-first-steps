package Utilidades;

// @author Danna García

import DesafioFinal.Triatleta;
import java.util.Comparator;


public class Comparador {

    public static final Comparator<Triatleta> POR_NOMBRE = new Comparator<Triatleta>() {
        @Override
        public int compare(Triatleta t1, Triatleta t2) {
            return t2.getNombre().compareTo(t1.getNombre());
        }
        
    };
    
    public static final Comparator<Triatleta> POR_TIEMPO_TOTAL = new Comparator<Triatleta>() {
        @Override
        public int compare(Triatleta t1, Triatleta t2) {
            return Double.compare(t1.getTiempoTotal(), t2.getTiempoTotal());
        }
    };
}
