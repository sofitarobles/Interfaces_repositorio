package org.sofirobles.poointerfaces.repositorio.vista;

import org.sofirobles.poointerfaces.repositorio.modelo.Cliente;

import java.util.List;

@FunctionalInterface
public interface Vista {
    void mostrar(List<Cliente> clientes);
}
