package org.sofirobles.poointerfaces.repositorio;

import org.sofirobles.poointerfaces.modelo.Cliente;

import java.util.List;

public interface CrudRepositorio {
    List<Cliente> listar();
    Cliente porId(Integer id); //obtener el cliente por id
    void crearCliente(Cliente cliente);
    void editar(Cliente cliente);
    void eliminar(Integer id);


}
