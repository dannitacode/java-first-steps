package G4_barcoEjerciciosExtras1;
// author @dannita

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.Scanner;

public class Alquiler {

    Scanner entrada = new Scanner(System.in);

    private String nombre;
    private String documento;
    private LocalDate fechaDeAlquiler;
    private LocalDate fechaDeDevolucion;
    private String posicionDeAmarre;
    private double precioFinal;
    public Barco barco;

    public Alquiler(String amarre, Barco barco) {
        posicionDeAmarre = amarre;
        this.barco = barco;
    }

    public String getNombre() {
        return nombre;
    }

    public String getDocumento() {
        return documento;
    }

    public LocalDate getFechaDeAlquiler() {
        return fechaDeAlquiler;
    }

    public LocalDate getFechaDeDevolucion() {
        return fechaDeDevolucion;
    }

    public String getPosicionDeAmarre() {
        return posicionDeAmarre;
    }

    public double getPrecioFinal() {
        return precioFinal;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setDocumento(String documento) {
        this.documento = documento;
    }

    public void setFechaDeDevolucion(LocalDate fechaDeDevolucion) {
        this.fechaDeDevolucion = fechaDeDevolucion;
    }

    public void setFechaDeAlquiler(LocalDate fechaDeAlquiler) {
        this.fechaDeAlquiler = fechaDeAlquiler;
    }

    public void setPosicionDeAmarre(String posicionDeAmarre) {
        this.posicionDeAmarre = posicionDeAmarre;
    }

    public void setPrecioFinal(double precioFinal) {
        this.precioFinal = precioFinal;
    }

    public double costoAlquiler() {
        long ocupacionDeDias = ChronoUnit.DAYS.between(fechaDeAlquiler, fechaDeDevolucion);
        return barco.moduloBase() * ocupacionDeDias;

    }

    @Override
    public String toString() {
        return "\n· Nombre: " + this.nombre + "\n· Documento: " + this.documento + "\n· Fecha de alquiler: " + this.fechaDeAlquiler + "\n· Fecha de devolucion: " + this.fechaDeDevolucion + "\n· Posición de amarre: " + this.posicionDeAmarre + "\n· Costo final: US$" + this.precioFinal;
    }

    public void mostrarDetalles() {
        System.out.println(toString());
    }

}
