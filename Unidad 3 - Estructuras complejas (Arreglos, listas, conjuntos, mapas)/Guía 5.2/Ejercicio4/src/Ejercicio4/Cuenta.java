package Ejercicio4;
// author @dannita

import java.time.LocalDate;
import java.util.LinkedList;

public class Cuenta {

    private long numero;
    private double saldo;
    private double interesAnual;
    private Cliente titularDeLaCuenta;
    private LinkedList<Movimiento> movimientos;

    public Cuenta(long numero, Cliente titularDeLaCuenta) {
        this.numero = numero;
        this.titularDeLaCuenta = titularDeLaCuenta;
        this.movimientos = new LinkedList<>();
    }

    public void depositar(double cantidad) {
        if (cantidad > 0) {
            this.saldo += cantidad;
            System.out.println("Se depositaron " + cantidad + " a la cuenta.");
            Movimiento movimiento = new Movimiento(LocalDate.now(), 'D', cantidad, saldo);
            movimientos.add(movimiento);
        }
    }

    public void extraer(double cantidad) {
        if (saldo > cantidad && cantidad > 0) {
            saldo -= cantidad;
            System.out.println("Se extrajeron " + cantidad + " de la cuenta.");
            Movimiento movimiento = new Movimiento(LocalDate.now(), 'E', cantidad, saldo);
            movimientos.add(movimiento);
        }
    }

    public void cambiarInteresAnual(double valor) {
        this.interesAnual = valor;
        System.out.println(this.interesAnual);
    }

    public Cliente verTitular() {
        System.out.println("---Titular de la cuenta---");
        return titularDeLaCuenta;
    }

    public double verSaldo() {
        System.out.println("Saldo actual: ");
        return this.saldo;
    }

    public void listarMovimientos() {
        System.out.println("Movimientos: ");
        for (Movimiento aux : movimientos) {
            System.out.println(aux);
        }
    }
}
