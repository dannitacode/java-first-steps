package EjercicioSiete;
// author @dannita

public class Robot {

    private double bateria = 500;
    private String nombre;

    public Robot(String nombre) {
        this.nombre = nombre;
    }

    public double getBateria() {
        return bateria;
    }

    public String getNombre() {
        return nombre;
    }

    public void avanzar(double pasos) {

        for (int j = 1; j <= pasos; j++) {
            double consumoDeBateria = 0.1;
            System.out.println(nombre + " avanzó " + j + " pasos.");
            
            if (bateria >= consumoDeBateria) {
                bateria -= consumoDeBateria;
                
            } else {
                System.out.println("La batería de " + nombre + " es insuficiente.");
                bateria = 0.1;
                break;
            }
        }
    }

    public boolean bateriaVacia() {
        return bateria <= 0;
    }

    public String porcentaje() {
        return getBateria() + "%";
    }

    @Override
    public String toString() {
        return String.format("\nBatería restante: %s \n¿Cuenta con batería para ejecutar más pasos?: %s", porcentaje(), (bateriaVacia() ? "No" : "Sí"));
    }
}
