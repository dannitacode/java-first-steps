package Ejercicio2;
// author @dannita

import java.time.LocalDate;

public class Empleado {

    private String nombre;
    private String apellido;
    private String documento;
    private LocalDate fechaDeIngreso;

    public Empleado(String nombre, String apellido, String documento, LocalDate fechaDeIngreso) {
        this.nombre = nombre;
        this.apellido = apellido;
        this.documento = documento;
        this.fechaDeIngreso = fechaDeIngreso;
    }

    public String getNombre() {
        return nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public String getDocumento() {
        return documento;
    }

    public LocalDate getFechaDeIngreso() {
        return fechaDeIngreso;
    }

    @Override
    public String toString() {
        return "\n- Nombre: " + nombre + " " + apellido + "\n- Documento: " + documento + "\n- Fecha de ingreso: " + fechaDeIngreso;
    }
}
