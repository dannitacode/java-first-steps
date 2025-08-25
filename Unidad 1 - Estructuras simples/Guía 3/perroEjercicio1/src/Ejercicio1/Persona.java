package Ejercicio1;
// author @dannita

public class Persona {

    private String nombre;
    private String apellido;
    private int edad;
    private String documento;
    public Perro perro1;
    public Perro perro2;
    public Perro perro3;

    public Persona(String nombre, String apellido, int edad, String documento) {
        this.nombre = nombre;
        this.apellido = apellido;
        this.edad = edad;
        this.documento = documento;
    }

    public String getNombre() {
        return nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public int getEdad() {
        return edad;
    }

    public String getDocumento() {
        return documento;
    }

    public void adoptarPerro(Perro perro) {
        if (perro1 == null) {
            perro1 = perro;
        } else if (perro2 == null) {
            perro2 = perro;
        } else if (perro3 == null) {
            perro3 = perro;
        } else {
            System.out.println(nombre + " quiso adoptar a " + perro.getNombre() + " pero ya no tenía espacio en su hogar...\n");
        }

    }

    public String perroMasGrande() {
        if (perro1.getEdad() > perro2.getEdad() && perro1.getEdad() > perro3.getEdad()) {
            return "El perro mayor de los tres es: " + perro1.getNombre() + ", de " + perro1.getEdad() + " años." + "\n";
        } else if (perro2.getEdad() > perro1.getEdad() && perro2.getEdad() > perro3.getEdad()) {
            return "El perro mayor de los tres es: " + perro2.getNombre() + ", de " + perro2.getEdad() + " años." + "\n";
        } else {
            return "El perro mayor de los tres es: " + perro3.getNombre() + ", de " + perro3.getEdad() + " años." + "\n";
        }
    }

    @Override
    public String toString() {
        return "Nombre: " + nombre + " " + apellido + "\nEdad: " + edad + " años." + "\nDocumento: " + documento + "\nPerros que adoptó: " + "\n" + perro1.toString() + "\n" + perro2.toString() + "\n" + perro3.toString();
    }
}
