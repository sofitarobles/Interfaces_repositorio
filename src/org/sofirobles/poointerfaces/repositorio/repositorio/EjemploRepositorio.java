package org.sofirobles.poointerfaces.repositorio.repositorio;

import org.sofirobles.poointerfaces.repositorio.modelo.Cliente;
import org.sofirobles.poointerfaces.repositorio.vista.EjemploVista;
import org.sofirobles.poointerfaces.repositorio.vista.Vista;

import java.util.List;

public class EjemploRepositorio {
    public static void main(String[] args) {

        CrudRepositorio repo = new ClienteListRepositorio();
        repo.crearCliente(new Cliente("Sofia", "Robles"));
        repo.crearCliente(new Cliente("Carlos", "Lopez"));
        repo.crearCliente(new Cliente("Lucia", "Martinez"));

        List<Cliente> clientes = repo.listar();

        System.out.println("===Ver por pantalla===");
        Vista vista = new EjemploVista();
        vista.mostrar(clientes);

        System.out.println("======paginable=======");

        List<Cliente> paginable = ((PaginableRepositorio) repo).listar(1, 3);
        paginable.forEach(System.out::println);

        System.out.println("==== ordenar ====");
        List<Cliente> clientesOrdenAsc = ((OrdenableRepositorio) repo)
                .listar("nombre", Direccion.ASC);
        for (Cliente c : clientesOrdenAsc) {
            System.out.println(c);

            System.out.println("=== editar ===");
            Cliente beaActualizar = new Cliente("Bea", "Mena");
            beaActualizar.setId(2);
            repo.editar(beaActualizar);
            System.out.println(repo.porId(2));
        }
        List<Cliente> clientesOrdenAsc2 = ((OrdenableRepositorio) repo)
                .listar("nombre", Direccion.ASC);
        for (Cliente c : clientesOrdenAsc2) {
            System.out.println(c);
        }
    }
}
