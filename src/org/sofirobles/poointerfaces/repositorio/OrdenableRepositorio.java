package org.sofirobles.poointerfaces.repositorio;

import org.sofirobles.poointerfaces.modelo.Cliente;

import java.util.List;

public interface OrdenableRepositorio {
    List<Cliente> listar(String campo, Direccion dir);// dir asc o desc
}