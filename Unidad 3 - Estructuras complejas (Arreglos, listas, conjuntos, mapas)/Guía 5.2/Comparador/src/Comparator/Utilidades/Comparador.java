package Comparator.Utilidades;

// @author Danna García
import Comparator.Persona;
import java.util.Comparator;

public class Comparador {

    public static final Comparator<Persona> POR_NOMBRE = new Comparator<Persona>() {
        @Override
        public int compare(Persona p1, Persona p2) {
            return p1.getNombre().compareTo(p2.getNombre());
        }
    };
    
    public static final Comparator<Persona> POR_EDAD = new Comparator<Persona>() {
        @Override
        public int compare(Persona p1, Persona p2) {
            return Integer.compare(p1.getEdad(), p2.getEdad());
        }
    };
    
    public static final Comparator<Persona> POR_PAIS = new Comparator<Persona>() {
        @Override
        public int compare(Persona p1, Persona p2) {
            return p1.getPais().compareTo(p2.getPais());
        }
    };

}
