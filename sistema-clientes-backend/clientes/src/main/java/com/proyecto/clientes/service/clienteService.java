package com.proyecto.clientes.service;
import org.springframework.stereotype.Service;
import com.proyecto.clientes.repository.clienteRepository;
import com.proyecto.clientes.entity.clienteEntity;
import java.util.List;

@Service
public class clienteService {

    private final clienteRepository clienteRepository;

    public clienteService(clienteRepository clienteRepository) {
        this.clienteRepository = clienteRepository;
    }

    public clienteEntity createCliente(clienteEntity cliente) {
        return clienteRepository.save(cliente);
    }

    public clienteEntity getClienteById(Long id) {
        return clienteRepository.findById(id).orElse(null);
    }

    public clienteEntity updateCliente(Long id, clienteEntity clienteDetails) {
        clienteEntity cliente = clienteRepository.findById(id).orElse(null);
        if (cliente != null) {
            cliente.setNombre(clienteDetails.getNombre());
            cliente.setEmail(clienteDetails.getEmail());
            cliente.setTelefono(clienteDetails.getTelefono());
            cliente.setDireccion(clienteDetails.getDireccion());
            return clienteRepository.save(cliente);
        }
        return null;
    }

    public void deleteCliente(Long id) {
        clienteRepository.deleteById(id);
    }

    public List<clienteEntity> getAllClientes() {
        return clienteRepository.findAll();
    }
}
