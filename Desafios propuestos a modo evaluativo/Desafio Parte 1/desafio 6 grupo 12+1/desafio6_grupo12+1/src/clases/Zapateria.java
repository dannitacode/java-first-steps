
package clases;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import utilidades.Comparador;


public class Zapateria {
    ArrayList<Zapato> inventario;

    public Zapateria() {
        this.inventario = new ArrayList();
    }

    public ArrayList<Zapato> getInventario() {
        return inventario;
    }

    public void setInventario(ArrayList<Zapato> inventario) {
        this.inventario = inventario;
    }
    
    public void agregarZapato(Zapato zapato){
        inventario.add(zapato);
    }
    
    public void mostrarInventario(){
        for (Zapato zapato : inventario) {
            System.out.println(zapato);
        }
    }
    
    public void contarCategoria(){
        int cont1=0,cont2=0, cont3=0;
        for (Zapato zapato : inventario) {
            if(zapato instanceof Sandalia){
               cont1++;   
        }else{
                if(zapato instanceof Zapatilla){
                    cont2++;
                }else{
                    if(zapato instanceof Bota){
                        cont3++;
                    }
                }
            }
            
        }
        System.out.println("Cantidad de sandalias: "+cont1);
        System.out.println("Cantidad de zapatillas: "+cont2);
        System.out.println("Cantidad de botas: "+cont3);
    }
    
    public double sumaTotal(){
        double suma=0;
        for (Zapato zapato : inventario) {
            suma+=zapato.getPrecio();
        }
        return suma;
    }
    
    public void ordenarPorPrecio(){
        Collections.sort(inventario,Comparador.ordenaPorPrecio);
        for (Zapato zapato : inventario) {
            System.out.println(zapato);
            
        }
}
}    

