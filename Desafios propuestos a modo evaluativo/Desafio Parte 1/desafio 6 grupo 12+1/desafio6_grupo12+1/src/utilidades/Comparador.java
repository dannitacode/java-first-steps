
package utilidades;

import clases.Zapato;
import java.util.Comparator;


public class Comparador {
    public static Comparator<Zapato> ordenaPorPrecio = new Comparator<Zapato>() {
        @Override
        public int compare(Zapato o1, Zapato o2) {
            return o1.getPrecio().compareTo(o2.getPrecio());
        }
    };
    

   
       
}
