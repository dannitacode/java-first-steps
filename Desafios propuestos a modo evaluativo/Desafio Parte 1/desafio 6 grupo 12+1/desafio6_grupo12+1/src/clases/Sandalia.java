
package clases;

public class Sandalia extends Zapato{
    //ATRIBUTOS
    private String estilo;
    private boolean plataforma;
    //CONSTRUCTOR CON SUS ATRIBUTOS Y LOS HEREDADOS DE ZAPATO
    public Sandalia(String nombre, double precio, int stock,String estilo, boolean plataforma) {
        super(nombre, precio, stock);
        this.estilo=estilo;
        this.plataforma=plataforma; 
    }
    //METODO SOBREESCRITO QUE CALCULA EL PRECIO ESPECIFICAMENTE PARA SANDALIA
    @Override
    public void calcularPrecio() {
        precio+=(precio*0.10);
    }
    //TO STRING
    @Override
    public String toString() {
        return "Sandalia{" + "estilo=" + estilo + ", plataforma=" + plataforma + '}';
    }
    @Override
    public void mostrarInformacion(){
        super.mostrarInformacion();
        System.out.println("Estilo: "+estilo);
        if(plataforma){
            System.out.println("Plataforma: si");
        }else{
            System.out.println("Plataforma: no");
        }
    }
}
