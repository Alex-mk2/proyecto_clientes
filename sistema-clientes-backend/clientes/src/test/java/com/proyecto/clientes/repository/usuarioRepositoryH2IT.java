package com.proyecto.clientes.repository;


import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import com.proyecto.clientes.entity.usuarioEntity;

@DataJpaTest
public class usuarioRepositoryH2IT{

    @Autowired
    private usuarioRepository usuarioRepository;


    @Test
    void createUsuario(){
        usuarioEntity usuario = new usuarioEntity();
        usuario.setUsername("user1");
        usuario.setPassword("pass1");
        usuario.setRole("ADMIN");
        usuarioRepository.save(usuario);
        Long idGenerado = usuario.getId_usuario();
        usuarioEntity foundUsuario = usuarioRepository.findById(idGenerado).orElse(null);
        assert foundUsuario != null;
        assert foundUsuario.getUsername().equals("user1");
        assert foundUsuario.getPassword().equals("pass1");
        assert foundUsuario.getRole().equals("ADMIN");
    }

    @Test
    void findByIdUsuario(){
        usuarioEntity usuario = new usuarioEntity();
        usuario.setUsername("user2");
        usuario.setPassword("pass2");
        usuario.setRole("USER");
        usuarioRepository.save(usuario);
        Long idGenerado = usuario.getId_usuario();
        usuarioEntity foundUsuario = usuarioRepository.findById(idGenerado).orElse(null);
        assert foundUsuario != null;
        assert foundUsuario.getUsername().equals("user2");
        assert foundUsuario.getPassword().equals("pass2");
        assert foundUsuario.getRole().equals("USER");
    }

    @Test
    void deleteByIdUsuario(){
        usuarioEntity usuario = new usuarioEntity();
        usuario.setUsername("user3");
        usuario.setPassword("pass3");
        usuario.setRole("USER");
        usuarioRepository.save(usuario);
        Long idGenerado = usuario.getId_usuario();
        usuarioRepository.deleteById(idGenerado);
        usuarioEntity foundUsuario = usuarioRepository.findById(idGenerado).orElse(null);
        assert foundUsuario == null;
    }

    @Test
    void updateUsuario(){
        usuarioEntity usuario = new usuarioEntity();
        usuario.setUsername("user4");
        usuario.setPassword("pass4");
        usuario.setRole("USER");
        usuarioRepository.save(usuario);
        usuario.setUsername("user4_updated");
        usuario.setPassword("pass4_updated");
        usuario.setRole("ADMIN");
        usuarioRepository.save(usuario);
        Long idGenerado = usuario.getId_usuario();
        usuarioEntity foundUsuario = usuarioRepository.findById(idGenerado).orElse(null);
        assert foundUsuario != null;
        assert foundUsuario.getUsername().equals("user4_updated");
        assert foundUsuario.getPassword().equals("pass4_updated");
        assert foundUsuario.getRole().equals("ADMIN");
    }
}
