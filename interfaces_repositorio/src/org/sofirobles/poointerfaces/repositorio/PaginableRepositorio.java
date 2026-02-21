package org.sofirobles.poointerfaces.repositorio;

import org.sofirobles.poointerfaces.modelo.Cliente;

import java.util.List;

public interface PaginableRepositorio {

    List<Cliente> listar(int desde, int hasta);
}
