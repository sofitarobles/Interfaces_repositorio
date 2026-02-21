package org.sofirobles.poointerfaces.repositorio.repositorio;

import org.sofirobles.poointerfaces.repositorio.modelo.Cliente;

import java.util.List;

public interface CrudRepositorio {
    List<Cliente> listar();
    Cliente porId(Integer id); //obtener el cliente por id
    void crearCliente(Cliente cliente);
    void editar(Cliente cliente);
    void eliminar(Integer id);


}
