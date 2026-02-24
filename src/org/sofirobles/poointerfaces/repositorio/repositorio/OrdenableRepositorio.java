package org.sofirobles.poointerfaces.repositorio.repositorio;

import org.sofirobles.poointerfaces.repositorio.modelo.Cliente;

import java.util.List;

public interface OrdenableRepositorio {
    List<Cliente> listar(String campo, Direccion dir);// dir asc o desc
}