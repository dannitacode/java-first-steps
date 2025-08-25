package Ejercicio3;
// author @dannita

import java.util.ArrayList;
import java.util.Map;
import java.util.HashMap;
import java.util.List;

public class Directorio {

    Map<String, Cliente> clientes;

    public Directorio() {
        this.clientes = new HashMap<>();
    }

    public void agregarCliente(String numeroDeTelefono, Cliente cliente) {
        clientes.put(numeroDeTelefono, cliente);
        System.out.println("---Cliente---" + cliente);
    }

    public Cliente buscarCliente(String numeroDeTelefono) {
        return clientes.get(numeroDeTelefono);
    }

    public List<String> buscarTelefono(String apellido) {
        List<String> aux = new ArrayList<>();
        for (Map.Entry<String, Cliente> entry : clientes.entrySet()) {
            Cliente cliente = entry.getValue();
            if (cliente.getApellido().equalsIgnoreCase(apellido)) {
                aux.add(entry.getKey());
            }
        }
        return aux;
    }

    public List<Cliente> buscarClientesPorCiudad(String ciudad) {
        List<Cliente> aux = new ArrayList<>();
        for (Map.Entry<String, Cliente> entry : clientes.entrySet()) {
            Cliente cliente = entry.getValue();
            if (cliente.getCiudad().equalsIgnoreCase(ciudad)) {
                aux.add(entry.getValue());
            }
        }
        return aux;
    }

    public void borrarCliente(String numeroDeTelefono) {
        Cliente aux = clientes.remove(numeroDeTelefono);
        System.out.println("---Cliente borrado---" + aux);
    }
}
