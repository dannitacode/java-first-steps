package Ejercicio4;
// author @dannita

import java.time.LocalDate;

public class Main {

    public static void main(String[] args) {

        Cliente cliente = new Cliente("Juan", "Lucero", "Merlo", LocalDate.of(1978, 7, 25));
        Cuenta cuenta = new Cuenta(1234, cliente);

        System.out.println(cuenta.verTitular());
        System.out.println(cuenta.verSaldo());
        cuenta.depositar(60000);
        System.out.println(cuenta.verSaldo());
        cuenta.extraer(10000);
        System.out.println(cuenta.verSaldo());
        cuenta.listarMovimientos();

    }
}
