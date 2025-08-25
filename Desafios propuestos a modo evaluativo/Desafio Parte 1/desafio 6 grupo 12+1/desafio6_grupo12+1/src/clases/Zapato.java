
package clases;


public abstract class Zapato {
    //ATRIBUTOS
   protected String  nombre;
   protected Double precio;
   protected int stock;
   //CONSTRUCTOR
    public Zapato(String nombre, double precio, int stock) {
        this.nombre = nombre;
        this.precio = precio;
        this.stock = stock;
    }
    //GETTERS&SETTERS
    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public Double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }

    public int getStock() {
        return stock;
    }

    public void setStock(int stock) {
        this.stock = stock;
    }
    //MUESTRA LA INFORMACION DE EL ZAPATO
   public void mostrarInformacion(){
       System.out.println("Nombre: "+this.nombre);
       System.out.println("Precio: "+this.precio);
       System.out.println("Stock: "+this.stock);
   }
   //METODO ABSTRACTO PARA CALCULAR PRECIO DE CADA TIPO DE ZAPATO
   public abstract void calcularPrecio();
}
