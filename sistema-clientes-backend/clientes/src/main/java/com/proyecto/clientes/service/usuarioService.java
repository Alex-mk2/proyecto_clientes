package com.proyecto.clientes.service;
import org.springframework.stereotype.Service;
import com.proyecto.clientes.repository.usuarioRepository;
import com.proyecto.clientes.entity.usuarioEntity;

import java.util.List;
import java.util.Optional;

@Service
public class usuarioService{
    private final usuarioRepository usuarioRepository;

    public usuarioService(usuarioRepository usuarioRepository) {
        this.usuarioRepository = usuarioRepository;
    }


    public usuarioEntity findByIdUsuario(Long id){
        return usuarioRepository.findById(id).orElse(null);
    }

    public usuarioEntity saveUsuario(usuarioEntity usuario){
        return usuarioRepository.save(usuario);
    }

    public void deleteUsuario(Long id){
        usuarioRepository.deleteById(id);
    }

    public usuarioEntity updateUsuario(Long id, usuarioEntity usuarioDetails){
        usuarioEntity usuario = usuarioRepository.findById(id).orElse(null);
        if(usuario != null){
            usuario.setUsername(usuarioDetails.getUsername());
            usuario.setPassword(usuarioDetails.getPassword());
            usuario.setRole(usuarioDetails.getRole());
            usuario.setEmail(usuarioDetails.getEmail());
            return usuarioRepository.save(usuario);
        }
        return null;
    }
    public List<usuarioEntity> findAllUsuarios(){
        return usuarioRepository.findAll();
    }

    public Optional<usuarioEntity> findByUsername(String username){
        return usuarioRepository.findByUsername(username);
    }
}
