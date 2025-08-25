package Utilidades;

// @author Danna García

import DesafioParte2.Zapato;
import java.util.Comparator;

public class Comparador {
    
    public static Comparator<Zapato> ordernaPorPrecio = new Comparator<Zapato>() {
        
        @Override
        public int compare(Zapato z1, Zapato z2) {
            return z1.getPrecio().compareTo(z2.getPrecio());
        }
    };
}
