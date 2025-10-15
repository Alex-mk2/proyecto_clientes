package com.proyecto.clientes.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import com.proyecto.clientes.service.clienteService;
import com.proyecto.clientes.entity.clienteEntity;
import java.util.List;

@RestController
@RequestMapping("/clientes")
public class clienteController{

    @Autowired
    private clienteService clienteService;

    @GetMapping()
    public ResponseEntity<List<clienteEntity>> getClientes() {
        List<clienteEntity> clientes = clienteService.getAllClientes();
        return ResponseEntity.ok().body(clientes);
    }

    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping()
    public ResponseEntity<clienteEntity> saveCliente(@RequestBody clienteEntity cliente){
        clienteEntity newCliente = clienteService.createCliente(cliente);
        return ResponseEntity.ok().body(newCliente);
    }

    @PreAuthorize("hasRole('ADMIN')")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCliente(@PathVariable Long id) {
        clienteService.deleteCliente(id);
        return ResponseEntity.noContent().build();

    }
    @PutMapping("/{id}")
    public ResponseEntity<clienteEntity> updateCliente(@PathVariable Long id, @RequestBody clienteEntity clienteDetails) {
        clienteEntity updatedCliente = clienteService.updateCliente(id, clienteDetails);
        if (updatedCliente != null) {
            return ResponseEntity.ok(updatedCliente);
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    @GetMapping("/{id}")
    public ResponseEntity<clienteEntity> getClienteById(@PathVariable Long id){
        clienteEntity cliente = clienteService.getClienteById(id);
        if (cliente != null) {
            return ResponseEntity.ok().body(cliente);
        } else {
            return ResponseEntity.notFound().build();
        }
    }
}
