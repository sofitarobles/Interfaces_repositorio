package org.sofirobles.poointerfaces.repositorio.repositorio;

import org.sofirobles.poointerfaces.repositorio.modelo.Cliente;

import java.util.List;

public interface PaginableRepositorio {
    List<Cliente> listar(int desde, int hasta);
}
