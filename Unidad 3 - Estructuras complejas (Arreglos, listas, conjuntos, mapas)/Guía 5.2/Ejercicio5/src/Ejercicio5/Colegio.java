package Ejercicio5;
// author @dannita

import java.util.ArrayList;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class Colegio {

    Map<Long, Alumno> alumnos;

    public Colegio() {
        this.alumnos = new LinkedHashMap<>();
    }

    public void agregarAlumno(Alumno alumno) { // Para esto no utilizo los métodos hashcode-equals, no hizo falta ya que de igual forma el segundo sobrescribe al primero, y no debe pasar eso, no debe guardarse el segundo.
        if (!alumnos.containsKey(alumno.getLegajo())) {
            alumnos.put(alumno.getLegajo(), alumno);
        }
    }

    public void removerAlumno(long legajo) {
        Alumno aux = alumnos.remove(legajo);
        System.out.println("Se ha removido a: " + aux);
    }

    public void listaAlumnosApellido() {
        List<Alumno> aux = new ArrayList<>();
        for (Map.Entry<Long, Alumno> entry : alumnos.entrySet()) {
            aux.add(entry.getValue());
        }
        aux.sort(Comparator.comparing(Alumno::getApellido));
        for (Alumno a : aux) {
            System.out.println(a);
        }
    }

    public void listaAlumnosApellidosPorCaracter(char inicialApellido) {
        String caracter = String.valueOf(inicialApellido).toUpperCase();
        List<Alumno> aux = new ArrayList<>();
        for (Map.Entry<Long, Alumno> entry : alumnos.entrySet()) {
            Alumno alumno = entry.getValue();
            if (alumno.getApellido().startsWith(caracter)) {
                aux.add(entry.getValue());
            }
        }
        for (Alumno alumno : aux) {
            System.out.println(alumno);
        }
    }

}
