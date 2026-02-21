package org.sofirobles.poointerfaces.repositorio.vista;

import org.sofirobles.poointerfaces.repositorio.modelo.Cliente;

import java.util.List;

public class EjemploVista implements Vista{

    @Override
    public void mostrar(List<Cliente> clientes) {
        clientes.forEach(System.out::println);
    }
}
