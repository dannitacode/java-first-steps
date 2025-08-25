
package clases;

import utilidades.Oferta;


public class Zapatilla extends Zapato implements Oferta{
    //ATRIBUTOS
    private String marca;
    private String color;
    //CONSTRUCTOR CON SUS ATRIBUTOS Y LOS HEREDADOS DE ZAPATO
    public Zapatilla(String nombre, double precio, int stock, String marca, String color) {
        super(nombre, precio, stock);
        this.marca=marca;
        this.color=color;
                
    }
    //METODO SOBREESCRITO QUE CALCULA EL PRECIO ESPECIFICAMENTE PARA ZAPATILLA
    @Override
    public void calcularPrecio() {
       precio+=(precio*0.20);
    }
    //TO STRING
    @Override
    public String toString() {
        return "Zapatilla{ " + "marca=" + marca + ", color=" + color + '}';
    }
    //METODO SOBREESCRITO QUE MUESTRA LA INFORMACION ESPECIFICAMENTE DE ZAPATILLA
    @Override
    public void mostrarInformacion(){
        super.mostrarInformacion();
        System.out.println("Marca: "+marca);
        System.out.println("Color: "+color);
    }

    @Override
    public void calcularDescuento(double porcentaje) {
        double descuento = getPrecio()*(porcentaje/100);
        setPrecio(getPrecio()-descuento);
    }
    
    
    
   
   
    
}
