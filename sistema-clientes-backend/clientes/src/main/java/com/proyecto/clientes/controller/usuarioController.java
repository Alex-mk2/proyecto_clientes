package com.proyecto.clientes.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.proyecto.clientes.entity.usuarioEntity;
import com.proyecto.clientes.service.usuarioService;
import java.util.List;

@RestController
@RequestMapping("/usuarios")
public class usuarioController {

    @Autowired
    private usuarioService usuarioService;

    @GetMapping()
    public ResponseEntity<List<usuarioEntity>> getAllUsuarios() {
        List<usuarioEntity> usuarios = usuarioService.findAllUsuarios();
        return ResponseEntity.ok().body(usuarios);
    }

    @PostMapping()
    public ResponseEntity<usuarioEntity> saveUsuario(@RequestBody usuarioEntity usuario) {
        usuarioEntity newUsuario = usuarioService.saveUsuario(usuario);
        return ResponseEntity.ok().body(newUsuario);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteUsuario(@PathVariable Long id) {
        usuarioService.deleteUsuario(id);
        return ResponseEntity.noContent().build();
    }
    @PutMapping("/{id}")
    public ResponseEntity<usuarioEntity> updateUsuario(@PathVariable Long id, @RequestBody usuarioEntity usuarioDetails) {
        usuarioEntity updatedUsuario = usuarioService.updateUsuario(id, usuarioDetails);
        if (updatedUsuario != null) {
            return ResponseEntity.ok(updatedUsuario);
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    @GetMapping("/{id}")
    public ResponseEntity<usuarioEntity> getUsuarioById(@PathVariable Long id) {
        usuarioEntity usuario = usuarioService.findByIdUsuario(id);
        if (usuario != null) {
            return ResponseEntity.ok().body(usuario);
        } else {
            return ResponseEntity.notFound().build();
        }
    }
}
