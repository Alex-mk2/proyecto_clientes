package com.proyecto.clientes.repository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import com.proyecto.clientes.entity.clienteEntity;


@DataJpaTest
class clienteRepositoryH2IT {

    @Autowired
    private clienteRepository  clienteRepository;

    @Test
    void saveCliente(){
        clienteEntity cliente = new clienteEntity();
        cliente.setNombre("Juan Perez");
        cliente.setEmail("juan@gmail.com");
        cliente.setTelefono("123456789");
        clienteRepository.save(cliente);
        Long idGenerado = cliente.getId_cliente();
        clienteEntity foundCliente = clienteRepository.findById(idGenerado).orElse(null);
        assert foundCliente != null;
        assert foundCliente.getNombre().equals("Juan Perez");
    }

    @Test
    void findByIdCliente() {
        clienteEntity cliente = new clienteEntity();
        cliente.setNombre("Maria Lopez");
        cliente.setEmail("maria@gmail.com");
        cliente.setTelefono("987654321");
        clienteRepository.save(cliente);
        Long idGenerado = cliente.getId_cliente();
        clienteEntity foundCliente = clienteRepository.findById(idGenerado).orElse(null);
        assert foundCliente != null;
        assert foundCliente.getEmail().equals("maria@gmail.com");
    }

    @Test
    void deleteByIdCliente() {
        clienteEntity cliente = new clienteEntity();
        cliente.setNombre("Carlos Sanchez");
        cliente.setEmail("carlos@gmail.com");
        cliente.setTelefono("555555555");
        clienteRepository.save(cliente);
        Long idGenerado = cliente.getId_cliente();
        clienteRepository.deleteById(idGenerado);
        clienteEntity foundCliente = clienteRepository.findById(idGenerado).orElse(null);
        assert foundCliente == null;
    }

    @Test
    void updateCliente() {
        clienteEntity cliente = new clienteEntity();
        cliente.setNombre("Ana Torres");
        cliente.setEmail("ana@gmail.com");
        cliente.setTelefono("444444444");
        clienteRepository.save(cliente);
        cliente.setNombre("Ana Torres Updated");
        clienteRepository.save(cliente);
        Long idGenerado = cliente.getId_cliente();
        clienteEntity foundCliente = clienteRepository.findById(idGenerado).orElse(null);
        assert foundCliente != null;
        assert foundCliente.getNombre().equals("Ana Torres Updated");
    }
}
