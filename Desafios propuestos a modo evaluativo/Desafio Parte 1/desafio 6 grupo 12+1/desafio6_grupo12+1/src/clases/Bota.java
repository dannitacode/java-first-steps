
package clases;


public class Bota extends Zapato{
    //ATRIBUTOS
    private String material;
    private int talla;
    //CONSTRUCTOR CON SUS ATRIBUTOS Y LOS HEREDADOS DE ZAPATO
    public Bota(String nombre, double precio, int stock, String material, int talla) {
        super(nombre, precio, stock);
        this.material=material;
        this.talla=talla;
    }
    //METODO SOBREESCRITO QUE CALCULA EL PRECIO ESPECIFICAMENTE PARA BOTA
    @Override
    public void calcularPrecio() {
        precio+=(precio*0.05);
    }
    //TO STRING
    @Override
    public String toString() {
        return "Bota{" + "material=" + material + ", talla=" + talla + '}';
    }
    @Override
    public void mostrarInformacion(){
        super.mostrarInformacion();
        System.out.println("Material: "+material);
        System.out.println("talla: "+talla);
    }
}
