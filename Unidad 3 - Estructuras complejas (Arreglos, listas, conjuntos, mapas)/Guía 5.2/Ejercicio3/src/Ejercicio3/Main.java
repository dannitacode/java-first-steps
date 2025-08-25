package Ejercicio3;
// author @dannita

public class Main {

    public static void main(String[] args) {

        Directorio directorio = new Directorio();
        Cliente cliente1 = new Cliente("46545409", "Danna", "Garcia", "San Luis", "Las Cananas");
        Cliente cliente2 = new Cliente("43649847", "Agustin", "Chirino", "Merlo", "Las Cananas");
        Cliente cliente3 = new Cliente("23202227", "Alejandra", "Garcia", "San Luis", "Las Cananas");
        Cliente cliente4 = new Cliente("6419857", "Maria del Carmen", "Garro", "San Luis", "San Francisco");
        Cliente cliente5 = new Cliente("24780939", "Nora", "Garcia", "Merlo", "San Francisco");

        System.out.println("Agregando clientes al directorio...");
        directorio.agregarCliente("2664875596", cliente1);
        directorio.agregarCliente("2664677700", cliente2);
        directorio.agregarCliente("2664849695", cliente3);
        directorio.agregarCliente("2664295133", cliente4);
        directorio.agregarCliente("2664133103", cliente5);
        System.out.println("Buscando cliente por su número...");
        System.out.println(directorio.buscarCliente("2664849695"));
        System.out.println("Buscando número telefónico de un cliente por su apellido...");
        System.out.println(directorio.buscarTelefono("Chirino"));
        System.out.println("\nBuscando clientes por su ciudad...");
        System.out.println(directorio.buscarClientesPorCiudad("San Luis"));
        System.out.println("\nBorrando cliente...");
        directorio.borrarCliente("2664295133");

    }
}
