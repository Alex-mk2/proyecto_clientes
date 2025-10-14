package com.proyecto.clientes;

import com.proyecto.clientes.repository.clienteRepository;
import com.proyecto.clientes.service.clienteService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.InjectMocks;
import org.mockito.MockitoAnnotations;
import com.proyecto.clientes.entity.clienteEntity;

import static org.mockito.Mockito.when;


class ClientesTest {
    @InjectMocks
    private clienteService clienteService;

    @Mock
    private clienteRepository clienteRepository;

    @BeforeEach
    public void setUp(){
        MockitoAnnotations.openMocks(this);
    }

    @Test
    public void testCreateCliente(){
        clienteEntity cliente = new clienteEntity();
        cliente.setId_cliente(1L);
        cliente.setNombre("Juan Perez");
        cliente.setEmail("juan@gmail.com");
        cliente.setTelefono("123456789");
        clienteRepository.save(cliente);
        when(clienteRepository.save(cliente)).thenReturn(cliente);
        clienteEntity createdCliente = clienteService.createCliente(cliente);
        assert createdCliente != null;
        assert createdCliente.getNombre().equals("Juan Perez");
        assert createdCliente.getEmail().equals("juan@gmail.com");
    }

    @Test
    public void testGetClienteById() {
        clienteEntity cliente = new clienteEntity();
        cliente.setId_cliente(1L);
        cliente.setNombre("Juan Perez");
        cliente.setEmail("juan@gmail.com");
        cliente.setTelefono("123456789");
        clienteRepository.save(cliente);
        when(clienteRepository.findById(1L)).thenReturn(java.util.Optional.of(cliente));
        clienteEntity foundCliente = clienteService.getClienteById(1L);
        assert foundCliente != null;
        assert foundCliente.getNombre().equals("Juan Perez");
        assert foundCliente.getEmail().equals("juan@gmail.com");


    }

    @Test
    public void testUpdateCliente() {
        clienteEntity cliente = new clienteEntity();
        cliente.setId_cliente(1L);
        cliente.setNombre("Juan Perez");
        cliente.setEmail("aaa@gmail.com");
        cliente.setTelefono("123456789");
        clienteRepository.save(cliente);
        when(clienteRepository.findById(1L)).thenReturn(java.util.Optional.of(cliente));
        cliente.setNombre("Pedro Gomez");
        when(clienteRepository.save(cliente)).thenReturn(cliente);
        clienteEntity updatedCliente = clienteService.updateCliente(1L, cliente);
        assert updatedCliente != null;
        assert updatedCliente.getNombre().equals("Pedro Gomez");
    }

    @Test
    public void testDeleteCliente() {
        clienteEntity cliente = new clienteEntity();
        cliente.setId_cliente(1L);
        cliente.setNombre("Juan Perez");
        cliente.setEmail("juan@gmail.com");
        cliente.setTelefono("123456789");
        clienteRepository.save(cliente);
        clienteService.deleteCliente(1L);

        when(clienteRepository.findById(1L)).thenReturn(java.util.Optional.empty());
        clienteEntity deletedCliente = clienteService.getClienteById(1L);
        assert deletedCliente == null;
    }
}
