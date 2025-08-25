package Ejercicio2;
// author @dannita

public class Kiosco {

    private String direccion;
    private String nombre;
    private String cuit;
    public Empleado empleado1;
    public Empleado empleado2;
    public Empleado empleado3;

    public Kiosco(String direccion, String nombre, String cuit) {
        this.direccion = direccion;
        this.nombre = nombre;
        this.cuit = cuit;
    }

    public void contratarEmpleado(Empleado empleado) {
        if (empleado1 == null) {
            empleado1 = empleado;
        } else if (empleado2 == null) {
            empleado2 = empleado;
        } else if (empleado3 == null) {
            empleado3 = empleado;
        }
    }

    public String empleadoMasAntiguo() {
        if (empleado1.getFechaDeIngreso().isBefore(empleado2.getFechaDeIngreso()) && empleado1.getFechaDeIngreso().isBefore(empleado3.getFechaDeIngreso())) {
            return "\nEl empleado con mayor antiguedad de los tres es: " + empleado1.getNombre() + empleado1.getApellido() + ", que ingresó en la fecha del " + empleado1.getFechaDeIngreso() + ".\n";
        } else if (empleado2.getFechaDeIngreso().isBefore(empleado2.getFechaDeIngreso()) && empleado2.getFechaDeIngreso().isBefore(empleado3.getFechaDeIngreso())) {
            return "\nEl empleado con mayor antiguedad de los tres es: " + empleado2.getNombre() + empleado2.getApellido() + ", que ingresó en la fecha del " + empleado2.getFechaDeIngreso() + ".\n";
        } else {
            return "\nEl empleado con mayor antiguedad de los tres es: " + empleado3.getNombre() + " " + empleado3.getApellido() + ", que ingresó en la fecha del " + empleado3.getFechaDeIngreso() + ".\n";
        }
    }

    @Override
    public String toString() {
        return "Dirreción del Kiosco: " + direccion + "\nNombre: " + nombre + "\nCUIT: " + cuit + "\n-------------------------------------" + "\nEmpleados registrados: " + "\n" + empleado1.toString() + "\n" + empleado2.toString() + "\n" + empleado3.toString();
    }

    public void mostrarInfo() {
        System.out.println(toString());
    }
}
