package CollectionPrueba;
// author @dannita

import java.util.ArrayList;


public class Concesionaria {

    private String nombre;
    private ArrayList<Auto> autos;

    public Concesionaria(String nombre) {
        this.nombre = nombre;
        this.autos = new ArrayList();
    }
    
    public void agregarAuto(Auto a) {
        this.autos.add(a);
    }
    
    public void removerAuto(Auto a) {
        this.autos.remove(a);
    }
    
    
    public void mostrarAutos() {
        if (autos.isEmpty()) {
            System.out.println("No hay autos para mostrar.");
        } else {
            for (int i = 0; i < autos.size(); i++) {
                System.out.println(autos.get(i));
            }
        }
    }
    
    
}
