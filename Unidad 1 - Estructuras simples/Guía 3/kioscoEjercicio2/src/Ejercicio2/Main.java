package Ejercicio2;
// author @dannita

import java.time.LocalDate;

public class Main {

    public static void main(String[] args) {

        Kiosco kiosco1 = new Kiosco("Av. España 1701", "Don Pepe", "20-12345678-9");
        Empleado empleado1 = new Empleado("Ana", "Orrego", "32900209", LocalDate.of(2020, 3, 12));
        Empleado empleado2 = new Empleado("Martina", "Diestra", "23202220", LocalDate.of(2017, 11, 5));
        Empleado empleado3 = new Empleado("José", "Sáez", "42845927", LocalDate.of(2024, 6, 18));

        kiosco1.contratarEmpleado(empleado1);
        kiosco1.contratarEmpleado(empleado2);
        kiosco1.contratarEmpleado(empleado3);

        kiosco1.mostrarInfo();

        System.out.println(kiosco1.empleadoMasAntiguo());
    }
}
